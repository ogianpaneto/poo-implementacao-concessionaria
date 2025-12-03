package br.edu.ifes.poo.concessionaria;

public class Eletrico extends Veiculo {
    private double autonomiaBat;
    private double capacidadeBat;
    
    /********************************* CONSTRUTORES *********************************/
    public Eletrico(String marca, String modelo, int anoFab, int mesFab, int anoMod, double valor, double autonomiaBat, double capacidadeBat) {
        super(marca, modelo, anoFab, mesFab, anoMod, valor);
        this.autonomiaBat = autonomiaBat;
        this.capacidadeBat = capacidadeBat;
    }
    
    /********************************* GETTERS *********************************/
    public double getAutonomiaBat() {
        return this.autonomiaBat;
    }
    public double getCapacidadeBat() {
        return this.capacidadeBat;
    }
    @Override
    public double getAutonomia() {
        return this.autonomiaBat;
    }
    
    /********************************* toString *********************************/
    @Override
    public String toString() {
        return super.toString() + " (Elétrico)";
    }
    
}