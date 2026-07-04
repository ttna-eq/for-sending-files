# User API Application

Minimal Spring Boot REST API for Java 17+.

This project returns JSON responses directly, so it does not need a `view` directory.
The `repository` package is an in-memory data layer, not a database connection.

## Structure

- `controller`: receives HTTP requests and returns JSON responses.
- `service`: contains business logic and manual validation.
- `repository`: stores users in memory.
- `model`: contains response/request data shapes.
- `exception`: converts application errors into JSON HTTP responses.

## Endpoints

- `GET /`
- `GET /users`
- `GET /users/{userId}`
- `POST /users`
- `PUT /users/{userId}`
- `DELETE /users/{userId}`
- `GET /api/health`

## Swagger

After the application starts, open Swagger UI in a browser:

```text
http://localhost:8080/swagger-ui.html
```

The generated OpenAPI JSON is available at:

```text
http://localhost:8080/v3/api-docs
```

## Example User JSON

```json
{
  "name": "Glenna Reichert",
  "username": "Delphine",
  "email": "Chaim_McDermott@dana.io",
  "phone": "(775)976-6794 x41206",
  "website": "conrad.com"
}
```

## Run Without Docker

Prerequisites:

- Java 17 or higher
- Maven 3.9 or higher

Start the backend:

```bash
mvn spring-boot:run
```

Test that it is running:

```bash
curl http://localhost:8080/users
```

## Test

Run all automated tests:

```bash
mvn test
```

Run linting:

```bash
mvn -DskipTests checkstyle:check
```

Run the full local verification used by CI:

```bash
mvn verify
```

## GitHub Actions

The CI workflow is defined in `.github/workflows/ci.yml`.

It runs on pushes and pull requests to `main`:

- unit tests with `mvn -B test`
- linting with `mvn -B -DskipTests checkstyle:check`

## Docker

Prerequisites:

- Docker Desktop, OrbStack, or another working Docker runtime

Docker does not require Java or Maven installed on your machine because the image build uses a Maven + Java 17 build stage.

Build the image:

```bash
docker build -t user-api-application .
```

Run the container:

```bash
docker run --rm -p 8080:8080 user-api-application
```

Test the running container:

```bash
curl http://localhost:8080/users
```

Swagger UI is also available from the container:

```text
http://localhost:8080/swagger-ui.html
```
