package br.edu.ifes.poo.concessionaria;

public class Cliente extends Pessoa {
    private String email;

    // Construtores
    public Cliente(String nome, String cpf, int dia, int mes, int ano, String email) {
        super(nome, cpf, dia, mes, ano);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }
    
    // Metodos 
    @Override
    public String toString() {
        return super.toString() + " - " + this.email;
    }

}