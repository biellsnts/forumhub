# 🚀 FórumHub - API REST para Gerenciamento de Tópicos  

![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.2.0-green)
![Spring Security](https://img.shields.io/badge/Spring_Security-6.1.0-blue)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue)

API REST desenvolvida em **Java + Spring Boot** para gerenciar tópicos de um fórum, com autenticação JWT e CRUD completo.

## 🔍 Visão Geral  
- **Autenticação segura** com JWT (JSON Web Token)  
- **CRUD completo** de tópicos (criar, ler, atualizar, deletar)  
- **Validações** de dados e regras de negócio  
- **Paginação** na listagem de tópicos  
- **Documentação automática** com Swagger  

## 🛠️ Tecnologias Utilizadas  
| Ferramenta | Descrição |
|------------|-----------|
| **Java 17** | Linguagem de programação principal |
| **Spring Boot 3** | Framework para APIs REST |
| **Spring Security** | Autenticação e autorização |
| **JWT (Auth0)** | Tokens de autenticação stateless |
| **MySQL** | Banco de dados relacional |
| **Flyway** | Controle de migrações do banco |
| **Swagger** | Documentação interativa da API |

## 📌 Pré-requisitos  
Antes de executar, você precisará:  
- Java JDK 17  
- MySQL 8+  
- Maven (para gerenciamento de dependências)  

## 🚀 Como Executar o Projeto  
1. **Clone o repositório:**  
   ```bash
   git clone https://github.com/seu-usuario/forumhub.git

2. Configure o banco de dados:

Crie um banco chamado forumhub no MySQL.

Edite src/main/resources/application.properties com suas credenciais.

3. Execute as migrações:
   mvn flyway:migrate

4. Inicie a aplicação
   mvn spring-boot:run
   
5. Acesse a documentação (Swagger):
   http://localhost:8080/swagger-ui.html

🔗 Endpoints Principais
Método	Endpoint	Descrição
POST	/login	Autentica o usuário e retorna um token JWT
POST	/topicos	Cria um novo tópico
GET	/topicos	Lista todos os tópicos (com paginação)
GET	/topicos/{id}	Busca um tópico específico
PUT	/topicos/{id}	Atualiza um tópico existente
DELETE	/topicos/{id}	Remove um tópico
🎯 Aprendizados
Durante o desenvolvimento, aprimorei meus conhecimentos em:
✔ Spring Security (autenticação JWT, filtros, roles)
✔ Spring Data JPA (relacionamentos, consultas personalizadas)
✔ Validações (Bean Validation, tratamento de erros)
✔ Documentação de APIs (Swagger, boas práticas REST)
✔ Flyway (controle de versão do banco de dados)

Feito por Gabriel Costa https://www.linkedin.com/in/biellsnts/
