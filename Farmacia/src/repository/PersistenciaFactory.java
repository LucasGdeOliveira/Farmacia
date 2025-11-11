package repository;

public class PersistenciaFactory {
    public static Persistencia criarArquivo(String caminho) {

        return new PersistenciaArquivo(caminho);
    }
}
