package CadastroDeUsuario;

import java.util.Scanner;

public class CadastroUsuario {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o nome: ");
        String nome = scanner.nextLine();

        System.out.print("Digite a idade: ");
        int idade = scanner.nextInt();

        try{
            cadastrarUsuario(nome, idade);
        }catch (IdadeInvalidaException e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Processo de cadastro finalizado");
        }
        scanner.close();
    }

    public static void cadastrarUsuario(String nome, int idade) throws IdadeInvalidaException{
        if(idade < 18){
            throw new IdadeInvalidaException("idade invalida");
        }
        System.out.println("Usuario " + nome + " cadastrado com sucesso");
    }
}
