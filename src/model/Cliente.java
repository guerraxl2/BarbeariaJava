package model;

import java.time.LocalDate;

public class Cliente extends Pessoa{

    public Cliente(int id, String nome, String cpf, LocalDate dtaNasc, String telefone) {
        super(id, nome, cpf, dtaNasc, telefone);
    }
    
    @Override
    public String getTipoCadastro(){
        return "Cliente";
    }

    @Override
    public String toString() {
        return "Cliente []";
    }
}
