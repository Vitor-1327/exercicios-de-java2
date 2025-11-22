/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetoescolar;

/**
 *
 * @author JOÃOVITORPEDROZAMELO
 */

public class Colaborador {
    private String nome;
    private int idade;
    private String escala;

    public Colaborador(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
        this.escala = "Não definida";
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getEscala() {
        return escala;
    }

    public void definirEscala(String novaEscala) {
        this.escala = novaEscala;
    }
}