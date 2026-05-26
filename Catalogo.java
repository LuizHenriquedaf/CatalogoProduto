// Arquivo: Catalogo.java
import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.List;

public class Catalogo {
    private int id;
    private String nomeCatalogo;
    private Set<Produto> listaProdutos; // HashSet impede duplicatas nativamente
    private List<RegistroLog> historicoLogs;

    public Catalogo(int id, String nomeCatalogo) {
        this.id = id;
        this.nomeCatalogo = nomeCatalogo;
        this.listaProdutos = new HashSet<>();
        this.historicoLogs = new ArrayList<>();
    }

    public boolean adicionarProduto(Produto produto, Usuario usuario) {
        // Validação: Produto precisa ter fabricante (RF05)
        if (produto.getFabricante() == null) {
            registrarMonitoramento("ERRO - VALIDAÇÃO", "Tentativa de adicionar produto '" + produto.getNome() + "' sem fabricante.", usuario);
            return false;
        }

        // Tenta adicionar ao Set (retorna false se já existir)
        boolean adicionou = listaProdutos.add(produto);
        
        if (adicionou) {
            registrarMonitoramento("INSERÇÃO", "Produto '" + produto.getNome() + "' inserido no catálogo.", usuario);
        } else {
            registrarMonitoramento("ERRO - DUPLICIDADE", "Tentativa de inserir produto duplicado (Mesmo ID ou Código Externo): '" + produto.getNome() + "'.", usuario);
        }
        
        return adicionou;
    }

    private void registrarMonitoramento(String acao, String detalhes, Usuario usuario) {
        RegistroLog novoLog = new RegistroLog(acao, detalhes, usuario);
        historicoLogs.add(novoLog);
        novoLog.exibirLog(); // Exibe o log imediatamente na tela para feedback em tempo real
    }
    
    public void exibirProdutos() {
        System.out.println("\n--- PRODUTOS ATUAIS NO " + nomeCatalogo.toUpperCase() + " ---");
        if (listaProdutos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado ainda.");
        } else {
            for (Produto p : listaProdutos) {
                System.out.println(p.getDadosCompletos());
            }
        }
    }

    public void exibirHistoricoCompleto() {
        System.out.println("\n--- TRILHA DE MONITORAMENTO (LOGS DO SISTEMA) ---");
        if (historicoLogs.isEmpty()) {
            System.out.println("Nenhum log registrado ainda.");
        } else {
            for (RegistroLog log : historicoLogs) {
                log.exibirLog();
            }
        }
    }
}