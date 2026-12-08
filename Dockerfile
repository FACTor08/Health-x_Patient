FROM maven:3.9.9-eclipse-temurin-24 AS build
WORKDIR /patient
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:24-jre-alpine
WORKDIR /patient
COPY --from=build /patient/target/*.jar patient.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "patient.jar"]