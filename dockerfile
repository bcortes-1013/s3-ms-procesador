# ---------- ETAPA 1: CONSTRUCCIÓN ----------
FROM maven:3.9-eclipse-temurin-17 AS buildstage
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

# ---------- ETAPA 2: EJECUCIÓN ----------
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=buildstage /app/target/*.jar app.jar
# No necesitan wallet, así que entran directo
ENTRYPOINT ["java", "-jar", "app.jar"]