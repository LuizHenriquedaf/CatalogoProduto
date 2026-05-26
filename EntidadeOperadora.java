
public abstract class EntidadeOperadora {
    private String nome;
    private String identificador; // CNPJ ou TaxID
    private String logradouro;
    private String numero;
    private String cidade;
    private String pais;

    public EntidadeOperadora(String nome, String identificador, String logradouro, String numero, String cidade, String pais) {
        this.nome = nome;
        this.identificador = identificador;
        this.logradouro = logradouro;
        this.numero = numero;
        this.cidade = cidade;
        this.pais = pais;
    }

    public boolean validarLocalizacao() {
        return this.pais != null && !this.pais.isEmpty() && this.cidade != null && !this.cidade.isEmpty();
    }

    public String getEnderecoCompleto() {
        return this.logradouro + ", " + this.numero + " - " + this.cidade + "/" + this.pais;
    }

    // Getters
    public String getNome() { return nome; }
    public String getIdentificador() { return identificador; }
    public String getLogradouro() { return logradouro; }
    public String getNumero() { return numero; }
    public String getCidade() { return cidade; }
    public String getPais() { return pais; }
}