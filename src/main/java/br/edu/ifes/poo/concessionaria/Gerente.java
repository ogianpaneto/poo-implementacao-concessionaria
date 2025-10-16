package br.edu.ifes.poo.concessionaria;

public class Gerente extends Funcionario {
    private String senha;
    
    // Construtores
    public Gerente(String nome, String cpf, int dia, int mes, int ano, double salario, String senha) {
        super(nome, cpf, dia, mes, ano, salario);
        this.senha = senha;
    }
    
    // Aqui vai os gets que vamos precisar

    // Metodos    
    public boolean validarAcesso(String senha) {
        return this.senha.equals(senha);
    }
    
}