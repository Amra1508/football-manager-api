# Football Manager - Spring Boot

## Présentation

API REST permettant de gérer des équipes de football et leurs joueurs.

Le projet permet de créer, modifier et supprimer des équipes, ainsi que de recruter, transférer et supprimer des joueurs.

## Technologies utilisées

- Java 21
- Spring Boot
- Maven
- H2 Database
- Hibernate / JPA
- Lombok
- MapStruct
- Docker
- HTML, CSS et JavaScript
- OpenAPI / Swagger

## Lancement du projet

Cloner le projet, puis lancer la commande suivante :

```bash
docker compose up -d --build
```

Pour arrêter le projet :

```bash
docker compose down
```

## Accès à l'application

| Service             | URL                                    |
| ------------------- | -------------------------------------- |
| Interface graphique | http://localhost:8081                  |
| Swagger             | http://localhost:8081/docs.html        |
| OpenAPI             | http://localhost:8081/openApiSpec.yaml |
| Console H2          | http://localhost:8081/h2-console       |

## Endpoints

### Équipes

| Méthode | Route       | Description                         |
| ------- | ----------- | ----------------------------------- |
| GET     | /teams      | Récupérer les équipes               |
| GET     | /teams/{id} | Récupérer une équipe et ses joueurs |
| POST    | /teams      | Créer une équipe                    |
| PUT     | /teams/{id} | Modifier une équipe                 |
| DELETE  | /teams/{id} | Supprimer une équipe                |

### Joueurs

| Méthode | Route                          | Description          |
| ------- | ------------------------------ | -------------------- |
| POST    | /teams/{id}/players            | Ajouter un joueur    |
| PUT     | /teams/{id}/players/{playerId} | Transférer un joueur |
| DELETE  | /teams/{id}/players/{playerId} | Supprimer un joueur  |

## Architecture

- Controllers : gestion des requêtes HTTP.
- Services : logique métier.
- Repositories : accès à la base de données.
- Mappers : conversion des entités en objets de réponse.
- Models : objets de requête et de réponse.
- Exceptions : gestion globale des erreurs.

## Base de données

La base de données contient deux tables :

- T_TEAM : informations des équipes.
- T_PLAYER : informations des joueurs.

Une équipe peut posséder plusieurs joueurs, mais un joueur appartient à une seule équipe.

![Schéma de la base de données](docs/database-schema.png)

## Fonctionnalités techniques

- Pagination et recherche des équipes.
- Validation des données.
- Gestion globale des exceptions.
- Optimisation des requêtes N+1.
- Suppression en cascade.
- Documentation OpenAPI.
- Interface graphique utilisant fetch().

## Contexte

Projet réalisé dans le cadre du cours Framework Spring en 3AL à l'ESGI.
