# Etapa 1: el JDK compila el proyecto con el Gradle Wrapper del repositorio.
FROM eclipse-temurin:25-jdk AS build
WORKDIR /workspace

COPY gradlew build.gradle settings.gradle ./
COPY gradle ./gradle
RUN chmod +x gradlew
COPY src ./src
RUN ./gradlew --no-daemon bootJar

# Etapa 2: para ejecutar solo hacen falta el JRE y el JAR, sin Gradle ni fuentes.
FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build --chown=10001:10001 /workspace/build/libs/*.jar app.jar

# Usuario sin privilegios de administrador.
USER 10001:10001
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
