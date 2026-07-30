# 💊 Farmácia Digital — API RESTful (Spring Boot)

> **Projeto Final — Bloco 02 | Generation Brasil**  
> Sistema e-commerce de gerenciamento para farmácia com suporte ao cadastro de categorias e produtos interligados por um relacionamento bidirecional do tipo $1:N$.

---

## 📋 Sumário
<details>
<summary><b>Clique para expandir o Sumário</b></summary>

- [Sobre o Projeto](#-sobre-o-projeto)
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)
- [Diagrama de Entidade e Relacionamento (DER)](#-diagrama-de-entidade-e-relacionamento-der)
- [Funcionalidades e Endpoints](#-funcionalidades-e-endpoints)
- [Como Executar a Aplicação](#-como-executar-a-aplicação)
- [Autoria](#-autoria)

</details>

---

## 🎯 Sobre o Projeto

Este projeto consiste em uma API REST desenvolvida em **Java** com o framework **Spring Boot** para gerenciamento de um e-commerce de farmácia. A aplicação resolve o desafio de organização de estoque e categorização de itens, implementando validações de dados e persistência em banco de dados relacional.

---

## 🛠️ Tecnologias Utilizadas

<details>
<summary><b>Clique para ver as tecnologias e ferramentas</b></summary>

* **Linguagem:** Java 17+
* **Framework Backend:** Spring Boot 3+
* **Mapeamento/ORM:** Spring Data JPA / Hibernate
* **Validação:** Jakarta Bean Validation (`@NotBlank`, `@NotNull`, etc.)
* **Banco de Dados:** MySQL / H2 Database
* **Testes de API:** Insomnia
* **Gerenciador de Dependências:** Maven
* **Controle de Versão:** Git & GitHub

</details>

---

## 📐 Diagrama de Entidade e Relacionamento (DER)

<details>
<summary><b>Clique para ver a estrutura da base de dados</b></summary>

```text
       +-------------------+               +-------------------+
       |     CATEGORIA     |               |      PRODUTO      |
       +-------------------+               +-------------------+
       | PK  id            |<------------->| PK  id            |
       |     tipo          | 1           N |     nome          |
       |     descricao     |               |     descricao     |
       +-------------------+               |     quantidade    |
                                           |     preco         |
                                           | FK  categoria_id  |
                                           +-------------------+
