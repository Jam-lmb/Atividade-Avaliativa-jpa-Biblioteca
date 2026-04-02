package br.com.biblioteca;

import java.util.Date;
import java.util.List;

import br.com.biblioteca.dao.Emprestimodao;
import br.com.biblioteca.model.Aluno;
import br.com.biblioteca.model.Emprestimo;
import br.com.biblioteca.model.Publicacao;
import br.com.biblioteca.util.JPAutil;
import jakarta.persistence.EntityManager;

public class ProjectName {
    public static void main(String[] args) {
        EntityManager em = JPAutil.getEntityManager();
        Emprestimodao dao = new Emprestimodao(em);

        // Criar objetos para teste (Certifica-te que os IDs existem no banco ou cria-os aqui)
        em.getTransaction().begin();
        
        // Exemplo rápido:
        Aluno aluno = new Aluno();
        aluno.setMatriculaAluno(123);
        aluno.setNome("João Silva");
        em.persist(aluno);

        Publicacao pub = new Publicacao();
        pub.setCodigoPub(10);
        pub.setTitulo("Java JPA");
        em.persist(pub);

        Emprestimo emp = new Emprestimo();
        emp.setAluno(aluno);
        emp.setPublicacao(pub);
        emp.setDataEmprestimo(new Date());

        dao.salvar(emp);
        
        em.getTransaction().commit();
        em.close();
        System.out.println("Atividade concluída com sucesso!");

        // --- TESTANDO ALTERAÇÃO ---
        emp.setDataDevolucao(new Date()); // Define uma data de devolução
        dao.atualizar(emp); // Chama o método que você criou no DAO
        System.out.println("Empréstimo atualizado com sucesso!");

        // --- TESTANDO CONSULTAS ---
        // Testar busca por ID
        Emprestimo ePorId = dao.buscarPorId(emp.getId());
        System.out.println("Encontrado por ID: " + ePorId.getPublicacao().getTitulo());

        // Testar busca por Nome do Aluno
        List<Emprestimo> porNome = dao.buscarPorNomeAluno("João Silva");
        System.out.println("Encontrados por nome: " + porNome.size());

        // --- TESTANDO DELEÇÃO ---
        //dao.remover(emp); 
        //System.out.println("Empréstimo removido!");
    }
}