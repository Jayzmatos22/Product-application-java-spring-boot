# 📦 Projeto API Produtos

<div align="left">
  <img src="https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/apache_maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white" />
  <img src="https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white" />
  <img src="https://img.shields.io/badge/jpa-59666C?style=for-the-badge&logo=hibernate&logoColor=white" />
  <img src="https://img.shields.io/badge/H2%20Database-003060?style=for-the-badge&logo=databricks&logoColor=white" />
</div>

---

### 📝 Descrição
Esta é uma **API RESTful** desenvolvida com Spring Boot para o gerenciamento de produtos. O projeto permite realizar todas as operações de um **CRUD** (Create, Read, Update e Delete), utilizando persistência de dados e validações.



---

### 🚀 Funcionalidades (Endpoints)

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| **GET** | `/produtos` | Lista todos os produtos cadastrados. |
| **GET** | `/produtos/{id}` | Busca um produto específico pelo ID. |
| **POST** | `/produtos` | Cadastra um novo produto (Enviar JSON no Body). |
| **PUT** | `/produtos/{id}` | Atualiza um produto existente. |
| **DELETE** | `/produtos/{id}` | Remove um produto do sistema. |

---

### 🛠️ Tecnologias Utilizadas

* **Java 21+**: Linguagem base.
* **Spring Boot**: Framework para agilizar o desenvolvimento.
* **Spring Data JPA**: Abstração para comunicação com o banco de dados.
* **H2 Database**: Banco de dados em memória para testes rápidos.
* **Maven**: Gerenciador de dependências.
* **POO**: Conceitos como encapsulamento, herança...ect.

---

### ⚙️ Como Rodar o Projeto

1. **Clone o repositório:**
   ```bash
    git clone https://github.com/Jayzmatos22/Product-application-java-spring-boot