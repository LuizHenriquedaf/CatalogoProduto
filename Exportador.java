

public class Exportador extends EntidadeOperadora {

    public Exportador(String nome, String identificador, String logradouro, String numero, String cidade, String pais) {
        super(nome, identificador, logradouro, numero, cidade, pais);
    }

    public void emitirDocumentacao() {
        System.out.println("Emitindo documentação de exportação para: " + getNome());
    }
}