package br.com.gabriel.inventory;

import br.com.gabriel.inventory.model.Produto;
import br.com.gabriel.inventory.repository.ProdutoDAO;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProdutoDAO dao = new ProdutoDAO();
        int opcao = 0;

        while (opcao != 4) {
            System.out.println("\n=== Gerenciador de Inventário ===");
            System.out.println("1. Novo Produto");
            System.out.println("2. Listar Produtos");
            System.out.println("3. Deletar Produto");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Opção inválida.");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    
                    System.out.print("Preço: ");
                    BigDecimal preco = new BigDecimal(scanner.nextLine());
                    
                    System.out.print("Quantidade: ");
                    int qtd = Integer.parseInt(scanner.nextLine());

                    Produto novoProduto = new Produto(nome, preco, qtd);
                    try {
                        dao.salvar(novoProduto);
                    } catch (Exception e) {
                        System.out.println("Erro ao salvar: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.println("\n--- Lista de Produtos ---");
                    try {
                        List<Produto> lista = dao.listarTodos();
                        if (lista.isEmpty()) {
                            System.out.println("Nenhum produto cadastrado.");
                        } else {
                            lista.forEach(System.out::println);
                        }
                    } catch (Exception e) {
                        System.out.println("Erro ao listar: " + e.getMessage());
                    }
                    break;

                case 3:
                    System.out.print("ID do produto a deletar: ");
                    try {
                        Long idDel = Long.parseLong(scanner.nextLine());
                        dao.deletar(idDel);
                    } catch (NumberFormatException e) {
                         System.out.println("ID inválido.");
                    } catch (Exception e) {
                        System.out.println("Erro ao deletar: " + e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }
}
