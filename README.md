
# DESAFIO VAGA JUNIOR

## API de gestão de alunos e matriculas

Crie uma API Rest com Java e Spring Boot, voltado para o gerenciamento de alunos e suas matriculas em cursos educacionais.

![class-diagram](/src/main/resources/img/class-diagram.jpg)

## Descrição do desafio

A API deve permitir:

  - Cadastrar aluno junto com suas matrículas
  - Listar todos os alunos cadastrados
  - Listar todas as matriculas de um aluno apartir do seu ID
  - Atualizar os dados cadastrais de um aluno (e suas matrículas)
  - Remover um aluno (suas matriculas associadas)

## Tecnologias

- Java 
- Spring Boot
- Spring Data JPA
- H2 Database
- Maven
- Rest Client (arquivo .http para testes)  

## Refactor
- birthDate - LocalDate - ok 
- use LocalDetaTime in createAt and updateAt
-