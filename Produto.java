
import java.util.Objects;

public class Produto {
    private int idSequencial;
    private String nome;
    private String ncm;
    private String descDetalhada;
    private String descSimplificada;
    private String codigoExterno;
    private Fabricante fabricante; // Associação obrigatória (RF05)

    public Produto(int idSequencial, String nome, String ncm, String descDetalhada, String descSimplificada, String codigoExterno) {
        this.idSequencial = idSequencial;
        this.nome = nome;
        this.ncm = ncm;
        this.descDetalhada = descDetalhada;
        this.descSimplificada = descSimplificada;
        this.codigoExterno = codigoExterno;
    }

    public boolean validarNCM() {
        return this.ncm != null && this.ncm.matches("\\d{8}");
    }

    public String getDadosCompletos() {
        String nomeFab = (fabricante != null) ? fabricante.getNome() : "Sem Fabricante";
        return "ID: " + idSequencial + " | Produto: " + nome + " | NCM: " + ncm + " | Fab: " + nomeFab;
    }

    // Usado pelo Set na classe Catalogo para impedir produtos duplicados (RF03)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Produto produto = (Produto) o;
        return idSequencial == produto.idSequencial || Objects.equals(codigoExterno, produto.codigoExterno);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idSequencial, codigoExterno);
    }

    // Getters e Setters
    public int getIdSequencial() { return idSequencial; }
    public String getNome() { return nome; }
    public String getNcm() { return ncm; }
    public Fabricante getFabricante() { return fabricante; }
    
    public void setFabricante(Fabricante fabricante) { 
        this.fabricante = fabricante; 
    }
}