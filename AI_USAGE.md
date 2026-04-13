# 🤖 Relatório de Uso de IA - SRM Credit Engine

Este documento detalha a colaboração com IA para o desenvolvimento deste desafio.

### 🎯 Estratégia de Prompts
- **Scaffolding:** Geração da estrutura base Spring Boot 3 e Java 21.
- **Pattern Design:** Implementação do Strategy Pattern para os cálculos de deságio de Duplicatas e Cheques.
- **Docker:** Configuração de ambiente isolado para PostgreSQL.

### 🔍 Análise Crítica
- **Eficiência:** Redução drástica no tempo de escrita de códigos repetitivos (Boilerplate).
- **Ajustes Manuais:** Foi necessária intervenção humana crítica para garantir o uso de `BigDecimal` em vez de `Double` (essencial para o mercado financeiro) e para configurar o `Optimistic Locking` (@Version) na persistência, garantindo integridade ACID.
