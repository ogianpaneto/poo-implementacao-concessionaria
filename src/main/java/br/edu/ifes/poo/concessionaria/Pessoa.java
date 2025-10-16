package br.edu.ifes.poo.concessionaria;

public class Pessoa {
    protected String nome;
    protected String cpf;
    protected Data nasc;

    // Construtores
    public Pessoa(String nome, String cpf, int dia, int mes, int ano) {
        this.nome = nome;
        this.cpf = cpf;
        this.nasc = new Data(dia,mes,ano);
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    // Metodos 
    public Data getNasc() {
        return nasc;
    }
    // Arrumar o getIdade (esqueci a logica pra calcular a idade)
    public int getIdade(Data hoje){
        return 1; 
    }
    
    @Override
    public String toString() {
        return this.nome + " - CPF: " + this.cpf;
    }
}