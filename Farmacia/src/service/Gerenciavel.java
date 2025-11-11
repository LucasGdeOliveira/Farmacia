package service;

import model.Item;
import java.util.List;

public interface Gerenciavel {
    List<Item> listarTodos();
    void adicionar(Item item) throws Exception;
    void editar(String nomeExistente, Item itemAtualizado) throws Exception;
    void remover(String nome) throws Exception;
}
