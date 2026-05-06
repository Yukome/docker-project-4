FROM eclipse-temurin:11

RUN apt-get update && apt-get install -y \
    libx11-6 \
    libxext6 \
    libxrender1 \
    libxtst6 \
    libxi6 \
    && rm -rf /var/lib/apt/lists/*

COPY calc.jar /app/calc.jar
WORKDIR /app

CMD ["java", "-jar", "calc.jar"]