FROM maven:3.9.8-eclipse-temurin-21 AS build
WORKDIR /app

COPY src /app/src/
COPY pom.xml /app/

RUN mvn clean install -DskipTests

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/target/*.jar /app/app.jar

EXPOSE 8091

ENTRYPOINT ["java", "-jar", "app.jar"]