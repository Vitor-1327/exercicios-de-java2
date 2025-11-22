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

public class Disciplina {
    private String nome;
    private String horario;
    private List<Professor> professores;
    private List<Turma> turmas;
    private List<Aluno> alunos;

    public Disciplina(String nome, String horario) {
        this.nome = nome;
        this.horario = horario;
        this.professores = new ArrayList<>();
        this.turmas = new ArrayList<>();
        this.alunos = new ArrayList<>();
    }

    // Métodos
    public void exibirGradeHorario() {
        System.out.println("Grade da disciplina " + nome + ": " + horario);
    }

    public void exibirProfessores() {
        System.out.println("Professores da disciplina " + nome + ":");
        for (Professor p : professores) {
            System.out.println("- " + p.getNome());
        }
    }

    // Métodos de adição
    public void adicionarProfessor(Professor p) {
        professores.add(p);
    }

    public void adicionarTurma(Turma t) {
        turmas.add(t);
    }

    public void adicionarAluno(Aluno a) {
        alunos.add(a);
    }

    // Getters
    public String getNome() {
        return nome;
    }

    public String getHorario() {
        return horario;
    }

    public List<Professor> getProfessores() {
        return professores;
    }

    public List<Turma> getTurmas() {
        return turmas;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }
}