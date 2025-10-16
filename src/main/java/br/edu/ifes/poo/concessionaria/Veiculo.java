package br.edu.ifes.poo.concessionaria;

public class Veiculo {
    protected String marca;
    protected String modelo;
    protected int anoFab;
    protected int mesFab;
    protected int anoMod;
    protected double valor;
    
    // Construtores
    public Veiculo(String marca, String modelo, int anoFab, int mesFab, int anoMod, double valor) {
        this.marca = marca;
        this.modelo = modelo;
        this.anoFab = anoFab;
        this.mesFab = mesFab;
        this.anoMod = anoMod;
        this.valor = valor;
    }
    
    // Aqui vai os gets que vamos precisar

    // Metodos
    public int getAutonomia() {
        return 0;
    }
    
    @Override
    public String toString() {
        return this.marca + " " + this.modelo + " " + this.anoFab + "/" + this.anoMod + " - Autonomia: " + this.getAutonomia() + "km";
    }
    
}