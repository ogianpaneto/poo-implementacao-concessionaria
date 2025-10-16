package br.edu.ifes.poo.concessionaria;

public class Combustao extends Veiculo {
    private double autonomiaComb;
    private double capacidadeComb;
    
    // Construtores
    public Combustao(String marca, String modelo, int anoFab, int mesFab, int anoMod, double valor, double autonomiaComb, double capacidadeComb) {
        super(marca, modelo, anoFab, mesFab, anoMod, valor);
        this.autonomiaComb = autonomiaComb;
        this.capacidadeComb = capacidadeComb;
    }
    
    // Aqui vai os gets que vamos precisar

    // Metodos
    @Override
    public int getAutonomia() {
        return (int)this.autonomiaComb;
    }
    
    @Override
    public String toString() {
        return super.toString() + " (Combustão)";
    }
    
}