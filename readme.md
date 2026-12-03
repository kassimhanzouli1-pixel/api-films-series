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