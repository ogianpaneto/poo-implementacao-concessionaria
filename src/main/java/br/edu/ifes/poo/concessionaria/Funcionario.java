package br.edu.ifes.poo.concessionaria;

public class Funcionario extends Pessoa {
    protected double salario;
    
    // Construtores
    public Funcionario(String nome, String cpf, int dia, int mes, int ano, double salario){
        super(nome, cpf, dia, mes, ano);
        this.salario = salario;
    }
    
    // Aqui vai os gets que vamos precisar
    
    // Metodos 
    public double getSalario(int mes, int ano)  {
        return this.salario;
    }
    
    @Override
    public String toString() {
        return "";
    }
}