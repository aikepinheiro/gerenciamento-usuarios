# Gerenciamento de Usuários - API REST + Banco de dados

Este é o meu primeiro projeto back-end utilizando Java e Spring Boot. Trata-se de uma API REST para gerenciamento de usuários (CRUD completo) integrada ao banco de dados H2 em memória.

## Contexto e Créditos

* **Back-end:** desenvolvido manualmente por mim, com auxílio do Gemini para revisão de lógica e estruturação das camadas.
* **Front-end:** interface minimalista em HTML/CSS/JS (`src/main/resources/static/index.html`) criada pelo Gemini para facilitar os testes locais e a visualização das requisições no navegador.
* **Referência de estudo:** projeto baseado nos conceitos apresentados no vídeo da **Giuliana Bezerra** (link: `https://www.youtube.com/watch?v=IjProDV001o&t=359s`).

## Tecnologias Utilizadas

* Java 25
* Spring Boot 3
* Spring Data JPA
* H2 Database (em memória)
* Maven
* HTML, CSS e JavaScript (interface estática para testes)

## Como Rodar Localmente

Como o projeto usa Spring Boot e banco H2 em memória, ele não fica online sozinho: quem for testar precisa rodar no próprio computador.

1. **Pré-requisito:** tenha o **JDK 25** instalado na máquina.
2. **Baixe o projeto e entre na pasta** pelo terminal:
   ```bash
   git clone [https://github.com/aikepinheiro/gerenciamento-usuarios.git](https://github.com/aikepinheiro/gerenciamento-usuarios.git)
   cd gerenciamento-usuarios

## Arquitetura e Fluxograma

A aplicação segue a separação padrão em camadas:

* **Controller (`UsuarioController`):** expõe os endpoints REST em `/usuarios`, recebe as requisições HTTP (`POST`, `GET`, `PUT`, `DELETE`) em JSON e devolve as respostas com `ResponseEntity` (`200 OK`, `201 Created`, `204 No Content`).
* **Service (`UsuarioService`):** concentra as regras de negócio e validações, como impedir o cadastro ou a atualização de e-mails já pertencentes a outro usuário (comparação *case-insensitive*).
* **Repository (`UsuarioRepository`):** interface do Spring Data JPA responsável por traduzir as operações da aplicação em comandos SQL via Hibernate.
* **Model (`Usuario`):** entidade mapeada para a tabela `usuarios` no banco de dados H2 em memória.

<img width="756" height="756" alt="Fluxograma - API REST + Banco de dados" src="https://github.com/user-attachments/assets/955b84e0-3e90-4d2f-a858-c358e143c974" />

## Imagem da Interface
<img width="1047" height="475" alt="Interface" src="https://github.com/user-attachments/assets/0764a3e2-7cda-439d-8ccc-41b3f8fd28bc" />
