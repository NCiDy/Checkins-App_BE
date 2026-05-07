# FROM openjdk:17.0.8-jdk-slim
# ARG JAR_FILE=target/checkins.jar
# COPY ${JAR_FILE} /checkins.jar
# EXPOSE 8080
# ENTRYPOINT ["java", "-jar", "/checkins.jar"]


FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY . .

RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]