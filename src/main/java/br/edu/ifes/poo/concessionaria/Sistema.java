// 有趣的塞贝尔

package br.edu.ifes.poo.concessionaria;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Sistema {
    private final List<Cliente> clientes;
    private final List<Veiculo> veiculos;
    private final List<Vendedor> vendedores;
    private final List<Gerente> gerentes;

    public Sistema() {
        this.clientes = new ArrayList<>();
        this.veiculos = new ArrayList<>();
        this.vendedores = new ArrayList<>();
        this.gerentes = new ArrayList<>();
    }

    /********************************* GETTERS *********************************/
    public List<Cliente> getClientes() {
        return clientes;
    }
    public List<Veiculo> getVeiculos() {
        return veiculos;
    }
    public List<Vendedor> getVendedores() {
        return vendedores;
    }
    public List<Gerente> getGerentes() {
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
        
        System.out.println("RELATÓRIO DE VENDAS MENSAL DE " + mes + "/" + ano + ":");
        for (Vendedor vdo: this.vendedores) {
            for (Venda vda: vdo.getVendidos()) {
                if (vda.getData().getAno() == ano && vda.getData().getMes() == mes) {
                    System.out.println("Vendedor: " + vdo.getNome() + " (Salário neste mês: RS" + vdo.getSalario(mes, ano) + ")");
                    System.out.println(vda);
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
        
        // Coletar todas as vendas do ano
        List<VendaComVendedor> vendasDoAno = new ArrayList<>();
        for (Vendedor vdo: this.vendedores) {
            for (Venda vda: vdo.getVendidos()) {
                if (vda.getData().getAno() == ano) {
                    vendasDoAno.add(new VendaComVendedor(vda, vdo));
                }
            }
        }
        
        // Ordenar conforme especificado:
        // 1. Nome do vendedor (alfabético)
        // 2. Valor da venda (maior para menor)
        // 3. Data (mais recente para mais antiga)
        // 4. CPF do comprador
        vendasDoAno.sort(Comparator
            .comparing((VendaComVendedor vv) -> vv.vendedor.getNome())
            .thenComparing((VendaComVendedor vv) -> -vv.venda.valor())
            .thenComparing((VendaComVendedor vv) -> -vv.venda.getData().getAno())
            .thenComparing((VendaComVendedor vv) -> -vv.venda.getData().getMes())
            .thenComparing((VendaComVendedor vv) -> -vv.venda.getData().getDia())
            .thenComparing((VendaComVendedor vv) -> vv.venda.getCliente().getCpf())
        );

        System.out.println("RELATÓRIO DE VENDAS ANUAL DE " + ano + ":");
        for (VendaComVendedor vv: vendasDoAno) {
            System.out.println("Vendedor: " + vv.vendedor.getNome());
            System.out.println(vv.venda);
            System.out.println("***************************************");
            total += vv.venda.valor();
        }
        System.out.println("Total: R$" + total);
    }
    
    /********************************* CLASSE AUXILIAR PARA ORDENAÇÃO *********************************/
    private static class VendaComVendedor {
        Venda venda;
        Vendedor vendedor;
        
        VendaComVendedor(Venda venda, Vendedor vendedor) {
            this.venda = venda;
            this.vendedor = vendedor;
        }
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
        System.out.println("RELATÓRIO DE VENDAS DO VENDEDOR:");
        System.out.println(" Vendas do vendedor " + vdo.getNome() + " :");
        for (Venda vda: vdo.getVendidos()) {
                    System.out.println(vda);
                    System.out.println("***************************************");
                    total += vda.valor();
        }
        System.out.println("Total: R$" + total);
    }
    
    /********************************* PERSISTÊNCIA EM ARQUIVOS *********************************/
    public void salvarDados() {
        try (java.io.PrintWriter pw = new java.io.PrintWriter("dados.txt")) {
            // Salvar clientes
            pw.println("CLIENTES");
            for (Cliente c : clientes) {
                pw.println(c.getNome() + "|" + c.getCpf() + "|" + 
                          c.getNasc().getDia() + "|" + c.getNasc().getMes() + "|" + c.getNasc().getAno() + "|" +
                          c.getEmail());
            }
            
            // Salvar vendedores
            pw.println("VENDEDORES");
            for (Vendedor v : vendedores) {
                pw.println(v.getNome() + "|" + v.getCpf() + "|" + 
                          v.getNasc().getDia() + "|" + v.getNasc().getMes() + "|" + v.getNasc().getAno() + "|" +
                          v.getSalario(1, 2025) + "|" + v.getComissao());
            }
            
            // Salvar gerentes
            pw.println("GERENTES");
            for (Gerente g : gerentes) {
                pw.println(g.getNome() + "|" + g.getCpf() + "|" + 
                          g.getNasc().getDia() + "|" + g.getNasc().getMes() + "|" + g.getNasc().getAno() + "|" +
                          g.getSalario(1, 2025) + "|" + g.getSenha());
            }
            
            // Salvar veículos
            pw.println("VEICULOS");
            for (Veiculo veiculo : veiculos) {
                if (veiculo instanceof Eletrico) {
                    Eletrico e = (Eletrico) veiculo;
                    pw.println("ELETRICO|" + e.getMarca() + "|" + e.getModelo() + "|" + 
                              e.getAnoFabricacao() + "|" + e.getMesFabricacao() + "|" + e.getAnoModelo() + "|" + 
                              e.getValor() + "|" + e.getAutonomiaBat() + "|" + e.getCapacidadeBat());
                } else if (veiculo instanceof Hibrido) {
                    Hibrido h = (Hibrido) veiculo;
                    pw.println("HIBRIDO|" + h.getMarca() + "|" + h.getModelo() + "|" + 
                              h.getAnoFabricacao() + "|" + h.getMesFabricacao() + "|" + h.getAnoModelo() + "|" + 
                              h.getValor() + "|" + h.getAutonomiaComb() + "|" + h.getCapacidadeComb() + "|" +
                              h.getAutonomiaBat() + "|" + h.getCapacidadeBat());
                } else if (veiculo instanceof Combustao) {
                    Combustao c = (Combustao) veiculo;
                    pw.println("COMBUSTAO|" + c.getMarca() + "|" + c.getModelo() + "|" + 
                              c.getAnoFabricacao() + "|" + c.getMesFabricacao() + "|" + c.getAnoModelo() + "|" + 
                              c.getValor() + "|" + c.getAutonomiaComb() + "|" + c.getCapacidadeComb());
                }
            }
            
            // Salvar vendas
            pw.println("VENDAS");
            for (Vendedor vendedor : vendedores) {
                for (Venda venda : vendedor.getVendidos()) {
                    int veiculoIndex = veiculos.indexOf(venda.getVeiculo());
                    pw.println(vendedor.getCpf() + "|" + veiculoIndex + "|" + 
                              venda.getCliente().getCpf() + "|" + venda.getDesconto() + "|" +
                              venda.getData().getDia() + "|" + venda.getData().getMes() + "|" + venda.getData().getAno() + "|" +
                              venda.getChassi());
                }
            }
            
            pw.println("FIM");
        } catch (java.io.IOException e) {
            System.out.println("Erro ao salvar dados: " + e.getMessage());
        }
    }
    
    public void carregarDados() {
        try (java.util.Scanner sc = new java.util.Scanner(new java.io.File("dados.txt"))) {
            String secao = "";
            
            while (sc.hasNextLine()) {
                String linha = sc.nextLine();
                
                if (linha.equals("CLIENTES") || linha.equals("VENDEDORES") || 
                    linha.equals("GERENTES") || linha.equals("VEICULOS") || 
                    linha.equals("VENDAS") || linha.equals("FIM")) {
                    secao = linha;
                    continue;
                }
                
                String[] dados = linha.split("\\|");
                
                switch (secao) {
                    case "CLIENTES" -> {
                        Cliente c = new Cliente(dados[0], dados[1], 
                                              Integer.parseInt(dados[2]), Integer.parseInt(dados[3]), Integer.parseInt(dados[4]),
                                              dados[5]);
                        clientes.add(c);
                    }
                    case "VENDEDORES" -> {
                        Vendedor v = new Vendedor(dados[0], dados[1],
                                                 Integer.parseInt(dados[2]), Integer.parseInt(dados[3]), Integer.parseInt(dados[4]),
                                                 Double.parseDouble(dados[5]), Double.parseDouble(dados[6]));
                        vendedores.add(v);
                    }
                    case "GERENTES" -> {
                        Gerente g = new Gerente(dados[0], dados[1],
                                              Integer.parseInt(dados[2]), Integer.parseInt(dados[3]), Integer.parseInt(dados[4]),
                                              Double.parseDouble(dados[5]), dados[6]);
                        gerentes.add(g);
                    }
                    case "VEICULOS" -> {
                        switch (dados[0]) {
                            case "ELETRICO" -> {
                                Eletrico e = new Eletrico(dados[1], dados[2],
                                                         Integer.parseInt(dados[3]), Integer.parseInt(dados[4]), Integer.parseInt(dados[5]),
                                                         Double.parseDouble(dados[6]), Double.parseDouble(dados[7]), Double.parseDouble(dados[8]));
                                veiculos.add(e);
                            }
                            case "COMBUSTAO" -> {
                                Combustao c = new Combustao(dados[1], dados[2],
                                                           Integer.parseInt(dados[3]), Integer.parseInt(dados[4]), Integer.parseInt(dados[5]),
                                                           Double.parseDouble(dados[6]), Double.parseDouble(dados[7]), Double.parseDouble(dados[8]));
                                veiculos.add(c);
                            }
                            case "HIBRIDO" -> {
                                Hibrido h = new Hibrido(dados[1], dados[2],
                                                       Integer.parseInt(dados[3]), Integer.parseInt(dados[4]), Integer.parseInt(dados[5]),
                                                       Double.parseDouble(dados[6]), 
                                                       Double.parseDouble(dados[7]), Double.parseDouble(dados[8]),
                                                       Double.parseDouble(dados[9]), Double.parseDouble(dados[10]));
                                veiculos.add(h);
                            }
                        }
                    }
                    case "VENDAS" -> {
                        Vendedor vendedor = localizarVendedor(dados[0]);
                        Veiculo veiculo = veiculos.get(Integer.parseInt(dados[1]));
                        Cliente cliente = localizarCliente(dados[2]);
                        Data data = new Data(Integer.parseInt(dados[4]), Integer.parseInt(dados[5]), Integer.parseInt(dados[6]));
                        Venda venda = new Venda(veiculo, cliente, Double.parseDouble(dados[3]), data, dados[7]);
                        if (vendedor != null) {
                            vendedor.addVenda(venda);
                        }
                    }
                }
            }
        } catch (java.io.FileNotFoundException e) {
            // Arquivo não existe ainda, não é erro
        } catch (Exception e) {
            System.out.println("Erro ao carregar dados: " + e.getMessage());
        }
    }
}