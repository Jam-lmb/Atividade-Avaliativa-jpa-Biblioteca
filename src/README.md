# Sistema de Gestão de Biblioteca - Atividade JPA

Este projeto foi desenvolvido como parte da 1ª Avaliação da disciplina de Banco de Dados. O objetivo é demonstrar o mapeamento objeto-relacional utilizando Java JPA, a implementação de padrões DAO (Data Access Object) e a persistência de dados em um banco de dados SQL.

## 👥 Discente
* Jamile Larissa Menezes Barbosa - Matrícula: 202407909146

## 📂 Estrutura de Pacotes

O projeto está organizado da seguinte forma:

* **`br.com.biblioteca.model`**: Contém as entidades JPA (`Aluno`, `Publicacao`, `Emprestimo`) que representam as tabelas do banco de dados e as suas relações (@ManyToOne).
* **`br.com.biblioteca.dao`**: Contém a classe `Emprestimodao`, que isola a lógica de acesso a dados, permitindo realizar operações de CRUD (Criar, Ler, Atualizar e Eliminar).
* **`br.com.biblioteca.util`**: Contém a classe `JPAUtil`, responsável por fornecer o `EntityManager` necessário para a comunicação com o banco de dados.
* **`br.com.biblioteca.ProjectName`**: Classe principal com o método `main`, utilizada para testar e validar todas as funcionalidades do DAO.

## 🚀 Funcionalidades Implementadas

Conforme os requisitos da atividade, o sistema é capaz de:
1.  **Inserir**: Novos alunos, publicações e registos de empréstimos.
2.  **Alterar**: Atualizar dados de empréstimos existentes (ex: data de devolução).
3.  **Consultar**: 
    * Procura por ID do Empréstimo.
    * Listagem de todos os empréstimos.
    * Procura de empréstimos por nome do aluno.
4.  **Eliminar**: Remover registos de empréstimo do sistema.

## 🛠️ Tecnologias Utilizadas
* **Java 21**
* **JPA (Jakarta Persistence)**
* **Hibernate** (Motor de persistência)
* **H2 Database** (Banco de dados)
* **Maven** (Gestão de dependências)

## 📄 Script SQL
O mapeamento das tabelas em linguagem SQL nativa pode ser consultado no ficheiro `script.sql` localizado na raiz do projeto.