# API REST de Gerenciamento de Produtos 🚀

Este projeto é uma API simples desenvolvida com **Java 21** e **Spring Boot** para praticar conceitos fundamentais de desenvolvimento web, como métodos HTTP, estruturação em camadas e manipulação de dados em memória.

## 🛠️ Tecnologias Utilizadas
* **Java 21**
* **Spring Boot 3.x**
* **Maven** (Gerenciador de dependências)

## 📌 Funcionalidades
A API permite realizar as operações básicas de um CRUD:
- **Listar todos os produtos:** `GET /produtos`
- **Buscar produto por ID:** `GET /produtos/{id}`
- **Adicionar novo produto:** `POST /produtos`
- **Atualizar parcialmente:** `PATCH /produtos/{id}`
- **Remover produto:** `DELETE /produtos/{id}`

## 🚀 Como Executar
1. Clone este repositório.
2. Certifique-se de ter o JDK 21 instalado.
3. Execute o comando `./mvnw spring-boot:run` ou inicie pela sua IDE (IntelliJ/VS Code).
4. Acesse `http://localhost:8080/produtos`.

---
Desenvolvido por [Seu Nome] como parte do desafio técnico de Spring Boot.