package app;

import model.Item;
import observer.LoggerObserver;
import repository.Persistencia;
import repository.PersistenciaFactory;
import service.ServicoMedicamento;
import service.Gerenciavel;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String caminho = "src/data/medicamentos.txt";
            Persistencia p = PersistenciaFactory.criarArquivo(caminho);
            ServicoMedicamento serv = new ServicoMedicamento(p);
            serv.addObserver(new LoggerObserver());

            int opcao = -1;
            while (opcao != 0) {
                System.out.println("\n=== Sistema de Farmácia ===");
                System.out.println("1. Cadastrar medicamento");
                System.out.println("2. Editar medicamento");
                System.out.println("3. Excluir medicamento");
                System.out.println("4. Listar medicamentos");
                System.out.println("5. Pesquisar medicamento");
                System.out.println("0. Sair");
                System.out.print("Escolha: ");

                String linha = sc.nextLine();
                try {
                    opcao = Integer.parseInt(linha);
                } catch (NumberFormatException e) {
                    System.out.println("Opção inválida.");
                    continue;
                }

                try {
                    switch (opcao) {
                        case 1 -> { // cadastrar
                            System.out.print("Nome: ");
                            String nome = sc.nextLine();
                            System.out.print("Quantidade: ");
                            int qtd = Integer.parseInt(sc.nextLine());
                            System.out.print("Tipo: ");
                            String tipo = sc.nextLine();
                            serv.adicionar(new Item(nome, qtd, tipo));
                            System.out.println("Medicamento cadastrado/atualizado.");
                        }
                        case 2 -> { // editar
                            System.out.print("Nome do medicamento a editar: ");
                            String antigo = sc.nextLine();
                            System.out.print("Novo nome: ");
                            String novoNome = sc.nextLine();
                            System.out.print("Nova quantidade: ");
                            int novaQtd = Integer.parseInt(sc.nextLine());
                            System.out.print("Novo tipo: ");
                            String novoTipo = sc.nextLine();
                            serv.editar(antigo, new Item(novoNome, novaQtd, novoTipo));
                            System.out.println("Medicamento editado.");
                        }
                        case 3 -> { // excluir
                            System.out.print("Nome do medicamento a excluir: ");
                            String nomeRem = sc.nextLine();
                            serv.remover(nomeRem);
                            System.out.println("Medicamento removido.");
                        }
                        case 4 -> { // listar
                            List<Item> itens = serv.listarTodos();
                            if (itens.isEmpty()) {
                                System.out.println("Nenhum medicamento cadastrado.");
                            } else {
                                System.out.println("--- Lista de medicamentos ---");
                                for (Item it : itens) {
                                    System.out.println(it.exibirInfo());
                                }
                            }
                        }
                        case 5 -> { // pesquisar
                            System.out.print("Nome para pesquisar: ");
                            String termo = sc.nextLine();
                            List<Item> itens = serv.listarTodos();
                            boolean found = false;
                            for (Item it : itens) {
                                if (it.getNome().toLowerCase().contains(termo.toLowerCase())) {
                                    System.out.println(it.exibirInfo());
                                    found = true;
                                }
                            }
                            if (!found) System.out.println("Nenhum medicamento encontrado.");
                        }
                        case 0 -> System.out.println("Encerrando...");
                        default -> System.out.println("Opção inválida.");
                    }
                } catch (Exception e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
