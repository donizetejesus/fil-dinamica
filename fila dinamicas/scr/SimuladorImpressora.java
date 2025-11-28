import java.util.Scanner;

public class SimuladorImpressora {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FilaImpressao fila = new FilaImpressao();
        int opcao;

        System.out.println("----------------------------------------------");
        System.out.println("🖨️ Simulador de Fila de Impressão");
        System.out.println("----------------------------------------------");

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Adicionar Documento à Fila");
            System.out.println("2. Processar (Imprimir) Próximo Documento");
            System.out.println("3. Cancelar Documento Específico");
            System.out.println("4. Mostrar Documentos na Fila");
            System.out.println("5. Calcular Total de Páginas");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");

            if (scanner.hasNextInt()) {
                opcao = scanner.nextInt();
                scanner.nextLine(); 
            } else {
                System.out.println("Opção inválida. Por favor, digite um número.");
                scanner.nextLine();
                opcao = 0;
            }

            try {
                switch (opcao) {
                    case 1:
                        System.out.print("Nome do documento: ");
                        String nome = scanner.nextLine();
                        int paginas = -1;
                        while (paginas <= 0) {
                            System.out.print("Número de páginas: ");
                            if (scanner.hasNextInt()) {
                                paginas = scanner.nextInt();
                                scanner.nextLine();
                                if (paginas <= 0) {
                                    System.out.println("O número de páginas deve ser positivo.");
                                }
                            } else {
                                System.out.println("Entrada inválida. Digite um número inteiro.");
                                scanner.nextLine();
                            }
                        }
                        Documento novoDoc = new Documento(nome, paginas);
                        fila.enfileirar(novoDoc);
                        System.out.println("Documento adicionado à fila: " + novoDoc);
                        break;

                    case 2:
                        Documento docImpresso = fila.desenfileirar();
                        System.out.println("\n Imprimindo (Processando): **" + docImpresso + "**");
                        break;

                    case 3:
                        System.out.print("Digite o nome exato do documento para cancelar: ");
                        String nomeCancelar = scanner.nextLine();
                        if (fila.cancelarDocumento(nomeCancelar)) {
                            System.out.println(" Documento '" + nomeCancelar + "' cancelado com sucesso!");
                        } else {
                            System.out.println(" Documento '" + nomeCancelar + "' não encontrado na fila.");
                        }
                        break;

                    case 4:
                        fila.mostrarFila();
                        break;

                    case 5:
                        int total = fila.calcularTotalPaginas();
                        System.out.println("\n Total de páginas pendentes na fila: **" + total + "**");
                        break;

                    case 6:
                        System.out.println("\nDesligando Simulador de Impressora. Adeus!");
                        break;

                    default:
                        if(opcao != 0) {
                            System.out.println("\n Opção desconhecida. Tente novamente.");
                        }
                        break;
                }
            } catch (RuntimeException e) {
               
                System.err.println("\n❌ ERRO: " + e.getMessage());
            }

        } while (opcao != 6);

        scanner.close();
    }
}