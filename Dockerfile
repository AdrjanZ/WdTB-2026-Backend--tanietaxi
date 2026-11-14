FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src src
RUN mvn -B -q -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
ENV SPRING_H2_CONSOLE_SETTINGS_WEB_ALLOW_OTHERS=true
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
