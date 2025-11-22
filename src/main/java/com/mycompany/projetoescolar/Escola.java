/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoescolar;


/**
 *
 * @author JOÃOVITORPEDROZAMELO
 */

import java.util.ArrayList;
import java.util.List;

public class Escola {

    private String nome;
    private String diretor;

    private List<Professor> professores = new ArrayList<>();
    private List<Aluno> alunos = new ArrayList<>();
    private List<Colaborador> colaboradores = new ArrayList<>();
    private List<Turma> turmas = new ArrayList<>();

    public Escola(String nome, String diretor) {
        this.nome = nome;
        this.diretor = diretor;
    }

    public void adicionarTurma(Turma turma) {
        turmas.add(turma);
    }

    public void matricularAluno(Aluno aluno) {
        alunos.add(aluno);
        System.out.println("Aluno " + aluno.getNome() + " matriculado.");
    }

    public void expulsarAluno(Aluno aluno) {
        if (alunos.remove(aluno)) {
            System.out.println("Aluno " + aluno.getNome() + " expulso.");
        } else {
            System.out.println("Aluno não encontrado.");
        }
    }

    public void orientarAluno(Aluno aluno) {
        System.out.println("Diretor " + diretor + " está orientando o aluno " + aluno.getNome());
    }

    public void contratarProfessor(Professor professor) {
        if (!professores.contains(professor)) {
            professores.add(professor);
            System.out.println("Professor " + professor.getNome() + " contratado.");
        } else {
            System.out.println("Professor já contratado.");
        }
    }

    public void demitirProfessor(Professor professor) {
        if (professores.remove(professor)) {

            for (Turma t : turmas) {
                if (t.getProfessor() == professor) {
                    System.out.println("Professor removido da turma " + t.getNome());
                }
            }

            System.out.println("Professor " + professor.getNome() + " demitido.");
        } else {
            System.out.println("Professor não encontrado.");
        }
    }

    public void suspenderProfessor(Professor professor) {
        if (professores.contains(professor)) {
            System.out.println("Professor " + professor.getNome() + " suspenso.");
        } else {
            System.out.println("Professor não encontrado.");
        }
    }

    public void contratarColaborador(Colaborador colab) {
        colaboradores.add(colab);
        System.out.println("Colaborador " + colab.getNome() + " contratado.");
    }

    public void demitirColaborador(Colaborador colab) {
        if (colaboradores.remove(colab)) {
            System.out.println("Colaborador " + colab.getNome() + " demitido.");
        } else {
            System.out.println("Colaborador não encontrado.");
        }
    }

    public void suspenderColaborador(Colaborador colab) {
        if (colaboradores.contains(colab)) {
            System.out.println("Colaborador " + colab.getNome() + " suspenso.");
        } else {
            System.out.println("Colaborador não encontrado.");
        }
    }

    public void definirEscalaColaborador(Colaborador colab, String escala) {
        if (colaboradores.contains(colab)) {
            colab.definirEscala(escala);
            System.out.println("Escala definida para " + colab.getNome() + ": " + escala);
        } else {
            System.out.println("Colaborador não encontrado.");
        }
    }
}