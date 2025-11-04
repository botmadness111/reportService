FROM openjdk:21-jdk-slim

WORKDIR /app

COPY build/libs/*.jar reportService.jar

ENTRYPOINT ["java", "-jar", "reportService.jar"]