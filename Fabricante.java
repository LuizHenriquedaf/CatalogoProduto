

public class Fabricante extends EntidadeOperadora {

    public Fabricante(String nome, String identificador, String logradouro, String numero, String cidade, String pais) {
        super(nome, identificador, logradouro, numero, cidade, pais);
    }

    public void vincularProduto() {
        System.out.println("Vinculando o fabricante " + getNome() + " ao produto...");
    }
}