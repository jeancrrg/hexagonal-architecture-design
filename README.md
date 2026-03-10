# Hexagonal Architecture Design

![Apache Maven](https://img.shields.io/badge/Apache%20Maven-C71A36?style=for-the-badge&logo=Apache%20Maven&logoColor=white)
![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![GitHub](https://img.shields.io/badge/github-%23121011.svg?style=for-the-badge&logo=github&logoColor=white)
![Postgres](https://img.shields.io/badge/postgres-%23316192.svg?style=for-the-badge&logo=postgresql&logoColor=white)

## 📌 Sobre o projeto

Este projeto foi desenvolvido com o objetivo de **estudar e aplicar os conceitos da Arquitetura Hexagonal (Ports and Adapters)**.

A aplicação originalmente possuía uma arquitetura **MVC tradicional**, porém foi **refatorada e reestruturada para Arquitetura Hexagonal**, visando melhorar:

- Separação de responsabilidades
- Testabilidade
- Baixo acoplamento
- Independência de frameworks e infraestrutura

A arquitetura hexagonal permite que o **domínio da aplicação fique isolado das camadas externas**, como banco de dados, APIs e frameworks.

---

## 🏗 Arquitetura

A aplicação segue o padrão de **Arquitetura Hexagonal**, também conhecida como **Ports and Adapters**.

### Benefícios

- O **domínio não depende de frameworks**
- Facilita **testes unitários**
- Permite **trocar infraestrutura facilmente**
- Mantém a lógica de negócio isolada

---

## 🚀 Tecnologias utilizadas

A aplicação foi desenvolvida utilizando as seguintes tecnologias:

- **Java 21**
- **Spring Boot**
- **Maven**
- **PostgreSQL**
- **Lombok**
- **MapStruct**

### Bibliotecas auxiliares

- **Lombok** → Redução de código boilerplate (getters, setters, builders)
- **MapStruct** → Mapeamento automático entre entidades e DTOs

---


### Descrição das camadas

| Camada | Responsabilidade |
|------|------|
| **Domain** | Contém as regras de negócio da aplicação |
| **Application** | Implementa os casos de uso |
| **Ports** | Interfaces que definem comunicação entre camadas |
| **Adapters** | Implementações que conectam a aplicação ao mundo externo |

---

## 🗄 Banco de dados

A aplicação utiliza o banco de dados:

- **PostgreSQL**

Ele é responsável pela persistência das entidades da aplicação.

---

## ⚙️ Como executar o projeto

### Pré-requisitos

- Java 21
- Maven
- PostgreSQL

### Passos

1. Clone o repositório

```bash
git clone <url-do-repositorio>
```

2. Execute a aplicação

```bash
mvn spring-boot:run
```