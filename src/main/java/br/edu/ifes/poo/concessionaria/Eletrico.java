package br.edu.ifes.poo.concessionaria;

public class Eletrico extends Veiculo {
    private double autonomiaBat;
    private double capacidadeBat;
    
    // Construtores
    public Eletrico(String marca, String modelo, int anoFab, int mesFab, int anoMod, double valor, double autonomiaBat, double capacidadeBat) {
        super(marca, modelo, anoFab, mesFab, anoMod, valor);
        this.autonomiaBat = autonomiaBat;
        this.capacidadeBat = capacidadeBat;
    }
    
    // Aqui vai os gets que vamos precisar
    
    // Metodos
    @Override
    public int getAutonomia() {
        return (int)this.autonomiaBat;
    }
    
    @Override
    public String toString() {
        return super.toString() + " (Elétrico)";
    }
    
}