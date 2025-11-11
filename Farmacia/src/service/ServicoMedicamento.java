package service;

import model.Item;
import observer.EstoqueObserver;
import repository.Persistencia;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Recebe uma Persistencia no construtor (isso é Dependency Injection) e carrega os itens salvos.
// centraliza regras(por exemplo, como tratar duplicatas) e delega persistência e interface a outras camadas.

public class ServicoMedicamento implements Gerenciavel {
    private final Persistencia persistencia;
    private final List<Item> cache = new ArrayList<>();
    private final List<EstoqueObserver> observers = new ArrayList<>();

    public ServicoMedicamento(Persistencia persistencia) throws Exception {
        this.persistencia = persistencia;
        List<Item> inic = persistencia.lerTodos();
        if (inic != null) cache.addAll(inic);
    }

    public void addObserver(EstoqueObserver o) { observers.add(o); }
    public void removeObserver(EstoqueObserver o) { observers.remove(o); }
    private void notifyObservers() {
        List<Item> snapshot = Collections.unmodifiableList(new ArrayList<>(cache));
        for (EstoqueObserver o : observers) {
            try { o.estoqueAtualizado(snapshot); } catch (Exception e) { e.printStackTrace(); }
        }
    }

    @Override
    public List<Item> listarTodos() { return Collections.unmodifiableList(cache); }

    @Override
    public void adicionar(Item item) throws Exception {
        // se já existir pelo nome (case-insensitive), soma quantidade
        for (Item it : cache) {
            if (it.getNome().equalsIgnoreCase(item.getNome())) {
                int novaQtd = it.getQuantidade() + item.getQuantidade();
                Item atualizado = new Item(it.getNome(), novaQtd, item.getTipo() != null ? item.getTipo() : it.getTipo());
                int idx = cache.indexOf(it);
                cache.set(idx, atualizado);
                persistencia.salvarTodos(cache);
                notifyObservers();
                return;
            }
        }
        cache.add(item);
        persistencia.salvarTodos(cache);
        notifyObservers();
    }

    @Override
    public void editar(String nomeExistente, Item itemAtualizado) throws Exception {
        for (int i = 0; i < cache.size(); i++) {
            Item it = cache.get(i);
            if (it.getNome().equalsIgnoreCase(nomeExistente)) {
                // substituir por novo item (mantém posição)
                Item novo = new Item(itemAtualizado.getNome(), itemAtualizado.getQuantidade(), itemAtualizado.getTipo());
                cache.set(i, novo);
                persistencia.salvarTodos(cache);
                notifyObservers();
                return;
            }
        }
        throw new IllegalArgumentException("Item não encontrado: " + nomeExistente);
    }

    @Override
    public void remover(String nome) throws Exception {
        boolean removed = cache.removeIf(i -> i.getNome().equalsIgnoreCase(nome));
        if (removed) {
            persistencia.salvarTodos(cache);
            notifyObservers();
        } else {
            throw new IllegalArgumentException("Item não encontrado: " + nome);
        }
    }
}
