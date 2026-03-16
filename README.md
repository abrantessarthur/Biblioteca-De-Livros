# 📚 Biblioteca de Livros

> Aplicação full stack para gerenciamento pessoal de leitura — acompanhe seus livros, páginas lidas e avaliações.

---

## 🖥️ Demonstração

| Tela de Login / Cadastro | Biblioteca |
|---|---|
| Autenticação com JWT | Listagem, progresso e avaliação |

---

## 🛠️ Tecnologias

### Backend
| Tecnologia | Versão |
|---|---|
| Java | 21 |
| Spring Boot | 3.3.5 |
| Spring Security | 6.x |
| JWT (Auth0) | 4.2.1 |
| MySQL | 5.7+ |
| Flyway | 10.x |
| Lombok | 1.18 |
| Hibernate / JPA | 6.x |

### Frontend
| Tecnologia | Descrição |
|---|---|
| HTML5 | Estrutura das páginas |
| CSS3 | Estilização customizada |
| JavaScript | Integração com a API REST |

---

## 📋 Funcionalidades

- ✅ Cadastro de usuário com senha criptografada (BCrypt)
- ✅ Login com geração de token JWT
- ✅ Autenticação em todas as rotas protegidas
- ✅ Adicionar livros com título, autor, ano, gênero e total de páginas
- ✅ Controle de páginas lidas com barra de progresso
- ✅ Status automático: Não iniciado / Em andamento / Concluído
- ✅ Avaliação por estrelas (0 a 5)
- ✅ Remoção de livros
- ✅ Cada usuário vê apenas seus próprios livros

---

## 🗂️ Estrutura do Projeto

```
Biblioteca-De-Livros/
├── backend/
│   └── PaginasLidas/
│       ├── src/main/java/com/example/PaginasLidas/
│       │   ├── controller/        # LivroController, PessoaController
│       │   ├── domain/
│       │   │   ├── livro/         # Livro, LivroRepository, DTOs
│       │   │   └── pessoa/        # Pessoa, PessoaRepository, DTOs
│       │   ├── service/           # LivroService, AuntenticacaoService
│       │   └── infra/security/    # JWT, SecurityFilter, CORS
│       └── src/main/resources/
│           └── db/migration/      # Migrations Flyway
├── frontend/
│   ├── css/
│   ├── js/
│   │   ├── pessoa.js              # Cadastro e login
│   │   └── livro.js               # CRUD de livros
│   ├── index.html                 # Tela de login/cadastro
│   └── livros.html                # Tela principal
```

---

## ⚙️ Como rodar localmente

### Pré-requisitos
- Java 21
- MySQL rodando na porta 3306
- Maven

### Backend

1. Crie o banco de dados:
```sql
CREATE DATABASE projetos;
```

2. Configure o `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/projetos
spring.datasource.username=SEU_USUARIO
spring.datasource.password=SUA_SENHA
api.security.token.secret=sua-chave-secreta
```

3. Rode o projeto:
```bash
cd backend/PaginasLidas
mvn spring-boot:run
```

A API estará disponível em `http://localhost:8080`

### Frontend

Abra o arquivo `index.html` diretamente no navegador ou use uma extensão como **Live Server** no VS Code.

---

## 🔐 Endpoints da API

| Método | Rota | Descrição | Autenticação |
|---|---|---|---|
| POST | `/pessoas` | Cadastrar usuário | ❌ |
| POST | `/pessoas/login` | Login e geração de token | ❌ |
| GET | `/livros` | Listar livros do usuário | ✅ |
| POST | `/livros` | Adicionar livro | ✅ |
| PUT | `/livros/{id}` | Atualizar páginas lidas / avaliação | ✅ |
| DELETE | `/livros/{id}` | Remover livro | ✅ |

---

## 👤 Autor

**Arthur Abrantes**  
