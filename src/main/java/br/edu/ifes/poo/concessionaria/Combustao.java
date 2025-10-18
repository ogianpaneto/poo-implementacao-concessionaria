package br.edu.ifes.poo.concessionaria;

public class Combustao extends Veiculo {
    private double autonomiaComb;
    private double capacidadeComb;
    
    /********************************* CONSTRUTORES *********************************/
    public Combustao(String marca, String modelo, int anoFab, int mesFab, int anoMod, double valor, double autonomiaComb, double capacidadeComb) {
        super(marca, modelo, anoFab, mesFab, anoMod, valor);
        this.autonomiaComb = autonomiaComb;
        this.capacidadeComb = capacidadeComb;
    }

    /********************************* MÉTODOS *********************************/
    @Override
    public double getAutonomia() {
        return this.autonomiaComb;
    }
    
    /********************************* toString *********************************/
    @Override
    public String toString() {
        return super.toString() + " (Combustão)";
    }
}