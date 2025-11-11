package model;

public abstract class Produto implements IProduto {
    protected String nome;
    protected int quantidade;
    protected String tipo;

    public Produto(String nome, int quantidade, String tipo) {
        this.nome = nome;
        this.quantidade = quantidade;
        this.tipo = tipo;
    }

    @Override
    public String getNome() { return nome; }

    @Override
    public int getQuantidade() { return quantidade; }

    public String getTipo() { return tipo; }

    @Override
    public abstract String exibirInfo();
}
