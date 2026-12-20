FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /project

COPY pom.xml .
COPY src ./src

RUN mvn -B verify

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /project/target/*.jar app.jar

USER 10001:10001

ENTRYPOINT ["java", "-jar", "app.jar"]
