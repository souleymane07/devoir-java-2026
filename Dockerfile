FROM openjdk:17-ea-17-jdk-slim-buster
LABEL maintainer="Ton Nom <ton.email@example.com>"
COPY target/achat-en-ligne-ms-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","app.jar"]
EXPOSE 8080