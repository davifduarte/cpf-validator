# =============================================================
# Dockerfile - CPF Validator (EvoSuite 1.0.6 + Java 8)
# Ambiente comprovado: Java 8 + Maven 3.9 + EvoSuite 1.0.6
# Compatível com Mac M1/M2 via --platform linux/amd64
# =============================================================
FROM --platform=linux/amd64 maven:3.9.6-eclipse-temurin-8

WORKDIR /app

# Baixar EvoSuite 1.0.6 JAR direto do GitHub
RUN apt-get update && apt-get install -y wget && rm -rf /var/lib/apt/lists/* \
    && wget -q https://github.com/EvoSuite/evosuite/releases/download/v1.0.6/evosuite-1.0.6.jar \
       -O /opt/evosuite.jar

# Copiar pom.xml e cachear dependências
COPY pom.xml .
RUN mvn dependency:resolve -q 2>/dev/null || true

# Copiar código fonte
COPY src ./src

CMD ["mvn", "compile", "-q"]