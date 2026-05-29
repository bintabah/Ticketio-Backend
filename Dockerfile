# Stage 1: Build
FROM maven:3.9-eclipse-temurin-11 AS builder
WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -q

COPY src ./src
RUN mvn compile dependency:copy-dependencies \
    -DoutputDirectory=target/dependency \
    -DskipTests \
    -q

# Stage 2: Runtime (JRE only, ~180 MB vs ~500 MB with JDK)
FROM eclipse-temurin:11-jre-jammy
WORKDIR /app

COPY --from=builder /app/target/classes ./classes
COPY --from=builder /app/target/dependency ./dependency

ENV PORT=8081
EXPOSE 8081

CMD java -cp "classes:dependency/*" server.RestServer
