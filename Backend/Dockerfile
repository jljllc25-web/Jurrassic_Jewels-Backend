########################
# 1) Build Stage
########################
FROM gradle:8.10.2-jdk17 AS builder

WORKDIR /workspace

# Copy server module contents
COPY . .

# Allow passing a Gradle profile at build time (e.g., --build-arg PROFILE=dev)
ARG PROFILE=prod

# Build the Boot JAR inside the container using the selected profile
RUN gradle clean bootJar --no-daemon -Pprofile=${PROFILE}

########################
# 2) Runtime Stage
########################
FROM openjdk:17-jdk-slim

WORKDIR /app

# Install curl for healthcheck
RUN apt-get update && apt-get install -y curl && rm -rf /var/lib/apt/lists/*

# Copy built JAR from builder stage
COPY --from=builder /workspace/build/libs/server-0.0.1-SNAPSHOT.jar app.jar

# Expose port 8080
EXPOSE 8080

# Set JVM options for Cloud Run (profile controlled by SPRING_PROFILES_ACTIVE)
ENV JAVA_OPTS="-Xmx512m -Xms256m -Dserver.port=8080"

# Health check
HEALTHCHECK --interval=30s --timeout=3s --start-period=60s --retries=3 \
  CMD curl -f http://localhost:8080/api/test/health || exit 1

# Run the application with proper binding
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar --server.address=0.0.0.0 --server.port=8080"]
