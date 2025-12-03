package br.edu.ifes.poo.concessionaria;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Entrada io = new Entrada();
        Sistema s = new Sistema();
        
        // Carregar dados salvos
        s.carregarDados();

        int op = io.menu();

        while (op != 0) {
            try {
                switch(op) {
                    case 1:
                        io.cadCliente(s); break;
                    case 2:
                        io.cadVendedor(s); break;
                    case 3: 
                        io.cadGerente(s); break;
                    case 4:
                        io.cadVeiculo(s); break;
                    case 5:
                        io.cadVenda(s); break;
                    case 6:
                        io.relatorioMensal(s); break;
                    case 7:
                        io.relatorioAnual(s); break;
                    case 8:
                        io.relatorioVendedor(s); break;
                    case 0:
                        break;
                    default:
                        System.out.println("Opção inválida.");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Erro ao executar operação: " + e.getMessage());
                System.out.println("O sistema continuará funcionando normalmente.");
            }

            op = io.menu();
        }
        
        // Salvar dados ao sair
        s.salvarDados();
    }
}