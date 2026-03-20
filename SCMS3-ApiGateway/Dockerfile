FROM eclipse-temurin:17-jdk-jammy
WORKDIR /app
COPY target/scms3-apigateway-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
