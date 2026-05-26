
public class Usuario {
    private int id;
    private String nome;
    private String cargo;

    public Usuario(int id, String nome, String cargo) {
        this.id = id;
        this.nome = nome;
        this.cargo = cargo;
    }

    public String getNome() { return nome; }
    public String getCargo() { return cargo; }
}