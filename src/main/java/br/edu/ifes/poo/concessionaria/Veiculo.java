package br.edu.ifes.poo.concessionaria;

public abstract class Veiculo {
    protected String marca;
    protected String modelo;
    protected int anoFab;
    protected int mesFab;
    protected int anoMod;
    protected double valor;
    
    /********************************* CONSTRUTORES *********************************/
    public Veiculo(String marca, String modelo, int anoFab, int mesFab, int anoMod, double valor) {
        this.marca = marca;
        this.modelo = modelo;
        this.anoFab = anoFab;
        this.mesFab = mesFab;
        this.anoMod = anoMod;
        this.valor = valor;
    }
    
    /********************************* GETTERS *********************************/
    public double getValor() {
        return this.valor;
    }
    public String getModelo() {
        return this.modelo;
    }
    public int getAnoModelo() {
        return this.anoMod;
    }
    public int getAnoFabricacao() {
        return this.anoFab;
    }
    public int getMesFabricacao() {
        return this.mesFab;
    }
    public String getMarca() {
        return this.marca;
    }
    public double getAutonomia() {
        return 0.0;
    }
    
    /********************************* toString *********************************/
    @Override
    public String toString() {
        return this.marca + " " + this.modelo + " " + this.anoFab + "/" + this.anoMod + " - Autonomia: " + this.getAutonomia() + "km";
    }
    
}