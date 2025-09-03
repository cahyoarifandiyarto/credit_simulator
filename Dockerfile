FROM openjdk:21-jdk-slim

LABEL maintainer="Cahyo Arif Andiyarto"
LABEL description="Credit Simulator Application"
LABEL version="1.0"

WORKDIR /app

RUN groupadd -r appuser && useradd -r -g appuser appuser

COPY bin/credit_simulator.jar /app/credit_simulator.jar

RUN chown -R appuser:appuser /app

USER appuser

ENV JAVA_OPTS="-Xms64m -Xmx128m -XX:+UseContainerSupport"

HEALTHCHECK --interval=30s --timeout=3s --start-period=5s --retries=3 \
    CMD java -version || exit 1

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar credit_simulator.jar"]