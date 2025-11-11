package observer;

import observer.EstoqueObserver;
import model.Item;
import java.util.List;

public class LoggerObserver implements EstoqueObserver {
    @Override
    public void estoqueAtualizado(List<Item> itens) {
        System.out.println("[Observer] Estoque atualizado. Total: " + itens.size());
    }
}
