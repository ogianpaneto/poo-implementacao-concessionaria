package br.edu.ifes.poo.concessionaria;

public class Venda {
    private Veiculo veiculo;
    private Cliente cliente;
    private double desconto;
    private Data d;
    private String chassi;
    
    // Construtores
    
    // Aqui vai os gets que vamos precisar
    public Data getData() {
        return this.d;
    }

    // Metodos
    public double valor() {
        // retorna valor total da venda menos desconto
        return this.veiculo.getValor() - desconto;
    }

    public void setDesconto(double desconto, Gerente gerente, String senha) {
        // se gerente for valido, seta o desconto
        if (gerente.validarAcesso(senha)) {
            this.desconto = desconto;
        }
        else {
            this.desconto = 0.0;
        }
    }

    @Override
    public String toString() {
        // retorna string com informacoes da venda
        return "Veiculo: " + this.veiculo.toString() + "\nCliente: " + this.cliente.toString() + "\nValor da venda: R$" + this.valor() + "\nData: " + this.d.toString();
    }
}