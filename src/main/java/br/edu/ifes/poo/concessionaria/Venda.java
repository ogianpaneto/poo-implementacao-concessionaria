package br.edu.ifes.poo.concessionaria;

public class Venda {
    private Veiculo veiculo;
    private Cliente cliente;
    private double desconto;
    private Data d;
    private String chassi;
    
    /********************************* CONSTRUTORES *********************************/
    public Venda(Veiculo veiculo, Cliente cliente, double desconto, Data d, String chassi) {
        this.veiculo = veiculo;
        this.cliente = cliente;
        this.desconto = desconto;
        this.d = d;
        this.chassi = chassi;
    }

    /********************************* GETTERS *********************************/
    public Data getData() {
        return this.d;
    }
    public Veiculo getVeiculo() {
        return this.veiculo;
    }
    public Cliente getCliente() {
        return this.cliente;
    }
    public double getDesconto() {
        return this.desconto;
    }
    public String getChassi() {
        return this.chassi;
    }

    /********************************* SETTERS *********************************/
    public void setDesconto(double desconto, Gerente gerente, String senha) {
        // se gerente for valido, seta o desconto
        if (gerente.validarAcesso(senha)) {
            this.desconto = desconto;
        }
        else {
            this.desconto = 0.0;
        }
    }
    
    /********************************* METODOS *********************************/
    public double valor() {
        // Retorna o valor total da venda menos o desconto
        return this.veiculo.getValor() - desconto;
    }

    /********************************* toString *********************************/
    @Override
    public String toString() {
        // retorna string com informacoes da venda
        return "Veiculo: " + veiculo + "\nCliente: " + cliente + "\nValor da venda: R$" + valor() + "\nData: " + d;
    }
}