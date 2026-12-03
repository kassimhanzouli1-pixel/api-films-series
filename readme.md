# api-films-series

A Spring Boot application using Java 21, Maven, and PostgreSQL. Docker Compose starts the application and its database together.

## Équipe

- PIERROT Alexandra
- HANZOULI Kassim

## Le projet

API REST qui gère des films, des séries et leurs épisodes (projet R3.03, BUT2 Informatique).

- **Film** : titre, genre, année de sortie, durée en minutes
- **Série** : titre, genre, année de début
- **Épisode** : titre, numéro de saison, numéro d'épisode, durée en minutes

Relation : une série a plusieurs épisodes (One-to-Many) et un épisode appartient à une seule série (Many-to-One). Supprimer une série supprime aussi ses épisodes.

Architecture en couches : Controller (DTO) → Service (interface + implémentation) → Repository → Entity.

## Authentification

Toutes les URL de l'API demandent un jeton JWT, sauf la connexion et Swagger.

1. Se connecter avec `POST /auth/login`, body au format `application/x-www-form-urlencoded` :

| Champ | Exemple |
|---|---|
| username | kassim |
| password | kassim123 |

Réponse `200` :

```json
{ "access_token": "eyJhbGciOi...", "refresh_token": "eyJhbGciOi..." }
```

Identifiants incorrects : `401`.

2. Envoyer le jeton dans le header de chaque requête :

```
Authorization: Bearer <access_token>
```

Sans jeton ou avec un jeton invalide : `401`. Le jeton est valable 1 heure.

Comptes créés au démarrage : `kassim` / `kassim123` et `alexandra` / `alexandra123`.

## Swagger

Documentation interactive : <http://localhost:8084/swagger-ui.html>. Pour tester les endpoints protégés : se connecter avec `/auth/login`, copier l'`access_token`, puis le coller avec le bouton **Authorize**.

## Documentation de l'API

URL de base : `http://localhost:8084` (app lancée depuis l'IDE) ou `http://localhost:8080` (app lancée avec Docker Compose).

### Films : `/films`

| Verbe | URL | Body | Codes |
|---|---|---|---|
| POST | /films | FilmRequest | 201, 400 |
| GET | /films | aucun | 200 |
| GET | /films/{id} | aucun | 200, 404 |
| PUT | /films/{id} | FilmRequest | 200, 400, 404 |
| DELETE | /films/{id} | aucun | 204, 404 |

```json
{ "titre": "Inception", "genre": "Science-fiction", "anneeSortie": 2010, "dureeMinutes": 148 }
```

### Séries : `/series`

| Verbe | URL | Body | Codes |
|---|---|---|---|
| POST | /series | SerieRequest | 201, 400 |
| GET | /series | aucun | 200 |
| GET | /series/{id} | aucun | 200, 404 |
| PUT | /series/{id} | SerieRequest | 200, 400, 404 |
| DELETE | /series/{id} | aucun | 204, 404 |
| GET | /series/{id}/infos | aucun | 200, 404 |

`GET /series/{id}/infos` va chercher la série sur l'API publique TVMaze à partir de son titre, et renvoie ses genres, sa date de première diffusion, sa note et son résumé. Réponse `404` si la série n'existe pas dans la base ou sur TVMaze.

```json
{ "titre": "Dark", "genre": "Science-fiction", "anneeDebut": 2017 }
```

### Épisodes : `/episodes`

| Verbe | URL | Body | Codes |
|---|---|---|---|
| POST | /episodes | EpisodeRequest | 201, 400, 404 (série inconnue) |
| GET | /episodes | aucun | 200 |
| GET | /episodes/{id} | aucun | 200, 404 |
| PUT | /episodes/{id} | EpisodeRequest | 200, 400, 404 |
| DELETE | /episodes/{id} | aucun | 204, 404 |

```json
{ "titre": "Secrets", "numeroSaison": 1, "numeroEpisode": 1, "dureeMinutes": 51, "serieId": 1 }
```

## Tests

La collection Bruno est dans le dossier `bruno/API films-series/` : l'ouvrir dans Bruno (Open Collection sur ce dossier), puis clic droit → Run.

## Requirements

- Docker Engine or Docker Desktop
- Docker Compose (`docker-compose` command)

## Launch

From the project root, run:

```bash
docker compose up
```

Compose builds the application image, starts PostgreSQL, waits for the database to become healthy, and then starts the application. On the first launch, building the image may take a few minutes.

Once the application has started, it is available at <http://localhost:8080>. PostgreSQL is exposed on `localhost:5433`.

To run the containers in the background instead, use `docker-compose up -d`. To stop them, run `docker-compose down` from the project root.

The Compose configuration uses a named volume (`postgres_data`) to retain database data when the containers are stopped.

Adminer is available at <http://localhost:8081/?pgsql=postgres&username=postgres&db=base_db> for managing the PostgreSQL database through a web interface.

## Reset the database

If the database is in a bad state and you want to start over, run:

```bash
docker compose down -v
docker compose up -d
```

The `-v` option deletes the database volume, so **all stored database data will be permanently removed**. The second command recreates the containers in the background.