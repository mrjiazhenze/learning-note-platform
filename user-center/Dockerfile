FROM openjdk:8-jre-alpine
LABEL maintainer="learning-note-platform"
WORKDIR /app
COPY target/user-center.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
