// Arquivo: Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Inicialização do Catálogo Principal
        Catalogo meuCatalogo = new Catalogo(101, "Catálogo Principal de Importações");

        System.out.println("====== SISTEMA DE IMPORTAÇÃO INTERATIVO ======");
        
        // 1. CONSUMO DE DADOS DO USUÁRIO OPERADOR
        System.out.print("Informe o seu nome (Operador): ");
        String nomeUsuario = scanner.nextLine();
        
        String cargoUsuario = "";
        while (true) {
            System.out.print("Informe seu cargo (Analista ou Gerente): ");
            cargoUsuario = scanner.nextLine();
            if (cargoUsuario.equalsIgnoreCase("Analista") || cargoUsuario.equalsIgnoreCase("Gerente")) {
                break;
            }
            System.out.println("[ERRO DE PADRÃO] Cargo inválido. Digite exatamente 'Analista' ou 'Gerente'.");
        }
        
        Usuario usuarioSessao = new Usuario(1, nomeUsuario, cargoUsuario);
        System.out.println("\nSessão iniciada com sucesso para " + usuarioSessao.getNome() + "!");

        int opcao = 0;
        do {
            System.out.println("\n-------------------------------------------");
            System.out.println("MENU PRINCIPAL - SELECIONE UMA OPÇÃO:");
            System.out.println("1 - Cadastrar Novo Produto no Catálogo");
            System.out.println("2 - Visualizar Produtos Cadastrados");
            System.out.println("3 - Visualizar Histórico de Monitoramento (Logs)");
            System.out.println("4 - Sair do Sistema");
            System.out.print("Escolha: ");
            
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = 0; 
            }

            switch (opcao) {
                case 1:
                    System.out.println("\n--- ETAPA 1: CADASTRO DO FABRICANTE ---");
                    
                    // NOVA VALIDAÇÃO: Limite de até 50 caracteres e não vazio
                    String nomeFab = "";
                    while (true) {
                        System.out.print("Nome do Fabricante (Máximo 50 caracteres): ");
                        nomeFab = scanner.nextLine().trim();
                        
                        if (nomeFab.isEmpty()) {
                            System.out.println("[ERRO DE PADRÃO] O nome do fabricante não pode ficar em branco.");
                        } else if (nomeFab.length() > 50) {
                            System.out.println("[ERRO DE PADRÃO] O nome excedeu o limite! Ele possui " + nomeFab.length() + " caracteres. O máximo permitido é 50.");
                        } else {
                            break; // Nome válido! Sai do laço.
                        }
                    }
                    
                    // Validação do Padrão do CNPJ (Obrigatório 14 números)
                    String cnpjFab = "";
                    while (true) {
                        System.out.print("CNPJ do Fabricante (Apenas 14 números): ");
                        cnpjFab = scanner.nextLine();
                        if (cnpjFab.matches("\\d{14}")) {
                            break;
                        }
                        System.out.println("[ERRO DE PADRÃO] O CNPJ deve conter exatamente 14 caracteres numéricos.");
                    }
                    
                    System.out.print("País de Origem: ");
                    String paisFab = scanner.nextLine();
                    
                    Fabricante fabricanteValido = new Fabricante(nomeFab, cnpjFab, "Logradouro Padrão", "S/N", "Cidade Padrão", paisFab);

                    System.out.println("\n--- ETAPA 2: CADASTRO DO PRODUTO ---");
                    
                    // Validação do ID Sequencial (Obrigatório ser número maior que zero)
                    int idSeq = 0;
                    while (true) {
                        System.out.print("Código Sequencial do Produto (ID numérico): ");
                        try {
                            idSeq = Integer.parseInt(scanner.nextLine());
                            if (idSeq > 0) break;
                        } catch (NumberFormatException e) {}
                        System.out.println("[ERRO DE PADRÃO] ID inválido. Deve ser um número inteiro maior que 0.");
                    }

                    System.out.print("Nome Comercial do Produto: ");
                    String nomeProd = scanner.nextLine();

                    // Validação do Padrão do NCM (Obrigatório 8 números aduaneiros)
                    String ncmProd = "";
                    while (true) {
                        System.out.print("Código NCM (Exatamente 8 números): ");
                        ncmProd = scanner.nextLine();
                        if (ncmProd.matches("\\d{8}")) {
                            break;
                        }
                        System.out.println("[ERRO DE PADRÃO] O NCM aduaneiro precisa ter obrigatoriamente 8 dígitos numéricos.");
                    }

                    System.out.print("Código Externo (SKU/Ref): ");
                    String codExt = scanner.nextLine();

                    Produto novoProduto = new Produto(idSeq, nomeProd, ncmProd, "Detalhada", "Simplificada", codExt);

                    // Teste do RF05
                    System.out.print("Deseja vincular este produto ao fabricante " + nomeFab + "? (S/N): ");
                    String vincular = scanner.nextLine();
                    
                    if (vincular.equalsIgnoreCase("S")) {
                        novoProduto.setFabricante(fabricanteValido);
                    }

                    System.out.println("\n>> Executando validação de regras de negócio...");
                    meuCatalogo.adicionarProduto(novoProduto, usuarioSessao);
                    break;

                case 2:
                    meuCatalogo.exibirProdutos();
                    break;

                case 3:
                    meuCatalogo.exibirHistoricoCompleto();
                    break;

                case 4:
                    System.out.println("\nEncerrando o sistema com segurança. Até logo!");
                    break;

                default:
                    System.out.println("[ALERTA] Opção inválida. Digite um número de 1 a 4.");
                    break;
            }
        } while (opcao != 4);
        
        scanner.close();
    }
}