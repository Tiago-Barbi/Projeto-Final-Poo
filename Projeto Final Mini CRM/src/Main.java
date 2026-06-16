import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CRMService crmService = new CRMService();
        Scanner scanner = new Scanner(System.in);
        int opcao = -1;

        System.out.println("=========================================");
        System.out.println("       BEM-VINDO AO SISTEMA MINI CRM     ");
        System.out.println("=========================================");

        while (opcao != 0) {
            System.out.println("\n--- MENU DE OPÇÕES ---");
            System.out.println("1. Cadastrar Novo Lead/Cliente");
            System.out.println("2. Listar Clientes (Ativos e Excluídos)");
            System.out.println("3. Atualizar Etapa do Funil (Status)");
            System.out.println("4. Remover Cliente / Lead (Com Motivo)");
            System.out.println("0. Sair do Sistema");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.println("\n[ NOVO CADASTRO ]");
                    int id = crmService.gerarProximoId();
                    System.out.print("Nome do Cliente: ");
                    String nome = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();

                    System.out.println("Escolha a Etapa Inicial:");
                    System.out.println("1- Prospecção | 2- Contato | 3- Proposta | 4- Fechado");
                    System.out.print("Opção de etapa: ");
                    String etapaInput = scanner.nextLine();
                    String etapa = switch (etapaInput) {
                        case "2" -> "Contato";
                        case "3" -> "Proposta";
                        case "4" -> "Fechado";
                        default -> "Prospecção";
                    };

                    crmService.cadastrar(new Cliente(id, nome, email, telefone, etapa));
                    break;

                case 2:
                    // MODIFICADO: Listagem dividida em duas categorias distintas
                    System.out.println("\n=======================================================");
                    System.out.println("            [ CLIENTES ATIVOS NO FUNIL ]               ");
                    System.out.println("=======================================================");
                    List<Cliente> todasAsLinhas = crmService.listarTodos();

                    int ativos = 0;
                    for (Cliente c : todasAsLinhas) {
                        if (c.isAtivo()) {
                            System.out.println(c);
                            ativos++;
                        }
                    }
                    if (ativos == 0) System.out.println("Nenhum cliente ativo encontrado.");

                    System.out.println("\n=======================================================");
                    System.out.println("               [ HISTÓRICO DE EXCLUÍDOS ]              ");
                    System.out.println("=======================================================");
                    int excluidos = 0;
                    for (Cliente c : todasAsLinhas) {
                        if (!c.isAtivo()) {
                            System.out.println(c);
                            excluidos++;
                        }
                    }
                    if (excluidos == 0) System.out.println("Nenhum cliente excluído registrado.");
                    System.out.println("=======================================================");
                    break;

                case 3:
                    System.out.println("\n[ AVANÇAR ETAPA DO FUNIL ]");
                    System.out.print("Digite o ID do cliente: ");
                    int idBy = Integer.parseInt(scanner.nextLine());
                    System.out.println("Nova Etapa: 1- Prospecção | 2- Contato | 3- Proposta | 4- Fechado");
                    System.out.print("Escolha o novo status: ");
                    String statusIn = scanner.nextLine();
                    String novoStatus = switch (statusIn) {
                        case "1" -> "Prospecção";
                        case "2" -> "Contato";
                        case "3" -> "Proposta";
                        case "4" -> "Fechado";
                        default -> null;
                    };

                    if (novoStatus != null && crmService.atualizarEtapa(idBy, novoStatus)) {
                        System.out.println("▶ Status alterado com sucesso!");
                    } else {
                        System.out.println("⚠ Cliente ativo não encontrado ou opção inválida.");
                    }
                    break;

                case 4:
                    // MODIFICADO: Captura o motivo e repassa para a lógica de Soft Delete
                    System.out.println("\n[ REMOVER CLIENTE DO CRM ]");
                    System.out.print("Digite o ID do cliente que deseja excluir: ");
                    int idExcluir = Integer.parseInt(scanner.nextLine());

                    System.out.print("Digite o motivo da exclusão/perda do lead: ");
                    String motivo = scanner.nextLine();

                    if (motivo.trim().isEmpty()) {
                        motivo = "Motivo não informado";
                    }

                    if (crmService.excluirComMotivo(idExcluir, motivo)) {
                        System.out.println("▶ Cliente movido para a lista de excluídos com sucesso.");
                    } else {
                        System.out.println("⚠ Cliente ativo com esse ID não foi localizado.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando o CRM. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }
        }
        scanner.close();
    }
}