# Etapa 1: compila el JAR, incluidos los mappers que genera MapStruct.
FROM eclipse-temurin:25-jdk AS build
WORKDIR /workspace

COPY gradlew build.gradle settings.gradle ./
COPY gradle ./gradle
RUN chmod +x gradlew
COPY src ./src
RUN ./gradlew --no-daemon bootJar

# Etapa 2: la misma imagen funciona con H2 o PostgreSQL según el perfil activo.
FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build --chown=10001:10001 /workspace/build/libs/*.jar app.jar

# .env no se copia: Compose entrega las credenciales como variables de entorno.
USER 10001:10001
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
