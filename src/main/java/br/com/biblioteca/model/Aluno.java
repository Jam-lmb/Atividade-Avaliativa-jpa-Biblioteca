package br.com.biblioteca.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ALUNO")
public class Aluno {
    @Id
    private int matriculaAluno;
    private String nome;

    // Construtores
    public Aluno() {}

    // Getters e Setters
    public int getMatriculaAluno() { return matriculaAluno; }
    public void setMatriculaAluno(int matriculaAluno) { this.matriculaAluno = matriculaAluno; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
}