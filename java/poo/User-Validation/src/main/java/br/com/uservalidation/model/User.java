package br.com.uservalidation.model;

public class User {
    private String nome, email, senha;

    public User (String nome, String email, String senha) {
        setNome(nome);
        setEmail(email);
        setSenha(senha);
    }

    //Getters

    public String getNome() {return nome;}

    public String getEmail() {return email;}

    public String getSenha() {return senha;}

    //Setters

    public void setNome(String nome) {this.nome = nome;}

    public void setEmail(String email) {this.email = email;}

    public void setSenha(String senha) {this.senha = senha;}
}
