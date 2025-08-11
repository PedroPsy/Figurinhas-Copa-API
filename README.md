[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/QB3bvGQV)
# Documentação do Sistema Figurinhas Copa API

## 📌 Visão Geral

O **Figurinhas Copa API** é um sistema desenvolvido em **Spring Boot** para gerenciar figurinhas da Copa do Mundo.  
O sistema oferece operações CRUD completas via API REST, permitindo cadastrar, listar, buscar, atualizar e remover figurinhas.

## 🗂 Estrutura do Projeto

```
src/main/java/br/ufpb/dcx/dsc/figurinhas/
│
├── controller/
│   └── FigurinhaController.java   # Controlador REST com os endpoints da API
│
├── dto/
│   └── FigurinhaDTO.java          # Objeto de transferência de dados (Data Transfer Object)
│
├── exception/
│   └── FigurinhaNotFoundException.java  # Exceção personalizada para casos de não encontrado
│
├── models/
│   └── Figurinha.java             # Entidade JPA que representa a figurinha no banco de dados
│
├── repository/
│   └── FigurinhaRepository.java   # Interface de acesso aos dados (Spring Data JPA)
│
├── services/
│   └── FigurinhaService.java      # Contém a lógica de negócio
│
└── FigurinhaApplication.java      # Classe principal para execução do Spring Boot
```

## 📄 Descrição das Classes

### `FigurinhaApplication`
Classe principal anotada com `@SpringBootApplication`, responsável por iniciar a aplicação.

### `Figurinha`
- Entidade JPA que representa a tabela de figurinhas.
- Campos: `id`, `playerName`, `country`, `rarity`.
- Anotada com `@Entity`.

### `FigurinhaDTO`
- Objeto usado para transportar dados entre cliente e servidor.
- Evita expor diretamente a entidade `Figurinha`.

### `FigurinhaNotFoundException`
- Exceção personalizada lançada quando uma figurinha não é encontrada pelo `id`.

### `FigurinhaRepository`
- Interface que estende `JpaRepository<Figurinha, Long>`.
- Herda métodos prontos como `findAll()`, `findById()`, `save()`, `deleteById()`.

### `FigurinhaService`
- Contém a lógica de negócio.
- Métodos principais:
    - `listarFigurinhas()`
    - `buscarPorId(Long id)`
    - `cadastrarFigurinha(FigurinhaDTO dto)`
    - `atualizarFigurinha(Long id, FigurinhaDTO dto)`
    - `removerFigurinha(Long id)`

### `FigurinhaController`
- Define os endpoints REST para acesso ao sistema.
- Principais rotas:
    - `GET /figurinhas` → lista todas as figurinhas
    - `GET /figurinhas/{id}` → retorna figurinha por ID
    - `POST /figurinhas` → cadastra uma nova figurinha
    - `PUT /figurinhas/{id}` → atualiza figurinha existente
    - `DELETE /figurinhas/{id}` → remove figurinha

## 🔄 Fluxo de Execução

```mermaid
graph TD
A[Cliente HTTP] -->|Request| B[Controller]
B --> C[Service]
C --> D[Repository]
D --> E[(Banco de Dados)]
E --> D
D --> C
C --> B
B -->|Response| A
```

## 🚀 Como Executar

1. **Pré-requisitos**
    - Java 17+
    - Maven
    - Banco de dados configurado (H2, MySQL ou outro)

2. **Clonar repositório**
```bash
git clone <url-do-repositorio>
cd Figurinhas-Copa-API
```

3. **Rodar aplicação**
```bash
mvn spring-boot:run
```

4. **Acessar API**
- Base URL: `http://localhost:8080/figurinhas`

## 📌 Exemplo de Requisições

### Criar Figurinha
```bash
POST /figurinhas
Content-Type: application/json

{
  "playerName": "Neymar Jr",
  "country": "Brasil",
  "rarity": "Rara"
}
```

### Listar Figurinhas
```bash
GET /figurinhas
```

### Buscar por ID
```bash
GET /figurinhas/1
```

## 📖 Tecnologias Utilizadas
- Java 17
- Spring Boot
- Spring Data JPA
- Maven
- Banco de dados relacional (H2 para testes)
