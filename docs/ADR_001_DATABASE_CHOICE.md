# ADR 001: Escolha da Stack de Persistência e Integridade

**Data:** 2026-04-13
**Status:** Aceito

## Contexto
O sistema SRM Credit Engine lida com ativos financeiros multimoedas que exigem precisão decimal absoluta e garantia de que nenhuma transação seja perdida ou processada em duplicidade sob alta concorrência.

## Decisão
Optamos pelo uso do **PostgreSQL 16** como banco de dados relacional, utilizando **Flyway** para migrações e **Optimistic Locking** via JPA.

## Consequências
1. **Integridade ACID:** Garantia de que as liquidações sejam atômicas.
2. **Precisão Numérica:** Uso de tipos `numeric(19,4)` no banco e `BigDecimal` no Java para evitar erros de arredondamento.
3. **Segurança de Concorrência:** O Optimistic Locking impede que dois operadores liquidem o mesmo ativo simultaneamente, lançando uma exceção controlada caso a versão do registro mude durante a transação.
