# NotesApplication

[Home lab](../README.md) · [API walkthrough](../Laboratorium.md)

This is a sanitized, buildable snapshot of the Windows project. Edits on Windows do not automatically change this copy.

## Build from the repository root

Use Maven 3.9 and JDK 21. Check the active JDK with `mvn -v`, then run:

```sh
mvn -B clean verify
```

The root POM collects the application module. Maven compiles for Java 21, runs three controller tests and packages the executable JAR under `NotesApplication/target/`. Alternatively, open the module POM in NetBeans. To build only the container image, run `docker build -t notes-application:dev ./NotesApplication` from the repository root. Building does not deploy the app.

## What the tests establish

The tests call the controller with a recording JDBC substitute. They check invalid titles, the one- and 200-character boundaries, parameter order and missing rows. They do not start a server, test HTTP serialization or contact PostgreSQL. A successful build alone cannot confirm persistence.

## Runtime prerequisites

The application needs a disposable PostgreSQL database and the standard Spring datasource URL, username and password environment variables. Supply these privately at runtime. Schema initialization defaults to off in this copy. Review [the schema](src/main/resources/schema.sql) and provision the table in the intended development database before running the JAR. The local launcher, database contents and machine-specific configuration are excluded. Keep the API isolated until access control is in place.
