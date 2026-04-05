FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY target/auth-service-1.0-SNAPSHOT.jar /app/auth-service.jar
ENTRYPOINT ["java", "-jar", "auth-service.jar"]