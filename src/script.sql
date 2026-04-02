-- 1. Tabela Aluno
CREATE TABLE ALUNO (
    matriculaAluno INT PRIMARY KEY,
    nome VARCHAR(255)
);

-- 2. Tabela Publicação
CREATE TABLE PUBLICACAO (
    codigoPub INT PRIMARY KEY,
    titulo VARCHAR(255),
    ano INT,
    autor VARCHAR(255),
    tipo VARCHAR(255)
);

-- 3. Tabela Empréstimo (com as ligações/chaves estrangeiras)
CREATE TABLE EMPRESTIMO (
    id INT AUTO_INCREMENT PRIMARY KEY,
    dataEmprestimo DATE,
    dataDevolucao DATE,
    matriculaAluno INT,
    codigoPub INT,
    CONSTRAINT fk_aluno FOREIGN KEY (matriculaAluno) REFERENCES ALUNO(matriculaAluno),
    CONSTRAINT fk_pub FOREIGN KEY (codigoPub) REFERENCES PUBLICACAO(codigoPub)
);