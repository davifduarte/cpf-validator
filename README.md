# CPF Validator — SBST vs LLMs

Projeto para comparar testes gerados por **EvoSuite (SBST)** versus **LLM (ChatGPT/Copilot)**.

---

## Estrutura do Projeto

```
cpf-validator/
├── src/
│   ├── main/java/com/cpf/
│   │   └── CpfValidator.java                    ← Classe principal
│   └── test/java/com/cpf/
│       ├── CpfValidator_ESTest.java              ← Testes gerados pelo EvoSuite (Parte A)
│       ├── CpfValidator_ESTest_scaffolding.java  ← Suporte EvoSuite (gerado automaticamente)
│       └── llm/
│           └── CpfValidatorLLMTest.java          ← Testes gerados por LLM (Parte B)
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md
```

---

## Pré-requisitos

- Docker Desktop instalado e rodando
- Git

> ⚠️ **Mac M1/M2**: O EvoSuite não tem suporte nativo a arm64.
> O Docker já está configurado com `platform: linux/amd64` para emulação automática — nenhuma configuração extra necessária.

> ℹ️ **Ambiente comprovado**: Java 8 + Maven 3.9 + EvoSuite 1.0.6.
> Java 11+ causa incompatibilidades com o EvoSuite. Não tente mudar a versão.

---

## Passo a Passo

### 1. Clonar e entrar no projeto
```bash
git clone <seu-repo>
cd cpf-validator
```

### 2. Build da imagem Docker
```bash
docker compose build
```

### 3. Gerar testes com EvoSuite (Parte A)
```bash
docker compose run evosuite
```
Os testes aparecerão em `src/test/java/com/cpf/`.

### 4. Adicionar testes LLM (Parte B)
Peça ao ChatGPT:
> "Gere testes JUnit 4 exaustivos para a classe CpfValidator cobrindo casos de borda."

Salve o resultado em `src/test/java/com/cpf/llm/CpfValidatorLLMTest.java`.

### 5. Rodar testes LLM
```bash
docker compose run test-llm
```

### 6. Rodar testes EvoSuite
```bash
docker compose run test-evosuite
```

### 7. PITest na suíte LLM
```bash
docker compose run pitest-llm
```
Relatório: `target/pit-reports/index.html`

### 8. PITest na suíte EvoSuite
```bash
docker compose run pitest-evosuite
```
Relatório: `target/pit-reports-evosuite/index.html`

---

## Métricas

| Métrica              | EvoSuite | LLM  |
|----------------------|----------|------|
| Nº de testes         | 18       | 31   |
| Branch Coverage %    | 98%      | 100% |
| Mutation Score %     | 61%*     | 91%  |
| Mutantes gerados     | 53       | 53   |
| Mutantes mortos      | 32*      | 48   |
| Correção manual?     | Não      | Sim  |

*Medido pelo próprio EvoSuite durante a geração. O PITest independente aferiu 0% para a suíte EvoSuite — ver relatório para análise crítica.

---

## Comandos Úteis

```bash
# Compilar apenas
docker compose run compile

# Rodar EvoSuite e salvar log
docker compose run evosuite 2>&1 | tee evosuite.log

# Limpar volumes e containers
docker compose down -v
```