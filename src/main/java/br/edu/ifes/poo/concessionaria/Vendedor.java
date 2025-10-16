package br.edu.ifes.poo.concessionaria;

public class Vendedor extends Funcionario {
    private double comissao;
    private Venda[] vendidos;
    
    // Construtores
    public Vendedor(String nome, String cpf, int dia, int mes, int ano, double salario, double comissao, Venda[] vendidos) {
        super(nome, cpf, dia, mes, ano, salario);
        this.comissao = comissao;
        this.vendidos = vendidos;
    }
    
    // Aqui vai os gets que vamos precisar
    
    // Metodos
    @Override
    public double getSalario(int mes, int ano) {
        return this.salario;
    }
    
    public double comissaoTotal(int mes, int ano){
        return 0.0;
    }
    
    public double comissaoTotal(int ano) {
        return 0.0;
    }
    
    /*public void addVenda(Venda v) {
    *    this.vendidos = v
    * ta estranho isso aqui 
    }
    */
}