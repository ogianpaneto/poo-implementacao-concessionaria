package br.edu.ifes.poo.concessionaria;

import java.util.ArrayList;

public class Vendedor extends Funcionario {
    private double comissao;
    private ArrayList<Venda> vendidos;
    
    // Construtores
    public Vendedor(String nome, String cpf, int dia, int mes, int ano, double salario, double comissao, ArrayList<Venda> vendidos) {
        super(nome, cpf, dia, mes, ano, salario);
        this.comissao = comissao;
        this.vendidos = vendidos;
    }
    public Vendedor(String nome, String cpf, int dia, int mes, int ano, double salario, double comissao) {
        super(nome, cpf, dia, mes, ano, salario);
        this.comissao = comissao;
    }
    
    // Aqui vai os gets que vamos precisar
    public ArrayList<Venda> getVendidos() {
        return this.vendidos;
    }

    // Metodos
    @Override
    public double getSalario(int mes, int ano) {
        return this.salario + this.comissaoTotal(mes, ano);
    }
    
    public double comissaoTotal(int mes, int ano){
        double total = 0.0;
        for (Venda v : this.vendidos) {
            if (v.getData().getMes() == mes && v.getData().getAno() == ano) {
                total += v.valor();
            }
        }

        return total * this.comissao;
    }
    
    public double comissaoTotal(int ano) {
        double total = 0.0;
        for (Venda v : this.vendidos) {
            if (v.getData().getAno() == ano) {
                total += v.valor();
            }
        }
        
        return total * this.comissao;
    }
    
    public void addVenda(Venda v) {
        this.vendidos.add(v); 
    }

    @Override
    public String toString() {
        return this.nome + " - CPF: " + this.cpf;
    }
}