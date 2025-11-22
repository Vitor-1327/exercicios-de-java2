/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.projetoescolar;

/**
 *
 * @author JOÃOVITORPEDROZAMELO
 */

public class ProjetoEscolar {
    public static void main(String[] args) {

    Escola escola = new Escola("Escola do Vitor", "Seu Madruga");

    Professor prof1 = new Professor("Carlos", 40);
    Professor prof2 = new Professor("Ana", 35);

    Aluno a1 = new Aluno("João", 15);
    Aluno a2 = new Aluno("Marina", 14);

    Colaborador c1 = new Colaborador("Roberto", 28);

    Turma t1 = new Turma("3ºA", prof1);

    escola.adicionarTurma(t1);

    t1.adicionarAluno(a1);
    t1.adicionarAluno(a2);

    escola.contratarProfessor(prof1);
    escola.contratarProfessor(prof2);

    escola.matricularAluno(a1);
    escola.matricularAluno(a2);

    escola.contratarColaborador(c1);
    escola.definirEscalaColaborador(c1, "08h às 17h");

    escola.orientarAluno(a1);
    }
}
