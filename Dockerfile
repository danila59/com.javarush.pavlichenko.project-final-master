
FROM maven:3.8.5-openjdk-17 AS builder
WORKDIR /app


COPY pom.xml .
COPY lombok.config .
RUN mvn dependency:go-offline


COPY src ./src

COPY resources ./resources
COPY config ./config

RUN mvn clean package -DskipTests


FROM openjdk:17-jdk-alpine
WORKDIR /app

RUN mkdir -p logs && \
    addgroup -S spring && \
    adduser -S spring -G spring && \
    chown -R spring:spring /app/logs

COPY --from=builder /app/target/jira-1.0.jar app.jar

COPY --from=builder /app/resources /app/resources
COPY --from=builder /app/config /app/config

USER spring:spring
EXPOSE 8080

ENTRYPOINT ["java", "-Xmx512m", "-Xms256m", "-jar", "-Dspring.profiles.active=prod", "app.jar"]