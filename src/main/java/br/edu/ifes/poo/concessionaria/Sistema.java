// 有趣的塞贝尔

package br.edu.ifes.poo.concessionaria;

import java.util.ArrayList;

public class Sistema {
    private ArrayList<Cliente> clientes;
    private ArrayList<Veiculo> veiculos;
    private ArrayList<Vendedor> vendedores;
    private ArrayList<Gerente> gerentes;

    public Sistema() {
        this.clientes = new ArrayList<>();
        this.veiculos = new ArrayList<>();
        this.vendedores = new ArrayList<>();
        this.gerentes = new ArrayList<>();
    }

    /********************************* GETTERS *********************************/
    public ArrayList<Cliente> getClientes() {
        return clientes;
    }
    public ArrayList<Veiculo> getVeiculos() {
        return veiculos;
    }
    public ArrayList<Vendedor> getVendedores() {
        return vendedores;
    }
    public ArrayList<Gerente> getGerentes() {
        return gerentes;
    }

    /********************************* MÉTODOS DE ADICIONAR NO ARRAY *********************************/
    public void adicionar(Cliente cliente){
        this.clientes.add(cliente);
    }
    public void adicionar(Veiculo veiculo){
        this.veiculos.add(veiculo);
    }
    public void adicionar(Vendedor vendedor){
        this.vendedores.add(vendedor);
    }
    public void adicionar(Gerente gerente){
        this.gerentes.add(gerente);
    }

    /********************************* MÉTODOS DE LISTAGEM *********************************/
    public void listarClientes() {
        System.out.println("Clientes cadastrados:");

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado");
        }
        else {
            for (Cliente c : this.clientes) {
                System.out.println(c);
            }
        }
    }
    public void listarVeiculos() {
        System.out.println("Veículos cadastrados:");
        
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado");
        }
        else {
            int i = 1;
            for (Veiculo c : this.veiculos) {
                System.out.println(i + ") " + c);
                i++;
            }
        }
    }
    public void listarVendedores() {
        System.out.println("Vendedores cadastrados:");

        if (vendedores.isEmpty()) {
            System.out.println("Nenhum vendedor cadastrado");
        }
        else {
            for (Vendedor c : this.vendedores) {
                System.out.println(c);
            }
        }
    }
    public void listarGerentes() {
        System.out.println("Gerentes cadastrados:");

        if (gerentes.isEmpty()) {
            System.out.println("Nenhum gerente cadastrado");
        }
        else {
            for (Gerente c : this.gerentes) {
                System.out.println(c);
            }
        }
    }

    /********************************* MÉTODOS DE LOCALIZAÇÃO *********************************/
    public Cliente localizarCliente(String cpf) {
        for (Cliente c : this.clientes) {
            if (c.getCpf().equals(cpf)) {
                return c;
            }
        }
        return null;
    }
    public Vendedor localizarVendedor(String cpf) {
        for (Vendedor c : this.vendedores) {
            if (c.getCpf().equals(cpf)) {
                return c;
            }
        }
        return null;
    }
    public Gerente localizarGerente(String cpf) {
        for (Gerente c : this.gerentes) {
            if (c.getCpf().equals(cpf)) {
                return c;
            }
        }
        return null;
    }

    public void atribuirVendaVendedor(Venda venda, Vendedor vendedor) {
        vendedor.addVenda(venda);
    }

    /********************************* RELATÓRIO DE VENDAS MENSAL *********************************/
    public void relatorio(int mes, int ano) {
        double total = 0.0;
        
        System.out.println("*** RELATÓRIO DE VENDAS MENSAL DE " + mes + "/" + ano + " ***");
        for (Vendedor vdo: this.vendedores) {
            for (Venda vda: vdo.getVendidos()) {
                if (vda.getData().getAno() == ano && vda.getData().getMes() == mes) {
                    System.out.println("Vendedor: " + vdo.getNome() + "(Salário neste mês: R$" + vdo.getSalario(mes, ano) + ")");
                    System.out.println("Veiculo: " + vda.getVeiculo().toString());
                    // conferir essa linha aqui depois
                    System.out.println("Cliente: " + vda.getCliente().toString());
                    System.out.println("Valor da venda: R$" + vda.valor());
                    System.out.println("Data: " + vda.getData().toString());
                    System.out.println("***************************************");
                    total += vda.valor();
                }
            }
        }
        System.out.println("Total: R$" + total);
    }
    /********************************* RELATÓRIO DE VENDAS ANUAL *********************************/
    public void relatorio(int ano) {
        double total = 0.0;

        System.out.println("*** RELATÓRIO DE VENDAS ANUAL DE " + ano + " ***");
        for (Vendedor vdo: this.vendedores) {
            for (Venda vda: vdo.getVendidos()) {
                if (vda.getData().getAno() == ano) {
                    System.out.println("Vendedor: " + vdo.getNome());
                    System.out.println("Veiculo: " + vda.getVeiculo().toString());
                    // conferir essa linha aqui depois tb
                    System.out.println("Cliente: " + vda.getCliente().toString());
                    System.out.println("Valor da venda: R$" + vda.valor());
                    System.out.println("Data: " + vda.getData().toString());
                    System.out.println("***************************************");
                    total += vda.valor();
                }
            }
        }
        System.out.println("Total: R$" + total);
    }
    /********************************* RELATÓRIO DE VENDAS VENDEDOR *********************************/
    public void relatorio(String cpf) {
        Vendedor vdo = null;
        for (Vendedor v: this.vendedores) {
            if (v.getCpf().equals(cpf)) {
                vdo = v;
            }
        }
        if (vdo == null) {
            System.out.println("Nenhum vendedor com esse CPF foi encontrado.");
            return;
        }

        double total = 0.0;
        System.out.println("*** RELATÓRIO DE VENDAS DO VENDEDOR ***");
        System.err.println("Vendas do vendedor " + vdo.getNome() + " :");
        for (Venda vda: vdo.getVendidos()) {
                    System.out.println("Veiculo: " + vda.getVeiculo().toString());
                    // conferir essa linha aqui depois tb
                    System.out.println("Cliente: " + vda.getCliente().toString());
                    System.out.println("Valor da venda: R$" + vda.valor());
                    System.out.println("Data: " + vda.getData().toString());
                    System.out.println("***************************************");
                    total += vda.valor();
        }
        System.out.println("Total: R$" + total);
    }
}