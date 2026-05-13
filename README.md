# Sistema de Controle de Votação em Assembleias de Cooperativados

## 📋 Descrição do Projeto

O **Assembleias** é um sistema desenvolvido para gerenciar e controlar o processo de votação em assembleias de cooperativados. A aplicação permite criar pautas, gerenciar sessões de votação, registrar associados e contabilizar votos de forma organizada e segura.

### Funcionalidades Principais

- **Gerenciamento de Associados**: Cadastro e validação de cooperativados
- **Gestão de Pautas**: Criação e acompanhamento de pautas para votação
- **Controle de Sessões**: Gerenciamento das sessões de votação
- **Sistema de Votação**: Registro e contabilização de votos
- **Validação de CPF**: Integração com serviço externo para validação
- **API RESTful**: Endpoints para integração com sistemas externos

---

## 🛠️ Tecnologias Utilizadas

### Backend Framework
- **Spring Boot 3.2.5**: Framework principal para desenvolvimento da aplicação web
- **Spring Framework**: Injeção de dependências, configuração e gerenciamento de beans
- **Spring Cloud 2023.0.1**: Ferramentas para arquitetura em microsserviços

### Persistência de Dados
- **Spring Data JPA**: Abstração para acesso aos dados e mapeamento objeto-relacional
- **H2 Database**: Banco de dados em memória para desenvolvimento e testes

### APIs e Integração
- **Spring Cloud OpenFeign**: Cliente HTTP declarativo para consumo de APIs externas
- **Swagger/SpringDoc OpenAPI 2.5.0**: Documentação automática da API REST

### Validação e Mapeamento
- **Spring Validation**: Framework para validação de dados de entrada
- **MapStruct 1.5.5**: Gerador de código para mapeamento entre entidades e DTOs
- **Lombok**: Redução de boilerplate com anotações (getters, setters, construtores)

### Linguagem e Compilação
- **Java 17**: Linguagem de programação, com suporte a recursos modernos

### Build Tool
- **Maven**: Gerenciador de dependências e automação de build

---

## 📦 Estrutura do Projeto

```
assembleias/
├── src/
│   └── main/
│       ├── java/br/com/assembleias/
│       │   ├── AssembleiasApplication.java          (Classe principal)
│       │   ├── client/                              (Clientes HTTP)
│       │   ├── config/                              (Configurações)
│       │   ├── converter/                           (Conversores customizados)
│       │   ├── dto/                                 (Data Transfer Objects)
│       │   ├── entity/                              (Entidades JPA)
│       │   ├── enums/                               (Enumerações)
│       │   ├── exception/                           (Tratamento de exceções)
│       │   ├── repository/                          (Acesso aos dados)
│       │   ├── service/                             (Lógica de negócio)
│       │   ├── v1/                                  (API v1)
│       │   │   ├── controller/                      (Controllers REST)
│       │   │   ├── dto/                             (DTOs da API)
│       │   │   └── mapper/                          (Mappers MapStruct)
│       │   └── web/domain/                          (Validações)
│       └── resources/
│           └── application.properties               (Configurações)
├── database/                                        (Scripts de banco)
└── pom.xml                                          (Configuração Maven)
```

---

## 🔧 Entidades Principais

- **Associado**: Representa um cooperativado
- **Pauta**: Representa um assunto para votação
- **Sessão**: Gerencia uma sessão de votação
- **Votação**: Registra o voto de um associado em uma pauta

---

## 🚀 Como Executar

### Pré-requisitos
- Java 17 ou superior
- Maven 3.6+

### Compilação e Execução
```bash
# Compilar o projeto
mvn clean install

# Executar a aplicação
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

### Documentação da API
Acesse a documentação interativa Swagger em: `http://localhost:8080/swagger-ui.html`

---

## 📝 Dependências Principais

| Dependência | Versão | Propósito |
|---|---|---|
| Spring Boot Starter Web | 3.2.5 | Framework web REST |
| Spring Data JPA | 3.2.5 | Persistência de dados |
| H2 Database | (default) | Banco de dados em memória |
| SpringDoc OpenAPI | 2.5.0 | Documentação Swagger |
| MapStruct | 1.5.5 | Mapeamento de objetos |
| Lombok | (default) | Redução de código repetitivo |
| Spring Cloud OpenFeign | (default) | Cliente HTTP declarativo |

---

## 📞 Contato e Suporte

Para dúvidas ou sugestões sobre o projeto, consulte a documentação interna ou entre em contato com a equipe de desenvolvimento.
