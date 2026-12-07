# Campus Events REST API

A Spring Boot REST API for creating campus events, listing all events, and
registering attendees. Event data is kept in memory and is cleared when the
application stops.

## Run the application

Install a Java 17 JDK and Maven, then run these commands from the project
directory:

```text
mvn spring-boot:run
```

The API is available at `http://localhost:8080`.

## Endpoints

### Create an event

`POST /api/events`

```json
{
  "title": "Campus Welcome Night",
  "description": "Meet other students and enjoy food and games.",
  "location": "Student Center",
  "date": "2026-12-15"
}
```

Returns `201 Created` with the new event and a `Location` header.

### List all events

`GET /api/events`

Returns an array of events, including each event's registered attendees.

### Register for an event

`POST /api/events/{eventId}/registrations`

```json
{
  "name": "Ava Patel"
}
```

Returns the updated event. A missing event returns `404 Not Found`; registering
the same name more than once returns `409 Conflict`. Event titles, descriptions,
locations, dates, and attendee names are validated.

## Test with Postman or a browser

In Postman, create a `POST` request to `http://localhost:8080/api/events`, set
the body type to **raw / JSON**, and send the event JSON above. Use
`GET http://localhost:8080/api/events` to see the event, then send the
registration JSON to `POST /api/events/1/registrations`.

To check the list endpoint in a browser, open
`http://localhost:8080/api/events`. Browser address bars support the `GET`
request; use Postman for the `POST` requests.

## Run tests

```text
mvn test
```
