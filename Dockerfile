# My K8S App - Mohit Gadilohar
# Jenkins first runs "mvn clean package", which creates target/app.jar
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY target/app.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
