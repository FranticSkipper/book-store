FROM maven:4.0.0-rc-7-eclipse-temurin-17 as maven_build
WORKDIR /app
COPY ./pom.xml .
COPY ./checkstyle.xml .
RUN mvn dependency:go-offline

COPY ./src ./src
RUN mvn clean package -DskipTests

FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=maven_build /app/target/*.jar app.jar

CMD ["java", "-jar", "./app.jar"]