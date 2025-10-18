package br.edu.ifes.poo.concessionaria;

public class Hibrido extends Veiculo {
    private double autonomiaComb;
    private double capacidadeComb;
    private double autonomiaBat;
    private double capacidadeBat;
    
    /********************************* CONSTRUTORES *********************************/
    public Hibrido(String marca, 
                    String modelo, 
                    int anoFab, int mesFab, 
                    int anoMod, 
                    double valor, 
                    double autonomiaComb, double capacidadeComb, 
                    double autonomiaBat, double capacidadeBat) {
        super(marca, modelo, anoFab, mesFab, anoMod, valor);
        this.autonomiaComb = autonomiaComb;
        this.capacidadeComb = capacidadeComb;
        this.autonomiaBat = autonomiaBat;
        this.capacidadeBat = capacidadeBat;
    }
    
    /********************************* GETTERS *********************************/
    @Override
    public double getAutonomia() {
        return this.autonomiaBat + this.autonomiaComb; 
    }
    
    /********************************* toString *********************************/
    @Override
    public String toString() {
        return super.toString() + " (Híbrido)";
    }
    
}