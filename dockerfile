FROM openjdk:17.0.8-jdk-slim
ARG JAR_FILE=target/checkins.jar
COPY ${JAR_FILE} /checkins.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/checkins.jar"]
