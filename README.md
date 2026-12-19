# Pedidos API – Arquitetura em Camadas

API REST de gestão de pedidos de uma loja, construída como **prova de conceito (POC)** para estudo e portfólio.

> 🚧 Projeto em construção. Este README será atualizado a cada etapa.

## Objetivo

Demonstrar, de forma didática, a **arquitetura em camadas** em uma aplicação Spring Boot, com responsabilidades bem separadas entre:

- **Apresentação** (Controller): recebe as requisições HTTP e valida os dados de entrada.
- **Negócio** (Service): concentra as regras de negócio e as transações.
- **Dados** (Repository): faz o acesso ao banco de dados com Spring Data JPA.

O domínio envolve **Cliente**, **Produto** e **Pedido**, com regras reais como controle de estoque, cálculo do total do pedido e ciclo de vida do status (criado, pago, enviado, entregue e cancelado).

## Stack

- Java 21
- Spring Boot 4
- Spring Data JPA
- PostgreSQL (via Docker)
- H2 (testes)
- Flyway (migrations)
- Bean Validation
- springdoc-openapi (Swagger UI)
- Maven