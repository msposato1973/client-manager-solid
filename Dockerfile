FROM eclipse-temurin:21-jdk-alpine
VOLUME /tmp
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
LABEL authors="maxp7"
ENTRYPOINT ["top", "-b"]
CMD ["java","-jar","/app.jar"]
# To build the Docker image, use:
# docker build -t cake-manager .
# To run the Docker container, use:
# docker run -p 8282:8282 cake-manager
# To run the Docker container with environment variables, use:
# docker run -p 8282:8282 -e DB_URL=jdbc:hsqldb:file:./data/cake-manager-db -e JAVA_OPTS="-Xmx512m" cake-manager
# To run the Docker container with a specific database URL, use:
# docker run -p 8282:8282 -e DB_URL=jdbc:hsqldb:file:./data/cake-manager-db cake-manager
