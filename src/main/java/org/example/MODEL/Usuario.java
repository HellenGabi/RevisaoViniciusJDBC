package org.example.MODEL;

public class Usuario {

    private int id;
    private  String nome;
    private  String CPF;
    private  String senha;

    public Usuario(int id, String nome, String CPF, String senha) {
        this.id = id;
        this.nome = nome;
        this.CPF = CPF;
        this.senha = senha;
    }

    public Usuario(String nome, String CPF, String senha) {
        this.nome = nome;
        this.CPF = CPF;
        this.senha = senha;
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

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}

