FROM eclipse-temurin:17-jdk-jammy

WORKDIR /app

COPY ./build/libs/backend-0.0.1-SNAPSHOT.jar backend.jar

EXPOSE 8082

ENTRYPOINT ["java", "-jar", "backend.jar"]
