package model;

public class Item extends Produto {

    public Item(String nome, int quantidade, String tipo) {
        super(nome, quantidade, tipo);
    }

    @Override
    public String exibirInfo() {
        return String.format("%s; %d; %s", nome, quantidade, tipo);
    }
}
