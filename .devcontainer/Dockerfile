FROM maven:3.8.7-eclipse-temurin-17

WORKDIR /workspace

COPY . /workspace

EXPOSE 8080 8081 8082

CMD ["mvn", "jetty:run", "-Djetty.http.port=8081"]