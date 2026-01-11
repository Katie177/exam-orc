FROM maven:3.8.8-eclipse-temurin-21-alpine AS builder
WORKDIR /app


COPY pom.xml .
RUN mvn dependency:go-offline

COPY src src

RUN mvn clean package -DskipTests


FROM eclipse-temurin:21.0.2_13-jre-alpine
WORKDIR /app

RUN apk add --no-cache curl

COPY --from=builder /app/target/sentiment-0.0.1-SNAPSHOT.jar app.jar

RUN addgroup -g 1001 -S appuser && \
    adduser -u 1001 -S appuser -G appuser
USER appuser

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]