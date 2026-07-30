# 💊 E-Commerce Farmácia — API REST Java & Spring Boot

<p align="center">
  <img src="https://img.shields.io/badge/Java-17+-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white" />
  <img src="https://img.shields.io/badge/Swagger-OpenAPI3-85EA2D?style=for-the-badge&logo=swagger&logoColor=black" />
  <img src="https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white" />
  <img src="https://img.shields.io/badge/Insomnia-Tested-5849BE?style=for-the-badge&logo=insomnia&logoColor=white" />
</p>

> **Avaliação de Desempenho — Bloco 02 | Generation Brasil**  
> Backend de um e-commerce farmacêutico com mapeamento relacional $1:N$ entre Categorias e Produtos, regras de validação de negócios, CRUDs completos e documentação interativa via Swagger.

---

## 📌 Navegação Rápida

<details>
<summary><b>📂 Clique para abrir o menu de conteúdos</b></summary>
<br>

- [🛠️ Tech Stack](#-tech-stack)
- [📊 Mapeamento de Banco de Dados (DER)](#-mapeamento-de-banco-de-dados-der)
- [📖 Documentação Interativa (Swagger)](#-documentação-interativa-swagger)
- [🛣️ Mapeamento de Rotas & Endpoints](#-mapeamento-de-rotas--endpoints)
- [💻 Como Rodar o Projeto](#-como-rodar-o-projeto)
- [👩‍💻 Autora](#-autora)

</details>

---

## 🛠️ Tech Stack

<details>
<summary><b>🔍 Clique para abrir a lista completa de ferramentas</b></summary>
<br>

- **Linguagem principal:** Java 17
- **Framework:** Spring Boot 3
- **Persistência de Dados:** Spring Data JPA / Hibernate
- **Documentação de API:** Swagger / SpringDoc OpenAPI 3
- **Validação de Atributos:** Bean Validation (`@NotBlank`, `@NotNull`, `@Size`, `@Positive`)
- **Banco de Dados:** MySQL
- **IDE:** Spring Tool Suite (STS) / Eclipse
- **Testes de Integração:** Insomnia
- **Versionamento:** Git & GitHub

</details>

---

## 📊 Mapeamento de Banco de Dados (DER)

<details>
<summary><b>📐 Clique para visualizar a estrutura do Relacionamento 1:N</b></summary>
<br>

```text
┌───────────────────────────┐         ┌───────────────────────────┐
│         CATEGORIA         │         │          PRODUTO          │
├───────────────────────────┤         ├───────────────────────────┤
│ PK  id          (BIGINT)  │ 1     N │ PK  id          (BIGINT)  │
│     tipo        (VARCHAR) │─────────│     nome        (VARCHAR) │
│     descricao   (VARCHAR) │         │     descricao   (VARCHAR) │
└───────────────────────────┘         │     quantidade  (INT)     │
                                      │     preco       (DECIMAL) │
                                      │ FK  categoria_id(BIGINT)  │
                                      └───────────────────────────┘
