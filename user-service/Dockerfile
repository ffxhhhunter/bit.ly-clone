FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY target/user-service-1.0-SNAPSHOT.jar /app/user-service.jar
ENTRYPOINT ["java", "-jar", "user-service.jar"]