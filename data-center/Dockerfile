FROM openjdk:8-jre-alpine
LABEL maintainer="learning-note-platform"
WORKDIR /app
COPY target/data-center.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"]
