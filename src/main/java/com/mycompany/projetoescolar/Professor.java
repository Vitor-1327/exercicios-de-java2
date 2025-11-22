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

public class Professor {
    private String nome;
    private int idade;

    public Professor(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }
}