# Cantiques Inspirés 2.3 (test)

Ouvre ce dossier dans Android Studio, laisse la synchronisation se terminer, puis lance l'app.

- `app/src/main/assets/index.html` : l'interface et les cantiques, utilisés par l'app.
- `app/src/main/java` : la partie Android (partage, ouverture des listes, projection, bouton retour).
- `sources/hymnes.json` : les 1330 cantiques. Ordre des champs : recueil, numéro, titre, gamme, langue, paroles (v = couplet, c = chœur).
- `videos.txt` : les vidéos, lues en ligne par l'app. Une ligne par cantique, par exemple `Hosanna 184 https://youtu.be/...`. Ne pas le renommer ni le déplacer : l'app utilise son adresse sur GitHub (variable `VIDEOS` dans `index.html`).
- `sources/liens.json` : vidéos intégrées à l'app, facultatif, par exemple `{"hos184":"identifiant de la vidéo"}`. Codes : cs, hos, nm, nw, ac, cv. Le même contenu se trouve dans la balise `liens` de `index.html`.
- `sources/index.src.html` : l'interface sans les polices ni les cantiques, plus facile à lire.
- `cle-de-test/` (absent du dépôt GitHub) : clé de l'APK de test, alias `test`. Ne publie pas avec elle : crée ta propre clé dans Android Studio (Build > Generate Signed App Bundle), et garde-la en lieu sûr.

Polices : Literata et Figtree (licence SIL OFL). Icône : Noto Music (SIL OFL).
