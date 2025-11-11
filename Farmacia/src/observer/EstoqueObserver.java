package observer;

import model.Item;
import java.util.List;

public interface EstoqueObserver {
    void estoqueAtualizado(List<Item> itens);
}
