package br.edu.ifes.poo.concessionaria;

public class Data {
    private int dia;
    private int mes;
    private int ano;

    /********************************* CONSTRUTORES *********************************/
    public Data(int dia, int mes, int ano) {
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    /********************************* GETTERS *********************************/
    public int getDia() {
        return dia;
    }
    public int getMes() {
        return mes;
    }
    public int getAno() {
        return ano;
    }

    /********************************* toString *********************************/
    @Override
    public String toString() {
        return this.dia + "/" + this.mes + "/" + this.ano;
    }
}