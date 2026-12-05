# TaiVD_Springboot_Sesion03_BTVN01

## PostgreSQL

Start the local PostgreSQL database:

```sh
docker compose up -d
```

The container is named `ci-cd`. PostgreSQL is available at `localhost:5433`
with database `cicd`, user `postgres`, and the local-development password from
`compose.yaml`. Spring Boot creates or updates the JPA tables on startup. The
API reads and writes instructors, courses, and enrollments in PostgreSQL; the
database starts empty, so create records through the API before listing them.

Override connection details with `DB_URL`, `DB_USERNAME`, and `DB_PASSWORD`
when they differ from the Compose defaults. To customize PostgreSQL itself,
set `POSTGRES_DB`, `POSTGRES_USER`, and `POSTGRES_PASSWORD` in a local `.env`
file before the database volume is first initialized.

Stop the database without deleting its data:

```sh
docker compose down
```
