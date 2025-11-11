package repository;

import model.Item;
import java.util.List;

// o que é: uma interface que define "o que" precisa ser feito para salvar e ler itens.
// o que faz: declara salvarTodos(list<item>) e lerTodos() - sem dizer como.
// porque isso importa: qualquer forma de salvar (arquivo,memória,banco) precisa seguir esse contrato; o resto do sistema usa essa interface sem se importar com a implementação.


public interface Persistencia {
    void salvarTodos(List<Item> itens) throws Exception;
    List<Item> lerTodos() throws Exception;
}
