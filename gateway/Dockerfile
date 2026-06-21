FROM openjdk:8-jre-alpine
LABEL maintainer="learning-note-platform"
WORKDIR /app
COPY target/gateway.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
