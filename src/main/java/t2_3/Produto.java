package t2_3;

public class Produto {
    private int id;
    private String descricao;
    private float preco;

    // Construtor padrão (importante para o Java não reclamar)
    public Produto() {
        this.id = -1;
        this.descricao = "";
        this.preco = 0.0f;
    }

    // Construtor que o seu Main.java está usando
    public Produto(String descricao, float preco) {
        this.descricao = descricao;
        this.preco = preco;
    }

    // Getters e Setters (Necessários para o DAO acessar os dados)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public float getPreco() { return preco; }
    public void setPreco(float preco) { this.preco = preco; }
}