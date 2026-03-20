FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app
COPY target/scms5-trackingservice-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java","-jar","/app/app.jar"]
