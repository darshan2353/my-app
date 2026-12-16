FROM eclipse-temurin:25-jre-alpine
WORKDIR /app
COPY target/my-app-1.0-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-cp", "app.jar", "com.mycompany.app.App"]
