package br.edu.ifes.poo.concessionaria;

public abstract class Funcionario extends Pessoa {
    protected double salario;

    /********************************* CONSTRUTORES *********************************/
    public Funcionario(String nome, String cpf, int dia, int mes, int ano, double salario){
        super(nome, cpf, dia, mes, ano);
        this.salario = salario;
    }
    
    /********************************* GETTERS *********************************/
    public double getSalario(int mes, int ano)  {
        return this.salario;
    }
}