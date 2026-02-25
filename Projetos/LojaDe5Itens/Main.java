package LojaDe5Itens;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Cliente cliente = new Cliente("Luiz");
        Scanner scanner = new Scanner(System.in);

        System.out.println("========================================");
        System.out.println("   Bem-vindo à nossa Loja de Eletrônicos! ");
        System.out.println("========================================");
        System.out.println("Olá! Temos ótimas ofertas para você hoje.");
        System.out.println("Por favor, escolha o item que deseja consultar:\n");

        System.out.println("1 - Televisão");
        System.out.println("2 - Rádio");
        System.out.println("3 - Videogame");
        System.out.println("4 - Tablet");
        System.out.println("5 - Celular");
        System.out.println("0 - Sair");

        System.out.print("\nDigite o número da sua opção: ");
        int opcao = -1;
        while (opcao != 0) {
            opcao = scanner.nextInt();
            switch (opcao){
                case 1:
                    Televisao televisao = new Televisao();
                    cliente.adicionarItemAoCarrinho(televisao);
                    break;

                case 2:
                    Radio radio = new Radio();
                    cliente.adicionarItemAoCarrinho(radio);
                    break;

                case 3:
                    Videogame videogame = new Videogame();
                    cliente.adicionarItemAoCarrinho(videogame);
                    break;

                case 4:
                    Tablet tablet = new Tablet();
                    cliente.adicionarItemAoCarrinho(tablet);
                    break;

                case 5:
                    Celular celular = new Celular();
                    cliente.adicionarItemAoCarrinho(celular);
                    break;

                case 0:
                    System.out.println("Os itens contidos no carrinho são: ");
                    for(Faturavel item : cliente.getCarrinhoCliente()){
                        System.out.println(item);
                    }
                    System.out.println("Valor total: " + cliente.valorTotalDosItens(cliente.getCarrinhoCliente()));
                    break;
            }
        }
        scanner.close();
    }
}
