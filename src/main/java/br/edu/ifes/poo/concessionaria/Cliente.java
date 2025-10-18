package br.edu.ifes.poo.concessionaria;

public class Cliente extends Pessoa {
    private String email;

    /********************************* CONSTRUTORES *********************************/
    public Cliente(String nome, String cpf, int dia, int mes, int ano, String email) {
        super(nome, cpf, dia, mes, ano);
        this.email = email;
    }

    /********************************* GETTERS *********************************/
    public String getEmail() {
        return email;
    }
    
    /********************************* toString *********************************/ 
    @Override
    public String toString() {
        return super.toString() + " - " + this.email;
    }
}