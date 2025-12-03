package br.edu.ifes.poo.concessionaria;

public abstract class Pessoa {
    protected String nome;
    protected String cpf;
    protected Data nasc;

    /********************************* CONSTRUTORES *********************************/
    public Pessoa(String nome, String cpf, int dia, int mes, int ano) {
        this.nome = nome;
        this.cpf = cpf;
        this.nasc = new Data(dia,mes,ano);
    }

    /********************************* GETTERS *********************************/
    public String getNome() {
        return nome;
    }
    public String getCpf() {
        return cpf;
    } 
    public Data getNasc() {
        return nasc;
    }
    public int getIdade(Data hoje){
        return calcularIdade(hoje);
    }

    /********************************* METODOS *********************************/
    public int calcularIdade(Data hoje){
        int idade = hoje.getAno() - nasc.getAno();
        if (hoje.getMes() < nasc.getMes()) {
            return idade - 1;
        }
        else if (hoje.getMes() == nasc.getMes()) {
            if (hoje.getDia() < nasc.getDia()) {
                return idade - 1;
            }
        }
        return idade;
    }

    /********************************* toString *********************************/
    @Override
    public String toString() {
        return this.nome + " - CPF: " + this.cpf;
    }
}