# Changelog

## 0.2.0-dev — en cours (branche `claude/arkatv-excellence`)

### Sécurité
- Sources, favoris, « Ma liste » et progression chiffrés (AES-256-GCM, clé protégée par Android Keystore).
- Migration automatique des données écrites en clair par la 0.1.0.
- Données exclues des sauvegardes cloud et des transferts d'appareil.
- Avertissement à l'ajout d'une source en HTTP.

### Performance
- Catalogue et guide TV conservés dans une base locale : démarrage sur le cache, actualisation en
  arrière-plan, dernier catalogue valide conservé en cas de panne.
- Changement de format du direct (MPEG-TS / HLS) sans rechargement.
- Films et séries lus par pages depuis la base locale au lieu d'être tous gardés en mémoire.
- Actualisation écrite en base au fil du téléchargement : la mémoire ne dépend plus de la taille de la source.

### Direct
- Enregistrement d'une chaîne en direct (MPEG-TS) depuis le lecteur : 30 minutes à 3 heures, ou jusqu'à
  l'arrêt ; il continue application fermée. Mon espace › Enregistrements pour les relire ou les supprimer.
- Multi-écran : deux à quatre chaînes à la fois, le son suit la chaîne sélectionnée, OK l'ouvre en plein écran.
- Pause du direct (expérimental, à activer dans les paramètres) : en pause, la chaîne en MPEG-TS est
  conservée sur l'appareil et reprend là où elle s'est arrêtée ; « Revenir au direct » rattrape le présent.
- Lecteur du direct : « Depuis le début » relit le programme en cours depuis son commencement quand
  le fournisseur le conserve ; Retour revient à la chaîne.
- Replay (sources Xtream) : appui long sur une chaîne › « Replay de la chaîne » liste les programmes
  que le fournisseur conserve et les relit depuis le début.
- Groupes de chaînes personnels : appui long sur une chaîne pour l'ajouter à un groupe ou en créer un ;
  les groupes apparaissent dans le direct et dans le guide, par profil et par source.

### ArkaTV Connect
- Télécommande dans le navigateur d'un téléphone ou d'un ordinateur du même réseau : flèches, OK, Retour,
  lecture / pause, avance et retour, chaîne suivante et précédente, et saisie de texte au clavier.
  Désactivée par défaut, protégée par un code à quatre chiffres affiché dans les paramètres.

### Saisie depuis un téléphone
- Ajout d'une source : « Remplir depuis un téléphone » ouvre une page sur le réseau local pour saisir
  l'adresse, l'identifiant et le mot de passe sans la télécommande (code à quatre chiffres affiché sur la TV).

### Bandes-annonces
- Fiche d'un titre reconnu par TMDB : « Bande-annonce (YouTube) » ouvre la bande-annonce dans YouTube.

### Téléchargements
- Bouton « Télécharger » sur la fiche d'un film ; appui long sur un épisode pour le télécharger.
- Films et épisodes téléchargeables depuis les réglages du lecteur ; ils continuent en arrière-plan.
- Mon espace › Téléchargements : progression, lecture hors connexion, suppression, espace libre.
- Un titre téléchargé est lu depuis l'appareil, sans réseau.

### Seulement ce que l'appareil sait lire
- Au lancement, ArkaTV demande à l'appareil ce qu'il décode en matériel (H.264, HEVC, VP9, AV1, Dolby
  Vision, tailles maximales, 10 bits), le HDR de son écran et ses décodeurs audio. Aucune liste de modèles.
- Sur un appareil qui ne décode pas la 4K, les titres et chaînes 4K sont retirés des films, séries,
  chaînes, de la recherche, de la découverte, des rangées de l'accueil et des compteurs ; les catégories
  devenues vides disparaissent. Un appareil qui décode la 4K garde tout le catalogue.
- Une œuvre proposée en plusieurs versions reste affichée une fois et pointe vers la meilleure version
  lisible ; une œuvre qui n'existe qu'en 4K n'apparaît plus sur un appareil limité.
- Un titre que le lecteur n'a pas pu décoder est retenu et retiré des listes de cet appareil.
- Paramètres › Cet appareil : capacités détectées, réglage « Masquer les contenus incompatibles »
  (activé par défaut ; désactivé, les titres restent visibles, grisés, avec la mention « 4K non prise en
  charge »), et remise à zéro des titres en échec.
- Flux adaptatifs : jamais de variante plus grande que ce que l'appareil décode.

### Catalogue
- Correction : sur un premier chargement, un échec du téléchargement des films (ou des séries) était
  ignoré sans rien dire, et la section restait vide jusqu'à l'actualisation suivante. L'échec est
  maintenant signalé et le chargement réessayé de lui-même après quelques minutes.
- Une actualisation ne vide plus jamais une section qui existait, et une actualisation automatique ne la
  réduit plus de moitié : si le fournisseur renvoie une liste vide ou coupée, l'ancien catalogue est gardé.

### Recommandations et fiches enrichies
- Accueil, pour chaque profil : « Parce que vous avez regardé… », « La suite de … » pour une saga
  commencée, et « Pour vous » d'après les genres les plus regardés. Seuls les titres présents dans la
  source et pas encore vus sont proposés.
- Fiche d'un titre reconnu par TMDB : accroche, genres, durée, réalisation ou création, distribution avec
  photos, les autres films de la saga et « Si vous avez aimé ce titre ».
- Séries : nom, résumé et image des épisodes complétés par TMDB quand la source n'en fournit pas.
- Ces informations sont gardées dans de petits fichiers, chargées seulement pour les titres ouverts : la
  base des rapprochements TMDB n'est pas modifiée et rien n'est à resynchroniser.

### Catalogue enrichi (TMDB)
- Analyse TMDB environ dix fois plus rapide (plusieurs titres à la fois) et qui ne s'arrête plus sur une
  erreur réseau passagère ni sur un titre que TMDB refuse.
- Étiquettes « HDR » et « ATMOS » quand le fournisseur les écrit dans ses titres, et filtres
  « HDR / Dolby Vision » et « Dolby Atmos » dans Qualité.
- Filtres « Langue » (français, VOSTFR, multi-langues) et « Qualité » (4K, Full HD, HD) sur les pages
  Films et Séries, dans les deux organisations.
- Une œuvre proposée en plusieurs versions est représentée par la version française, puis par la
  meilleure image ; les autres restent dans « Versions » sur la fiche.
- Pages Films et Séries organisées par ArkaTV dès que des titres sont reconnus : genres TMDB à la place
  des catégories du fournisseur, versions fusionnées, tri par popularité (par défaut), note, date d'ajout,
  année ou titre. Les titres non reconnus restent accessibles dans « Non reconnus », et un bouton
  « Organisation » rétablit les catégories du fournisseur sur la page.
- « Tout » sur les rangées d'ArkaTV ouvre le genre correspondant.
- Avec la clé TMDB de l'utilisateur (saisie dans l'app, chiffrée, jamais dans le dépôt ni dans l'APK) :
  reconnaissance des films et séries en arrière-plan, les plus récents d'abord.
- Accueil organisé par ArkaTV : films et séries du moment, mieux notés, rangées par genre, une seule
  tuile par œuvre même si la source en propose plusieurs versions. Désactivable dans les paramètres.
- Mise en avant avec les images larges de TMDB ; titres, affiches et résumés en français quand ils existent.
- Fiche : choix de la version (langue, qualité) quand la source en propose plusieurs.
- Saisie de la clé depuis un téléphone ou un ordinateur : page servie par la TV sur le réseau local,
  protégée par un code à quatre chiffres affiché à l'écran.
- Langue et qualité lues dans le nom du fournisseur et affichées en étiquette sur l'affiche et la fiche.

### Titres
- Les titres sont affichés sans les marques du fournisseur (« FR - », « 4K-D+ - », année et pays entre
  parenthèses) : affiches, mise en avant, fiches, reprises, épisodes. La recherche continue de porter
  sur le nom d'origine.

### Android TV
- Mise en avant de l'accueil : revenir dessus à la télécommande la réaffiche en entier, le bord gauche
  de l'image ne se voit plus, bouton « Ma liste » avec son libellé.
- Le tremblement de l'écran au changement de tuile est corrigé : l'agrandissement au focus ne modifie
  plus la position réelle de l'élément, donc les listes ne se recalent plus pendant l'animation.
- Son de navigation au passage d'un élément à l'autre (suit le réglage « sons système » de l'appareil).
- Reprise d'un épisode : la saison est rechargée, « Épisodes » et l'épisode suivant sont disponibles ;
  flèche du bas pour ouvrir les épisodes, commandes affichées ou non.
- Accueil : le haut de la mise en avant n'est plus coupé.

### Contrôle parental
- Code à quatre chiffres (seule une empreinte salée est conservée, chiffrée).
- Profils enfant : les catégories choisies (direct, films, séries) leur sont masquées partout, y compris
  dans la recherche et la découverte ; pas d'accès aux sources ni aux paramètres.
- Le code est demandé pour quitter un profil enfant, gérer les profils et modifier ces réglages.

- Build optimisé (non débogable) : l'interface est compilée par l'appareil au lieu d'être interprétée.
- Lecteur à la télécommande : flèches gauche / droite pour avancer ou reculer (de plus en plus vite si la
  touche reste enfoncée), OK pour la pause, barre de progression utilisable au focus, touches multimédia.
- Les panneaux (épisodes, chaînes, audio et sous-titres, réglages) prennent le focus à l'ouverture ;
  Retour ferme le panneau, puis les commandes, puis le lecteur.
- Les commandes restent affichées en pause et tant que la télécommande est utilisée.
- Barre latérale : OK entre dans la section, Retour revient à la barre, puis à l'accueil.
- Retour d'une fiche : le focus revient sur l'affiche qui avait été ouverte.
- Affiches gardées sur disque, sans fondu sur TV.

### Lecteur
- Le lecteur connaît les capacités réelles de l'appareil (4K, 10 bits, Dolby Vision) : sur un appareil qui
  ne décode pas la 4K, un film démarre directement sur une version qu'il sait lire, et les tuiles
  fusionnées pointent vers cette version.
- Dolby Vision : quand le décodeur dédié est absent ou échoue à cette définition, l'image est lue par le
  décodeur HEVC ordinaire, sans la couche Dolby Vision, au lieu d'une erreur ; un message le signale.
- Diagnostics et messages d'erreur : décodeur utilisé et capacités de l'appareil.
- Reprise automatique sur erreur de décodage : la lecture repart du même endroit, puis change de décodeur
  si le même échoue encore (autre décodeur matériel, logiciel, ou décodeurs audio embarqués), sans message.
- Décodeurs audio logiciels embarqués (AC-3, E-AC-3, DTS, TrueHD…) pour les appareils qui n'en ont pas.
- Réglages du lecteur : « Décodage logiciel de l'image », pour une image noire ou déchirée.
- Sur une erreur de lecture d'un film ou d'un épisode : « Autre lecteur » ouvre la vidéo dans une autre application.
- Flux de fournisseurs : image acceptée sans attendre une image clé complète (moins d'écrans noirs au
  démarrage d'une chaîne), démarrage après une seconde de tampon, jusqu'à une minute d'avance.
- Vidéo que l'appareil ne décode pas : le lecteur essaie un autre décodeur, puis, pour un film reconnu
  par TMDB, passe de lui-même à une autre version proposée par la source (les versions 4K en dernier).
- Son sans image : le lecteur ne reste plus sur un écran noir, il change de version ou explique pourquoi
  (codec et définition indiqués).
- Réglages du lecteur : « Essayer une autre version » pour un film.
- Formats réellement lus affichés sous le titre : définition, HDR ou Dolby Vision, Dolby Atmos, 5.1…
- Épisode suivant : la carte apparaît une minute avant la fin, compte dix secondes puis passe à
  l'épisode suivant ; « Masquer » ou Retour laisse l'épisode aller jusqu'au bout.
- Épisode suivant proposé une minute avant la fin (« Lire maintenant » ou « Masquer »), enchaînement
  automatique à la fin.
- Téléphone : verrouillage de l'écran, et deux doigts pour remplir l'écran ou revenir à l'image entière.

### Catalogue (filtres)
- Filtres « Note ≥ 7 », par période d'années, et « Non vus » pour les films des sources Xtream.

### Mises à jour
- Mise à jour intégrée : vérification au lancement (désactivable) ou manuelle, téléchargement avec contrôle
  SHA-256, puis installeur système. Rien n'est installé sans confirmation.

### Sources
- Ajout d'une source en trois étapes : type, connexion vérifiée avant enregistrement, résumé du contenu trouvé.
- Identifiants refusés distingués d'un serveur injoignable.
- Cartes de sources : état, nombre de films, séries et chaînes, expiration, connexions, dernière actualisation.
- Bandeau « Hors connexion · catalogue en cache » avec « Réessayer », et indication d'actualisation en arrière-plan.

### Catalogue
- Grilles triables : ordre par défaut, ajouts récents, A – Z, année, note.
- Les catégories vides ne sont plus proposées.
- Revenir d'une fiche retrouve la grille, son tri et sa position ; l'accueil garde sa position.

### Recherche
- Recherche insensible aux accents, à la casse et à la ponctuation, sur plusieurs mots.
- Résultats classés par pertinence et chargés par pages, sans plafond.
- Historique local des recherches, effaçable.

### Lecteur
- Vitesse de lecture pour les films et séries.
- Compte à rebours avant l'épisode suivant, annulable.
- En direct : programme en cours avec avancement, programme suivant, retour à la chaîne précédente.
- Messages d'erreur compréhensibles avec Réessayer, Chaîne suivante et Fermer.
- Panneau d'infos techniques (codec, résolution, débit, tampon, images perdues).
- Sélecteur d'épisodes (ou de chaînes en direct) dans le lecteur.
- Choix de la qualité quand le flux en propose plusieurs.

### Direct
- Groupe « Récentes », masquage des groupes inutiles, numéro de chaîne affiché.
- Appui long sur une chaîne : favori, ordre dans les favoris, masquer la chaîne.

### Sources
- Date d'expiration et connexions du compte Xtream.
- Renommer et réordonner les sources.
- Fréquence d'actualisation automatique réglable (6 h, 12 h, 24 h, jamais).

### Identité et design system (maquettes Claude Design)
- Nouveau logo (l'arche), icône d'application et bannière Android TV.
- Polices Archivo et JetBrains Mono, palette, rayons et échelle typographique du design system.
- 55 icônes ArkaTV ; boutons, puces et cartes redessinés.
- Accueil refait : hero en fondu, titres condensés, cartes avec titre et note sous l'affiche.
- Barre de navigation mobile redessinée ; barre latérale rétractable sur Android TV avec Films, Séries
  et Ma liste en accès direct.

### Profils
- Profils locaux (jusqu'à 5) : favoris, « Ma liste », reprise de lecture, chaînes récentes et recherches
  propres à chacun. Écran « Qui regarde ? » au lancement dès qu'il y a plusieurs profils.

### Découverte
- Mode Découverte : type, catégories, puis tirage au sort d'un titre parmi les correspondances.

### Accueil et catalogue
- Hero tournant entre les titres récents (fondu, pause quand la télécommande est dessus).
- Catalogue : choix de la catégorie avec compteurs, tri par date d'ajout, nom, année ou note, dans les
  deux sens ; panneau de catégories sur Android TV.
- Squelettes de chargement animés ; apparition des images en fondu.

### Fiches film et série
- Fiches redessinées, avec une mise en page dédiée à Android TV.
- « Reprendre » avec le temps restant, « Recommencer », « Marquer vu » ; un titre lu jusqu'au bout est
  marqué vu automatiquement.
- Séries : le bouton principal propose le bon épisode (en cours, sinon premier non vu), onglets de saison,
  durée et état de chaque épisode, « Suivre » (rangée « Séries suivies » sur l'accueil).
- Rangée « Contenus similaires ».

### Direct et guide TV
- Liste des chaînes redessinée : numéro, logo, programme en cours, avancement et heure de fin.
- Android TV : espace Direct en trois zones (groupes, chaînes, détail du programme sous le focus).
- Guide TV : ligne rouge « maintenant », programmes passés atténués, bouton de retour à maintenant,
  détail du programme en feuille (mobile) ou en tête d'écran (TV).

### Lecteur, recherche et Mon espace (nouveau design)
- Lecteur redessiné : commandes minimales, panneaux audio / sous-titres et réglages, liste des chaînes à
  gauche en direct, bandeau d'épisodes, carte « Épisode suivant ».
- Gestes sur mobile : double toucher ±10 s cumulable, appui long en 2×, glisser horizontal pour chercher,
  glisser vertical pour le volume (à droite) ou la luminosité (à gauche).
- Recherche redessinée : filtres avec compteurs, correspondance surlignée, recherches récentes
  supprimables une à une, genres ; grille de lettres pilotable à la télécommande sur Android TV.
- Mon espace réorganisé : profil, séries suivies, puis Ma liste, Historique, Sources et Paramètres.

### Interface
- Nouvelle palette et tokens de design centralisés.
- Contour de focus sur les cartes et les lignes pour la navigation à la télécommande.
- Mon espace : date de dernière actualisation et état de synchronisation.

### Qualité
- Tests unitaires et lint exécutés en CI.
- La pré-release « latest » n'est plus publiée que depuis la branche 0.1 validée.
- Builds de debug signés avec une clé fixe : une version s'installe par-dessus la précédente.

## 0.1.0 — 2026-11-27

Première version : sources Xtream Codes et M3U, accueil films et séries, fiches, direct, guide TV,
recherche, lecteur Media3.
