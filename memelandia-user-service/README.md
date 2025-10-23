# Projeto Memelândia: Monólito para Microsserviços

## Visão Geral do Projeto

Este projeto é o desafio final do módulo 15 do curso "Especialista Backend Java", que consiste em transformar uma aplicação monolítica chamada "MEMELÂNDIA" em um conjunto de microsserviços independentes. O objetivo é aplicar os conceitos de identificação de domínios, design de microsserviços, persistência de dados isolada e melhoria da observabilidade.

A Memelândia é uma plataforma para cadastro de usuários, categorias de memes e, claro, os próprios memes! Ela simula os primórdios da internet, onde memes começaram a surgir associando imagens a situações do cotidiano.

## Arquitetura de Microsserviços

A aplicação monolítica original foi decomposta em três microsserviços principais, cada um gerenciando seu próprio domínio e base de dados, comunicando-se via APIs RESTful:

1.  **`memelandia-user-service`**
    *   **Porta:** `8081`
    *   **Base de Dados:** `memelandia_user_db`
    *   **Responsabilidade:** Gerenciar operações CRUD (Create, Read, Update, Delete) para `Usuários`.
    *   **Entidades:** `User` (id, name, email, registrationDate).
    *   **API Base:** `/api/users`

2.  **`memelandia-category-service`**
    *   **Porta:** `8082`
    *   **Base de Dados:** `memelandia_category_db`
    *   **Responsabilidade:** Gerenciar operações CRUD para `Categorias de Memes`.
    *   **Entidades:** `Category` (id, name, description, registrationDate).
    *   **API Base:** `/api/categories`

3.  **`memelandia-meme-service`**
    *   **Porta:** `8083`
    *   **Base de Dados:** `memelandia_meme_db`
    *   **Responsabilidade:** Gerenciar operações CRUD para `Memes`.
    *   **Entidades:** `Meme` (id, name, description, imageUrl/videoUrl, registrationDate, categoryId, userId).
    *   **Funcionalidade Bônus:** Implementa o "Meme do dia" (retorna um meme aleatório).
    *   **Dependências:** Interage com `memelandia-user-service` e `memelandia-category-service` para validar a existência de usuários e categorias durante o cadastro de memes.
    *   **API Base:** `/api/memes`
    *   **Frontend Básico:** Este serviço também pode servir páginas web básicas utilizando Thymeleaf e JavaScript para interagir com as APIs dos microsserviços.

## Tecnologias Utilizadas

*   **Linguagem:** Java 17+
*   **Framework:** Spring Boot 3.2.5
*   **Gerenciador de Dependências:** Maven
*   **Persistência:** Spring Data JPA / Hibernate
*   **Banco de Dados:** PostgreSQL
*   **Ferramenta de Gerenciamento de BD:** pgAdmin 4
*   **IDE:** Spring Tool Suite 4 (STS4)
*   **Servidor Web (embutido):** Tomcat
*   **Templates Web (para UI básica):** Thymeleaf
*   **Estilo/Interatividade (para UI básica):** HTML, CSS, JavaScript

## Pré-requisitos

Antes de iniciar o projeto, certifique-se de ter o seguinte instalado e configurado:

*   **Java Development Kit (JDK) 17 ou superior.**
*   **Maven 3.6+** (geralmente incluído com o STS4).
*   **Spring Tool Suite 4 (STS4).**
*   **PostgreSQL:** Servidor PostgreSQL rodando na porta padrão (5432).
*   **pgAdmin 4:** Para gerenciar seus bancos de dados PostgreSQL.
*   **Git:** Para clonar os repositórios (se você não estiver baixando os ZIPs).

## Configuração do Ambiente

### 1. Criar Bancos de Dados no PostgreSQL

Utilize o `pgAdmin 4` ou o terminal para criar os três bancos de dados necessários para os microsserviços. Certifique-se de que o usuário `postgres` com a senha `2025al` tenha permissões completas sobre eles.

```sql
CREATE DATABASE memelandia_user_db;
CREATE DATABASE memelandia_category_db;
CREATE DATABASE memelandia_meme_db;