# BookTrainWebServiceRest

TP2 REST : service CRUD de réservation de trains avec JAX-RS (Java EE 8, JDK 8, GlassFish 5).

## Lancer

1. NetBeans : File > Open Project, choisir ce dossier.
2. Clic droit sur le projet > Properties > Run : choisir le serveur GlassFish.
3. Clic droit > Clean and Build, puis Run.
4. Ouvrir http://localhost:8080/BookTrainWebServiceRest/resources/trains

La racine du projet peut afficher une erreur 404 : il n'y a pas de page d'accueil.

## Tester

Postman > Import > `postman/BookTrain.postman_collection.json`, puis exécuter les requêtes de 01 à 13 dans l'ordre.
La requête 04 mémorise le numéro de réservation utilisé par les requêtes 06 à 09.

## Services (sous /resources)

| Méthode | Chemin | Effet |
|---|---|---|
| GET | /trains | Tous les trains |
| GET | /trains/numTrain-{id} | Un train |
| GET | /trains/search?departure=&arrival=&arrivalhour= | Recherche, départ à cette heure ou plus tard |
| POST | /trains/booktrains | Créer (formulaire : numTrain, numberPlaces) |
| GET | /trains/booktrains | Toutes les réservations |
| GET | /trains/booktrains/{id} | Une réservation |
| PUT | /trains/booktrains/{id} | Modifier (formulaire : numberPlaces) |
| DELETE | /trains/booktrains/{id} | Supprimer |

Les données sont en mémoire : elles sont perdues à l'arrêt du serveur.
