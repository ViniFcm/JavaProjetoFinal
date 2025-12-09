package dominio;

import anotacoes.InfoAutor;

@InfoAutor(nome = "Vinícius Moreira", data = "2025-12-08")
public abstract class Pessoa {

    private String cpf;
    private String nome;
    private String email;

    public Pessoa(String cpf, String nome, String email) {
        this.cpf = cpf;
        this.nome = nome;
        this.email = email;
    }
    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }
    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ")";
    }
}