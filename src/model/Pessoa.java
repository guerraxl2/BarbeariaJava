package model;

import java.time.LocalDate;

public abstract class Pessoa {
    private int id;
    private String nome;
    private String cpf;
    private LocalDate dtaNasc;
    private String telefone;

    public Pessoa(int id, String nome, String cpf, LocalDate dtaNasc, String telefone) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.dtaNasc = dtaNasc;
        this.telefone = telefone;
    }
    
    public abstract String getTipoCadastro();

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

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getDtaNasc() {
        return dtaNasc;
    }

    public void setDtaNasc(LocalDate dtaNasc) {
        this.dtaNasc = dtaNasc;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
    
    @Override
    public String toString() {
        return "Pessoa [nome=" + nome + ", cpf=" + cpf + ", dtaNasc=" + dtaNasc + "]";
    }
}
