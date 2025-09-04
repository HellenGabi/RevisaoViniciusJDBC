package org.example.MODEL;

public class Setores {

    private int id;
    private String nome;


    public Setores(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public Setores(String nome) {
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
