package tv.arka.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import tv.arka.app.data.PairingServer
import tv.arka.app.data.TitleCleaner
import tv.arka.app.data.Tmdb

@RunWith(RobolectricTestRunner::class)
class TmdbTest {
    private val series = """
        {"page":1,"results":[
          {"id":900,"name":"Teen Wolf : The Movie","original_name":"Teen Wolf: The Movie","first_air_date":"2023-01-26",
           "genre_ids":[18],"popularity":10.0,"vote_average":7.0,"vote_count":50,"poster_path":"/x.jpg","backdrop_path":null,"overview":""},
          {"id":34524,"name":"Teen Wolf","original_name":"Teen Wolf","first_air_date":"2011-06-05",
           "genre_ids":[10759,18,10765],"popularity":120.5,"vote_average":8.6,"vote_count":4000,
           "poster_path":"/p.jpg","backdrop_path":"/b.jpg","overview":"Un lycéen est mordu."}
        ]}
    """.trimIndent()

    @Test
    fun picksTheResultWithTheSameNameAndYear() {
        val match = Tmdb.parseSearch(series, movie = false, wantedTitle = "Teen Wolf", wantedYear = "2011")!!
        assertEquals(34524, match.id)
        assertEquals("Teen Wolf", match.title)
        assertEquals("2011", match.year)
        assertEquals(listOf(10759, 18, 10765), match.genres)
        assertEquals("https://image.tmdb.org/t/p/w342/p.jpg", match.poster)
        assertEquals("https://image.tmdb.org/t/p/w1280/b.jpg", match.backdrop)
        assertEquals(8.6, match.rating, 0.001)
    }

    @Test
    fun refusesResultsThatAreAnotherTitle() {
        assertNull(Tmdb.parseSearch(series, movie = false, wantedTitle = "Les Experts", wantedYear = "2011"))
        assertNull(Tmdb.parseSearch("""{"results":[]}""", movie = true, wantedTitle = "Dune", wantedYear = ""))
        assertNull(Tmdb.parseSearch("""{}""", movie = true, wantedTitle = "Dune", wantedYear = ""))
    }

    @Test
    fun acceptsTheOriginalTitleAndANeighbouringYear() {
        val movies = """{"results":[{"id":7,"title":"La Colline a des yeux 2","original_title":"The Hills Have Eyes 2",
            "release_date":"2007-03-22","genre_ids":[27],"popularity":30,"vote_average":5.5,"vote_count":900,
            "poster_path":"/h.jpg","backdrop_path":"/hb.jpg","overview":"…"}]}"""
        assertEquals(7, Tmdb.parseSearch(movies, true, "The Hills Have Eyes 2", "2006")!!.id)
        assertEquals(7, Tmdb.parseSearch(movies, true, "La colline a des yeux 2", "")!!.id)
    }

    @Test
    fun readsLanguageAndQualityFromProviderTags() {
        assertEquals("FR", TitleCleaner.clean("FR - Teen Wolf (2011) (US)").tags)
        assertEquals("4K", TitleCleaner.clean("4K-D+ - Percy Jackson and the Olympians (2023) (US)").tags)
        assertEquals("MULTI 4K", TitleCleaner.clean("Dune [MULTI] 4K").tags)
        assertEquals("VOSTFR FHD", TitleCleaner.clean("VOSTFR - Shogun FHD").tags)
        assertEquals("", TitleCleaner.clean("Les Héritiers du Vent").tags)
        assertEquals("", TitleCleaner.clean("4M-AMZ - MELANIA the Series (2025)").tags)
        val dune = TitleCleaner.clean("FR - Dune (2021) 4K HDR ATMOS")
        assertEquals("Dune", dune.title)
        assertEquals("2021", dune.year)
        assertEquals("FR 4K HDR ATMOS", dune.tags)
        assertEquals("4K HDR", TitleCleaner.clean("Oppenheimer [4K DV]").tags)
        // Words that only look like tags stay in the title.
        assertEquals("Double Vision", TitleCleaner.clean("Double Vision").title)
        assertEquals("", TitleCleaner.clean("Double Vision").tags)
    }

    @Test
    fun picksATrailerOnYouTubeAndIgnoresOtherVideos() {
        val videos = """{"results":[
          {"site":"Vimeo","type":"Trailer","key":"123456789"},
          {"site":"YouTube","type":"Featurette","key":"aaaaaaaaaaa"},
          {"site":"YouTube","type":"Teaser","key":"tttttttttt1"},
          {"site":"YouTube","type":"Trailer","key":"dQw4w9WgXcQ"}
        ]}"""
        assertEquals("https://www.youtube.com/watch?v=dQw4w9WgXcQ", Tmdb.parseTrailer(videos))
        assertEquals(
            "https://www.youtube.com/watch?v=tttttttttt1",
            Tmdb.parseTrailer("""{"results":[{"site":"YouTube","type":"Teaser","key":"tttttttttt1"}]}"""),
        )
        assertNull(Tmdb.parseTrailer("""{"results":[{"site":"YouTube","type":"Trailer","key":"bad key!"}]}"""))
        assertNull(Tmdb.parseTrailer("{}"))
    }

    @Test
    fun readsTheDetailsOfAFilm() {
        val json = """{"tagline":"La peur est le tueur de l'esprit.","runtime":155,
          "genres":[{"id":878,"name":"Science-Fiction"},{"id":12,"name":"Aventure"}],
          "belongs_to_collection":{"id":726871,"name":"Dune - Saga"},
          "credits":{"cast":[{"name":"Timothée Chalamet","character":"Paul Atreides","profile_path":"/tc.jpg"},
                             {"name":"Zendaya","character":"Chani","profile_path":null}],
                     "crew":[{"name":"Denis Villeneuve","job":"Director"},{"name":"Hans Zimmer","job":"Original Music Composer"}]},
          "recommendations":{"results":[{"id":693134},{"id":335984},{"id":0}]}}"""
        val details = Tmdb.parseDetails(json, movie = true)
        assertEquals("La peur est le tueur de l'esprit.", details.tagline)
        assertEquals(listOf("Science-Fiction", "Aventure"), details.genres)
        assertEquals(155, details.runtimeMinutes)
        assertEquals(listOf("Denis Villeneuve"), details.directors)
        assertEquals(listOf("Timothée Chalamet", "Zendaya"), details.cast.map { it.name })
        assertEquals("https://image.tmdb.org/t/p/w185/tc.jpg", details.cast[0].photo)
        assertEquals("", details.cast[1].photo)
        assertEquals(726871, details.collectionId)
        assertEquals("Dune - Saga", details.collectionName)
        assertEquals(listOf(693134, 335984), details.recommended)
    }

    @Test
    fun readsTheDetailsOfASeriesAndToleratesMissingParts() {
        val series = Tmdb.parseDetails(
            """{"created_by":[{"name":"Jeff Davis"}],"episode_run_time":[42],"genres":[{"name":"Drame"}]}""",
            movie = false,
        )
        assertEquals(listOf("Jeff Davis"), series.directors)
        assertEquals(42, series.runtimeMinutes)
        assertEquals(0, series.collectionId)
        val empty = Tmdb.parseDetails("{}", movie = true)
        assertEquals("", empty.tagline)
        assertEquals(0, empty.cast.size)
        assertEquals(0, empty.recommended.size)
    }

    @Test
    fun ordersASagaByReleaseDateAndReadsASeason() {
        val saga = """{"parts":[{"id":3,"release_date":"2026-12-18"},{"id":1,"release_date":"2021-09-15"},
            {"id":4,"release_date":""},{"id":2,"release_date":"2024-02-27"}]}"""
        assertEquals(listOf(1, 2, 3, 4), Tmdb.parseCollection(saga))
        assertEquals(emptyList<Int>(), Tmdb.parseCollection("{}"))
        val season = Tmdb.parseSeason(
            """{"episodes":[{"episode_number":5,"name":"Meute contre meute","overview":"Scott…","still_path":"/s.jpg","runtime":41}]}"""
        )
        assertEquals("Meute contre meute", season.getValue(5).name)
        assertEquals("https://image.tmdb.org/t/p/w300/s.jpg", season.getValue(5).still)
        assertEquals(41, season.getValue(5).runtimeMinutes)
    }

    @Test
    fun readsThePairingForm() {
        val form = PairingServer.parseForm("code=1234&value=eyJhbGci.abc%2Bdef+ghi&empty=")
        assertEquals("1234", form["code"])
        assertEquals("eyJhbGci.abc+def ghi", form["value"])
        assertEquals("", form["empty"])
    }
}
