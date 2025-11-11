package repository;

import model.Item;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class PersistenciaArquivo implements Persistencia {
    private final String caminho;

    public PersistenciaArquivo(String caminho) {
        this.caminho = caminho;
    }

    @Override
    public void salvarTodos(List<Item> itens) throws Exception {
        File f = new File(caminho);
        File parent = f.getParentFile();
        if (parent != null && !parent.exists()) parent.mkdirs();
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminho))) {
            for (Item it : itens) {
                // formato: nome;quantidade;tipo
                bw.write(String.format("%s;%d;%s", it.getNome(), it.getQuantidade(), it.getTipo()));
                bw.newLine();
            }
        }
    }

    @Override
    public List<Item> lerTodos() throws Exception {
        List<Item> itens = new ArrayList<>();
        File f = new File(caminho);
        if (!f.exists()) return itens;
        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] dados = line.split(";");
                if (dados.length >= 2) {
                    String nome = dados[0];
                    int quantidade = 0;
                    try { quantidade = Integer.parseInt(dados[1]); } catch (NumberFormatException e) { quantidade = 0; }
                    String tipo = (dados.length >= 3) ? dados[2] : "desconhecido";
                    itens.add(new Item(nome, quantidade, tipo));
                }
            }
        }
        return itens;
    }
}
