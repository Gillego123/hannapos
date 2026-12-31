# Hanna POS

A Vaadin Flow application secured with Spring Security.

## Run locally

Requirements: Java 21 or newer and Maven.

```sh
mvn spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080). Spring Security prints a
temporary generated password in the application log at startup; sign in with
the username `user` and that password. The root page requires authentication,
and signing out returns to the login page.

The generated account is for local development. Configure a real user store
and credentials before deploying the application.

## Logging

The application uses Spring Boot's SLF4J API with Logback. Logs are written to
the console and to `logs/hannapos.log`; archived files rotate at 10 MB, with
30 days of history and a 1 GB total archive limit.

- Set `HANNA_LOG_LEVEL` to change the `com.hannapos` log level (for example,
  `DEBUG` during local development).
- Set `HANNA_LOG_FILE` to change the active log file path.

Avoid logging passwords, tokens, payment details, or other sensitive data.