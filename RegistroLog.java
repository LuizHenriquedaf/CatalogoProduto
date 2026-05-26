
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RegistroLog {
    private LocalDateTime dataHora;
    private String acao;
    private String detalhes;
    private Usuario usuario;

    public RegistroLog(String acao, String detalhes, Usuario usuario) {
        this.dataHora = LocalDateTime.now();
        this.acao = acao;
        this.detalhes = detalhes;
        this.usuario = usuario;
    }

    public void exibirLog() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("[" + dataHora.format(formato) + "] " + 
                           "USUÁRIO: " + usuario.getNome() + " (" + usuario.getCargo() + ") | " + 
                           "AÇÃO: " + acao + " | DETALHES: " + detalhes);
    }
}