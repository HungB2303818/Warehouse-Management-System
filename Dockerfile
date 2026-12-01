# ---- build stage ----
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /build

# Warm the dependency layer separately from the source so edits don't re-download.
COPY pom.xml .
RUN mvn -B -q dependency:go-offline

COPY src ./src
RUN mvn -B -q clean package -DskipTests -P '!dev'

# ---- runtime stage ----
FROM eclipse-temurin:21-jre-jammy AS runtime

# Never run the app as root.
RUN groupadd --system app && useradd --system --gid app --home /app app
WORKDIR /app

COPY --from=build /build/target/*.jar app.jar
RUN chown -R app:app /app
USER app

ENV SERVER_ADDRESS=0.0.0.0 \
    SERVER_PORT=8080 \
    SPRING_PROFILES_ACTIVE=prod \
    JAVA_TOOL_OPTIONS="-XX:MaxRAMPercentage=75 -XX:+ExitOnOutOfMemoryError -Djava.security.egd=file:/dev/./urandom"

# Documentation only. Ignored by Docker at runtime - the real mapping comes from
# `ports:` in docker-compose.yml or from the platform (Render injects PORT).
# This declares that the container listens on port
EXPOSE 8080

# The app binds server.port=${PORT:${SERVER_PORT:8080}} in the prod profile, so the
# probe has to resolve the port the same way instead of assuming 8080. Nested
# expansion mirrors Spring's resolution order exactly.
HEALTHCHECK --interval=30s --timeout=3s --start-period=40s --retries=3 \
    CMD wget -qO- "http://127.0.0.1:${PORT:-${SERVER_PORT:-8080}}/actuator/health/readiness" || exit 1

ENTRYPOINT ["java", "-jar", "app.jar"]
