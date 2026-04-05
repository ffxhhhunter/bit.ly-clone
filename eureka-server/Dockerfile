FROM eclipse-temurin:21-jdk
WORKDIR /app
COPY target/eureka-server-1.0-SNAPSHOT.jar /app/eureka-server.jar
ENTRYPOINT ["java", "-jar", "eureka-server.jar"]