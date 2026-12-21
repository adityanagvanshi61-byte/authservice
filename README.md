# AuthService

Spring Boot authentication service with JWT access tokens and refresh tokens.

## Configuration

Set `JWT_SECRET` to a Base64-encoded random key of at least 32 bytes. For example,
generate one with `openssl rand -base64 32`. The application intentionally has no
default signing key.

The database defaults to `jdbc:mysql://localhost:3306/authservice`; configure
`DB_URL`, `DB_USERNAME`, and `DB_PASSWORD` for your environment. Kafka defaults
to `localhost:9092`; set `KAFKA_BOOTSTRAP_SERVERS` and optionally
`KAFKA_TOPIC_NAME` as needed.

## Build and test

Run `.\gradlew.bat test` on Windows or `./gradlew test` on Linux/macOS.
