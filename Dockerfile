FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
# Copy only pom first to leverage build cache for dependencies
COPY pom.xml ./
RUN mvn -q -e -DskipTests dependency:go-offline
# Copy sources and build
COPY src ./src
RUN mvn -q -e -DskipTests package

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/app-rbac-0.0.1-SNAPSHOT.jar app.jar
ENV JAVA_OPTS=""
EXPOSE 8080
ENTRYPOINT ["sh","-c","java $JAVA_OPTS -jar app.jar"]
