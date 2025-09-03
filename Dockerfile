# Use OpenJDK 21 slim as base image
FROM openjdk:21-jdk-slim

# Set metadata
LABEL maintainer="BCA Digital"
LABEL description="Credit Simulator Application"
LABEL version="1.0"

# Set working directory
WORKDIR /app

# Create non-root user for security
RUN groupadd -r appuser && useradd -r -g appuser appuser

# Copy the JAR file
COPY bin/credit_simulator.jar /app/credit_simulator.jar

# Change ownership to appuser
RUN chown -R appuser:appuser /app

# Switch to non-root user
USER appuser

# Expose port (if needed for future web interface)
# EXPOSE 8080

# Set JVM options for better container performance
ENV JAVA_OPTS="-Xms64m -Xmx128m -XX:+UseContainerSupport"

# Health check (optional)
HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
    CMD java -version || exit 1

# Run the application
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar credit_simulator.jar"]