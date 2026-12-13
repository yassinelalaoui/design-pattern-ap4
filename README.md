# Framework de traitement d’images

Petit projet Java en ligne de commande qui met en pratique les patrons Strategy,
Adapter et Template Method. Le framework applique un filtre choisi à l’exécution,
peut adapter une ancienne API et compresse les données avec un algorithme dont les
étapes variables sont fournies par des sous-classes.

## Lancer l’application

Depuis ce dossier, compiler avec `mvn package`, puis exécuter :

```text
java -cp target/classes ma.glsid.designpatterns.app.Application
```

Saisir les noms complets des classes de filtre et de compression proposés par
l’application, par exemple `ma.glsid.designpatterns.filter.FiltreNegatif` et
`ma.glsid.designpatterns.compression.CompresseurRLE`. Le jeu d’entiers saisi
représente les pixels de l’image.

Les rapports et leurs figures sont conservés à côté du projet dans le dossier
local `travail`; ils ne font pas partie du dépôt du code.
