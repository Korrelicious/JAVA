# Bokningssystem

Ett skalbart bokningssystem som REST API. Byggt med Java, Spring Boot, PostgreSQL, Docker och Nginx.

## Arkitektur

```
Klient → Nginx (port 80) → api (3 instanser) → PostgreSQL
```

## Förutsättningar

- Docker Desktop
- Git

## Miljövariabler

| Variabel | Beskrivning | Standardvärde |
|---|---|---|
| DB_NAME | Databasens namn | bookingdb |
| DB_USER | Databasanvändare | postgres |
| DB_PASSWORD | Databaslösenord | postgres |

Kopiera `.env.example` till `.env` och ändra värdena vid behov:

```
cp .env.example .env
```

(Windows PowerShell: `Copy-Item .env.example .env`)

Skapar du ingen `.env` används standardvärdena. `DB_HOST` och `DB_PORT` sätts automatiskt av Docker Compose.

## Starta projektet

1. Klona repot och byt till rätt gren:

```
git clone https://github.com/Korrelicious/JAVA.git
cd JAVA
git checkout Bokningssystem
```

2. Starta hela systemet (databas, tre API-instanser och Nginx):

```
docker compose up -d --build --scale api=3
```

3. Kontrollera att allt körs:

```
docker compose ps
```

Du ska se tre `api`, en `db` och en `nginx`.

## Databasen

PostgreSQL startas automatiskt av Docker Compose (tjänsten `db`). Datan sparas i en Docker volume (`pgdata`) och finns kvar när containrarna startas om. Tabellen skapas automatiskt av appen.

## Adress

API:et nås via Nginx på:

```
http://localhost
```

Klienten pratar alltså aldrig direkt med en backend-instans.

## Endpoints

| Metod | Adress | Beskrivning |
|---|---|---|
| GET | /bookings | Hämta alla bokningar |
| GET | /bookings/{id} | Hämta en bokning |
| POST | /bookings | Skapa en bokning |
| PUT | /bookings/{id} | Uppdatera en bokning |
| DELETE | /bookings/{id} | Ta bort en bokning |
| GET | /instance | Visar vilken instans som svarar |

Exempel på body för POST/PUT:

```json
{
  "name": "Anna",
  "email": "anna@example.com",
  "dateTime": "2026-11-15T18:30:00",
  "numberOfPeople": 4,
  "status": "PENDING"
}
```

Status kan vara `PENDING`, `CONFIRMED` eller `CANCELLED`.

## Testa load balancing

Skicka `GET http://localhost/instance` flera gånger. Varje svar innehåller containerns hostname:

```json
{ "instance": "a1b2c3d4e5f6" }
```

Du ska se tre olika värden som växlar.

## Testa att en instans stoppas

1. Lista containers och notera namnet på en api-container (t.ex. `<mappnamn>-api-1`):

```
docker compose ps
```

2. Stoppa den med namnet du hittade:

```
docker stop <namnet-på-api-containern>
```

3. Skicka `GET http://localhost/instance` flera gånger. Du ska nu se två olika hostnames.
4. Skicka `GET http://localhost/bookings`. Bokningarna ska finnas kvar i PostgreSQL.
5. Starta instansen igen:

```
docker start <namnet-på-api-containern>
```

## Stoppa systemet

```
docker compose down
```

Lägg till `-v` för att även ta bort databasens data.