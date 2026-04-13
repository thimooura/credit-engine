# 🚀 SRM Credit Engine - Plataforma de Liquidação Multimoedas

Este projeto é um motor de precificação e liquidação de ativos financeiros desenvolvido para o desafio técnico da **SRM Asset**. A aplicação foca em precisão decimal, integridade transacional e arquitetura escalável para operações de FIDC.

## 🛠 Tecnologias e Infraestrutura

- **Java 21** & **Spring Boot 3.x**
- **PostgreSQL 16** (Persistência com integridade ACID)
- **Flyway** (Gestão de migrations de banco de dados)
- **Docker & Docker Compose** (Containerização do ambiente)
- **Swagger/OpenAPI** (Documentação interativa da API)

## 🏛 Arquitetura e Design de Software

A solução foi implementada utilizando **Clean Architecture**, garantindo que as regras de negócio estejam isoladas de detalhes de infraestrutura.

### Padrões e Técnicas Aplicadas:
- **Strategy Pattern:** Utilizado para o cálculo de deságio dinâmico baseado no tipo de ativo (`DUPLICATA` vs `CHEQUE`).
- **Optimistic Locking:** Uso de controle de versão (`@Version`) para prevenir *race conditions* em liquidações simultâneas.
- **Padrão Money:** Uso rigoroso de `BigDecimal` com escala de 4 casas decimais para cálculos financeiros precisos.

## 📐 Documentação Técnica (Nível Sênior)

Para uma análise detalhada das decisões de engenharia, consulte a pasta `/docs`:
- **ADR (Architecture Decision Records):** Justificativa da escolha da stack em `docs/ADR_001_DATABASE_CHOICE.md`.
- **Modelagem de Dados:** Script DDL da estrutura de tabelas em `docs/sql/schema.sql`.
- **System Design:** Diagrama de fluxo e arquitetura em `docs/diagrams/c4_model.png`.

## 🚀 Como Executar

### 1. Subir o Banco de Dados (Docker)
Para evitar conflitos com instâncias locais do Postgres, o banco está configurado para a porta **5433**:

```bash
sudo docker compose up -d
2. Build e Execução da API
Bash

./mvnw clean install
java -jar target/credit-engine-0.0.1-SNAPSHOT.jar

🔌 API Endpoints (Swagger)
A documentação interativa pode ser acessada em:
👉 http://localhost:8080/swagger-ui.html

Exemplo de Requisição (POST /api/settlements):

JSON

{
  "faceValue": 1000,
  "termInDays": 30,
  "assetType": "DUPLICATA",
  "fromCurrency": "USD",
  "toCurrency": "BRL"
}
🤖 Uso de IA (AI as a Co-Pilot)
Conforme exigido pelos requisitos do desafio, os detalhes sobre o uso de LLMs no auxílio do desenvolvimento, scaffolding e refatoração estão documentados no arquivo:
👉 AI_USAGE.md (na raiz do projeto).

Desenvolvido por Moura - 2026
