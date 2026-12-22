# CatMidas

Sistema de catálogo de mídias de entretenimento estruturado como um **monólito modular** com **Spring Modulith** no backend e aplicação web em **Angular** no frontend.

## Estrutura do Repositório

```text
CatMidas/
├── frontend/
│   ├── web-app/
│   │   └── catmidas-web/          # Aplicação web Angular 22
│   └── mobile-app/                # Espaço reservado para o app Kotlin/Android
│
├── backend/
│   └── catmidas-backend/          # Monólito modular Java 21 + Spring Boot 4 + Spring Modulith 2
│       └── src/main/java/com/example/catalogo/
│           ├── authentication/    # Usuários, login/registro e segurança JWT
│           ├── media/             # Catálogo de mídias (áudio, desenho, filme, jogos, livro, novela, quadrinho, série) e exportação PDF
│           ├── social/            # Módulo reservado para recursos sociais
│           ├── notification/      # Módulo reservado para notificações
│           ├── ai/                # Módulo reservado para recursos de IA
│           ├── storage/           # Módulo reservado para armazenamento
│           └── shared/            # Módulo aberto (OPEN) para exceções globais
│
├── shared/
│   ├── config/
│   └── scripts/
│
├── infrastructure/
│   ├── docker/
│   │   └── backend.Dockerfile
│   ├── docker-compose.yml
│   └── config/
│
├── docs/
│   ├── architecture/
│   ├── api/
│   ├── development/
│   └── decisions/
│
└── .github/
    └── workflows/
```

## Tecnologias Principais

- **Backend:** Java 21, Spring Boot 4.2, Spring Modulith 2.2, Spring Security, Spring Data JPA, Springdoc OpenAPI 3, PostgreSQL, H2 (testes)
- **Frontend Web:** Angular 22, Angular Material 22, TypeScript 6, RxJS 7
- **Infraestrutura:** Docker & Docker Compose

## Como Executar

### Backend (Maven)

```bash
cd backend/catmidas-backend
mvn test
mvn spring-boot:run
```

A verificação de fronteiras de módulos do Spring Modulith é executada automaticamente em `ModularityTests`.

### Frontend Web (Angular)

```bash
cd frontend/web-app/catmidas-web
npm install
npm start
```

### Docker Compose

```bash
docker compose -f infrastructure/docker-compose.yml up --build
```
