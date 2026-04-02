package br.com.biblioteca.dao;

import br.com.biblioteca.model.Emprestimo;
import jakarta.persistence.EntityManager;
import java.util.List;

public class Emprestimodao {
    private EntityManager em;

    public Emprestimodao(EntityManager em) {
        this.em = em;
    }

    public void salvar(Emprestimo emprestimo) {
        this.em.persist(emprestimo);
    }

    public void atualizar(Emprestimo emprestimo) {
        this.em.merge(emprestimo);
    }

    public void remover(Emprestimo emprestimo) {
        emprestimo = em.merge(emprestimo);
        this.em.remove(emprestimo);
    }

    public Emprestimo buscarPorId(int id) {
        return em.find(Emprestimo.class, id);
    }

    public List<Emprestimo> buscarTodos() {
        String jpql = "SELECT e FROM Emprestimo e";
        return em.createQuery(jpql, Emprestimo.class).getResultList();
    }

    public List<Emprestimo> buscarPorNomeAluno(String nome) {
        String jpql = "SELECT e FROM Emprestimo e WHERE e.aluno.nome LIKE :nome";
        return em.createQuery(jpql, Emprestimo.class)
                 .setParameter("nome", "%" + nome + "%")
                 .getResultList();
    }
}