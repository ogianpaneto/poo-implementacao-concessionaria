package br.edu.ifes.poo.concessionaria;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Classe com as rotinas de entrada e saída do projeto
 * @author Hilario Seibel Junior e Davi Henrique Comério e Gian Lucca Decoté Paneto Neves
 */
public class Entrada {
    public Scanner input;

    /**
     * Construtor da classe Entrada
     * Se houver um arquivo input.txt na pasta em que o projeto está sendo executado,
     * define que o Scanner vai ler deste arquivo e não do teclado.
     * Se o arquivo não existir, define que o Scanner vai ler da entrada padrão (teclado)
     * NÃO ALTERE O CODIGO DESSA CLASSE!
     */
    public Entrada() {
        try {
            // Se houver um arquivo input.txt, o Scanner vai ler dele.
            this.input = new Scanner(new FileInputStream("inpdut.txt"));
        } catch (FileNotFoundException e) {
            // Caso contrário, vai ler do teclado.
            this.input = new Scanner(System.in);
        }
    }

    /**
     * Faz a leitura de uma linha inteira
     * Ignora linhas começando com #, que vão indicar comentários no arquivo de entrada:
     * @param msg: Mensagem que será exibida ao usuário
     * @return Uma String contendo a linha que foi lida
     */
    private String lerLinha(String msg) {
        // Imprime uma mensagem ao usuário, lê uma e retorna esta linha
        System.out.print(msg);
        String linha = this.input.nextLine();

        // Ignora linhas começando com #, que vão indicar comentários no arquivo de entrada:
        while (linha.charAt(0) == '#') linha = this.input.nextLine();
        return linha;
    }

    /**
     * Faz a leitura de um número inteiro
     * @param msg: Mensagem que será exibida ao usuário
     * @return O número digitado pelo usuário convertido para int
     */
    private int lerInteiro(String msg) {
        // Imprime uma mensagem ao usuário, lê uma linha contendo um inteiro e retorna este inteiro
        String linha = this.lerLinha(msg);
        return Integer.parseInt(linha);
    }

    /**
     * Faz a leitura de um double
     * @param msg: Mensagem que será exibida ao usuário
     * @return O número digitado pelo usuário convertido para double
     */
    private double lerDouble(String msg) {
        // Imprime uma mensagem ao usuário, lê uma linha contendo um double e retorna este double
        String linha = this.lerLinha(msg);
        return Double.parseDouble(linha);
    }

    /**
     * Imprime o menu principal, lê a opção escolhida pelo usuário e retorna a opção selecionada.
     * @return Inteiro contendo a opção escolhida pelo usuário
     */
    public int menu() {
        // Imprime o menu principal, lê a opção escolhida pelo usuário e retorna a opção selecionada.

        String msg = "*********************\n" +
                "Escolha uma opção:\n" +
                "1) Cadastrar Cliente\n" +
                "2) Cadastrar Vendedor\n" +
                "3) Cadastrar Gerente\n" +
                "4) Cadastrar Veículo\n" +
                "5) Cadastrar Venda\n" +
                "6) Relatório de Vendas Mensal\n" +
                "7) Relatório de Vendas Anual\n" +
                "8) Relatório de Vendas do Vendedor:\n" +
                "0) Sair\n";

        int op = this.lerInteiro(msg);

        while (op < 0 || op > 11) {
            System.out.println("Opção inválida. Tente novamente: ");
            op = this.lerInteiro(msg);
        }

        return op;
    }

    /***************************************************/

    /**
     * Lê os dados de um novo Cliente e cadastra-o no sistema.
     * @param s: Um objeto da classe Sistema
     */
    
    /********************************* 1) CADASTRAR CLIENTE *********************************/
    public void cadCliente(Sistema s) {
        s.listarClientes();

        String cpf = null;
        String nome = null;
        String email = null;
        int dia = 0;
        int mes = 0;
        int ano = 0;
        try {
            nome = this.lerLinha("Digite o nome do cliente: ");
            cpf = this.lerLinha("Digite o cpf do cliente: ");
            dia = this.lerInteiro("Digite o dia do nascimento do cliente: ");
            mes = this.lerInteiro("Digite o mês do nascimento do cliente: ");
            ano = this.lerInteiro("Digite o ano do nascimento do cliente: ");
            email = this.lerLinha("Digite o email do cliente: ");
        }
        catch (NumberFormatException e) {
            System.out.println("Error: Número inválido");
        }
        catch (StringIndexOutOfBoundsException | NullPointerException e) {
            System.out.println("Error: Campo vazio");
        }
        if (s.localizarCliente(cpf) == null) { // Garantindo que o não CPF esteja duplicado.
            Cliente c = new Cliente(nome, cpf, dia, mes, ano, email);
            s.adicionar(c);
        }
        else {
            System.out.println("Erro: CPF duplicado. Cliente não adicionado.");
        }
    }

    /********************************* 2) CADASTRAR VENDEDOR *********************************/ 
    public void cadVendedor(Sistema s) {
        s.listarVendedores();

        String cpf = null;
        String nome = null;
        int dia = 0;
        int mes = 0;
        int ano = 0;
        double salario = 0;
        double comissao = 0;
        try {
        nome = this.lerLinha("Digite o nome do vendedor: ");
        cpf = this.lerLinha("Digite o cpf do vendedor: ");
        dia = this.lerInteiro("Digite o dia do nascimento do vendedor: ");
        mes = this.lerInteiro("Digite o mês do nascimento do vendedor: ");
        ano = this.lerInteiro("Digite o ano do nascimento do vendedor: ");
        salario = this.lerDouble("Digite o salário mensal fixo do vendedor: ");
        comissao = this.lerDouble("Digite o percentual de comissão deste vendedor: ");
        }
        catch (NumberFormatException e) {
            System.out.println("Error: Número inválido");
        }
        catch (StringIndexOutOfBoundsException | NullPointerException e) {
            System.out.println("Error: Campo vazio");
        }
        if (s.localizarVendedor(cpf) == null) { // Garantindo que o não CPF esteja duplicado.
            Vendedor v = new Vendedor(nome, cpf, dia, mes, ano, salario, comissao);
            s.adicionar(v);
        }
        else {
            System.out.println("Erro: CPF duplicado. Vendedor não adicionado.");
        }
    }

    /********************************* 3) CADASTRAR GERENTE *********************************/
    public void cadGerente(Sistema s) {
        s.listarGerentes();

        String nome = this.lerLinha("Digite o nome do gerente: ");
        String cpf = this.lerLinha("Digite o cpf do gerente: ");
        int dia = this.lerInteiro("Digite o dia do nascimento do gerente: ");
        int mes = this.lerInteiro("Digite o mês do nascimento do gerente: ");
        int ano = this.lerInteiro("Digite o ano do nascimento do gerente: ");
        double salario = this.lerDouble("Digite o salário mensal fixo do gerente: ");
        String senha = this.lerLinha("Digite a senha do gerente: ");

        if (s.localizarGerente(cpf) == null) { // Garantindo que o não CPF esteja duplicado.
            Gerente g = new Gerente(nome, cpf, dia, mes, ano, salario, senha);
            s.adicionar(g);
        }
        else {
            System.out.println("Erro: CPF duplicado. Gerente não adicionado.");
        }
    }


    /********************************* 4) CADASTRAR VEÍCULO *********************************/
    public void cadVeiculo(Sistema s) {
        s.listarVeiculos();

        String marca = this.lerLinha("Digite a Marca do veículo: ");
        String modelo = this.lerLinha("Digite o modelo do veículo: ");
        int anoFab = this.lerInteiro("Digite o ano de fabricação do veículo: ");
        int mesFab = this.lerInteiro("Digite o mês de fabricação do veículo: ");
        int anoMod = this.lerInteiro("Digite o ano do modelo do veículo: ");
//        if (anoMod > anoFab) {
//            System.out.println("Error: Incongruência nas datas de fabricação e modelo");
//            return;
//        }
        double valor = this.lerDouble("Digite o valor do veículo: ");
        int tipo = this.lerInteiro("Escolha o tipo do veículo:\n" + 
                        "1) Elétrico\n" + 
                        "2) Combustão\n" + 
                        "3) Híbrido:\n");
        switch (tipo) {
            case 1 -> {
                int autonomiaBat = this.lerInteiro("Digite a autonomia da bateria (em km): ");
                int capacidadeBat = this.lerInteiro("Digite a capacidade da bateria (em kWh): ");
                Eletrico v = new Eletrico(marca, modelo, anoFab, mesFab, anoMod, valor, autonomiaBat, capacidadeBat);
                s.adicionar(v);
            }
            case 2 -> {
                int autonomiaComb = this.lerInteiro("Digite a autonomia do motor (em km): ");
                int capacidadeComb = this.lerInteiro("Digite a capacidade do tanque (em litros): ");
                Combustao v = new Combustao(marca, modelo, anoFab, mesFab, anoMod, valor, autonomiaComb, capacidadeComb);
                s.adicionar(v);
            }
            case 3 -> {
                int autonomiaComb = this.lerInteiro("Digite a autonomia do motor (em km): ");
                int capacidadeComb = this.lerInteiro("Digite a capacidade do tanque (em litros): ");
                int autonomiaBat = this.lerInteiro("Digite a autonomia da bateria (em km): ");
                int capacidadeBat = this.lerInteiro("Digite a capacidade da bateria (em kWh): ");
                Hibrido v = new Hibrido(marca, modelo, anoFab, mesFab, anoMod, valor, autonomiaComb, capacidadeComb, autonomiaBat, capacidadeBat);
                s.adicionar(v);
            }
        }
    }

    /********************************* 5) CADASTRAR VENDA *********************************/
    public void cadVenda(Sistema s) {
        
        // Define o vendedor responsável pela venda
        s.listarVendedores();
        String cpfVend = lerLinha("Digite o CPF do vendedor: ");
        Vendedor vendedor = null;
        for (Vendedor v: s.getVendedores()){
            if (v.getCpf().equals(cpfVend)) {
                vendedor = v;
            }
        }
        if (vendedor == null) {
            System.out.println("Error: CPF inválido");
            return;
        }

        // Define o veículo vendido
        s.listarVeiculos();
        int numVeic = lerInteiro("Escolha um veículo pelo número: ");
        if (numVeic < 1 && numVeic > s.getVeiculos().size() ) {
            System.out.println("Error: Opção de veículo inválida");
            return;
        }
        Veiculo veiculo = s.getVeiculos().get(numVeic-1);

        // Define o cliente que comprou o veículo
        s.listarClientes();
        String cpfCliente = lerLinha("Digite o CPF do cliente: ");
        Cliente cliente = null;
        for (Cliente c: s.getClientes()){
            if (c.getCpf().equals(cpfCliente)) {
                cliente = c;
            }
        }
        if (cliente == null) {
            System.out.println("Error: CPF inválido");
            return;
        }

        // Lê os dados da venda
        double desconto = lerDouble("Digite o desconto (em R$): ");
        if (desconto > veiculo.getValor()) {
            System.out.println("Error: Desconto maior que valor do produto");
            return;
        }
        int dia = lerInteiro("Digite o dia da venda: ");
        int mes = lerInteiro("Digite o mês da venda: ");
        int ano = lerInteiro("Digite o ano da venda: ");
        String chassi = lerLinha("Digite o chassi do veículo: ");
        
        Data data = new Data(dia, mes, ano);
        Venda v = new Venda(veiculo, cliente, desconto, data, chassi);

        // Atribui vendedor à venda
        s.atribuirVendaVendedor(v, vendedor);
    }

    /********************************* 6) RELATÓRIO DE VENDAS MENSAL *********************************/
    public void relatorioMensal(Sistema s) {
        int mes = this.lerInteiro("Digite o mês: ");
        int ano = this.lerInteiro("Digite o ano: ");
        s.relatorio(mes, ano);
    }

    /********************************* 7) RELATÓRIO DE VENDAS ANUAL *********************************/
    public void relatorioAnual(Sistema s) {
        int ano = this.lerInteiro("Digite o ano: ");
        s.relatorio(ano);
    }

    /********************************* 8) RELATÓRIO DE VENDAS DO VENDEDOR *********************************/
    public void relatorioVendedor(Sistema s) {
        s.listarVendedores();
        String cpf = this.lerLinha("Digite o CPF do vendedor: ");
        s.relatorio(cpf);
    }
}