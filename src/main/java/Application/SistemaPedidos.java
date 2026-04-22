package Application;

import Domain.Model.ItemPedido;
import Domain.Model.Pedido;

import java.util.Scanner;

public class SistemaPedidos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Pedido pedido = new Pedido();
        ItemPedido itemPedido = new ItemPedido();

        while (true) {
            exibirMenu();
            int opcao = lerInt(scanner, "O que deseja fazer?");

            switch (opcao){
                case 1:
                    adicionarProduto(scanner, pedido);
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 0:
                    System.out.println("Encerrando sistema...");
                    return;
                default:
                    System.out.println("Opção inválida.");
            }

        }
    }

    private static void exibirMenu(){
        System.out.println("Bem-vindo ao menu!");
        System.out.println("1- Adicionar produto");
        System.out.println("2- Finalizar pedido");
        System.out.println("3- Visualizar total parcial");
        System.out.println("0- Sair");
    }

    private static void adicionarProduto(Scanner scanner, Pedido pedido){
        System.out.println("Insira o nome do item: ");
        String nome = scanner.nextLine();
        System.out.println("Insira o valor do item: ");
        double preco = scanner.nextDouble();
        pedido.item(nome, preco);
    }

    private static int lerInt (Scanner scanner, String prompt) {
        while (true){
            System.out.println(prompt);
            String linha = scanner.nextLine();
            try{
                return Integer.parseInt(linha.trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }
}
