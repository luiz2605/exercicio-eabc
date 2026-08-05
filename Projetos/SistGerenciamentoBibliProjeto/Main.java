package SistGerenciamentoBibliProjeto;

import SistGerenciamentoBibliProjeto.Exceptions.LivroJaExistenteException;
import SistGerenciamentoBibliProjeto.Exceptions.UsuarioJaExistenteException;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BibliotecaService bibliotecaService = new BibliotecaService();
        List<Livro> acervo = bibliotecaService.carregarDoArquivo("livros.dat");
        List<Usuarios> listaUsuarios = bibliotecaService.carregarDoArquivo("usuarios.dat");

        Biblioteca biblioteca = new Biblioteca(acervo, listaUsuarios, bibliotecaService ); // Altere conforme o seu construtor
        int opcao = 0;

        do {
            System.out.println("\n========== MENU BIBLIOTECA ==========");
            System.out.println("1 - Cadastrar livro");
            System.out.println("2 - Cadastrar Usuário");
            System.out.println("3 - Listar livro");
            System.out.println("4 - Listar usuário");
            System.out.println("5 - Buscar livro pelo autor");
            System.out.println("6 - Ordenar livro por ano");
            System.out.println("7 - Mostrar livros emprestados (livro x usuário)");
            System.out.println("8 - Emprestar livro");
            System.out.println("9 - Devolver livro");
            System.out.println("10 - Sair do sistema");
            System.out.println("=====================================");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer do teclado

            System.out.println(); // Quebra de linha visual

            switch (opcao) {
                case 1:
                    System.out.println("--- Cadastrar Livro ---");

                    try{
                        System.out.print("Digite o título do livro: ");
                        String titulo = scanner.nextLine();

                        System.out.print("Digite o autor do livro: ");
                        String autor = scanner.nextLine();

                        System.out.print("Digite o ano de publicação: ");
                        int ano = scanner.nextInt();
                        scanner.nextLine(); // Limpa o buffer do teclado

                        Livro novoLivro = new Livro(titulo, autor, ano, false);
                        biblioteca.cadastrarLivro(novoLivro);
                        System.out.println("Livro cadastrado e salvo com sucesso!");
                    }
                    catch (LivroJaExistenteException e) {
                        System.err.println(e.getMessage());
                    }
                    catch (InputMismatchException e) {
                        // Trata erro caso o usuário digite texto no campo de ano (número)
                        System.err.println("Erro: O ano deve ser um número inteiro válido.");
                        scanner.nextLine(); // Limpa o buffer
                    }

                    break;

                case 2:
                    try{
                        System.out.println("--- Cadastrar Usuário ---");
                        System.out.print("Digite o nome de usuario: ");
                        String nome = scanner.nextLine();

                        System.out.print("Digite o login do usuario: ");
                        String login = scanner.nextLine();

                        System.out.print("Digite a senha: ");
                        String senha = scanner.nextLine();

                        Usuarios novoUsuario = new Usuarios(nome, login, senha);
                        biblioteca.cadastrarUsuario(novoUsuario);
                        System.out.println("Usuario cadastrado e salvo com sucesso!");
                    }
                    catch (UsuarioJaExistenteException | IllegalArgumentException e){
                        System.err.println(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("--- Lista de Livros ---");
                    biblioteca.listarLivros().stream().forEach(l ->
                            System.out.println("Título: " + l.getTitulo() + " | Autor: " + l.getAutor() + " | Ano: " + l.getAnoPublicacao())
                    );
                    break;

                case 4:
                    System.out.println("--- Lista de Usuários ---");
                    biblioteca.listarUsuarios().stream().forEach(u ->
                            System.out.println("Nome: " + u.getNome())
                    );
                    break;

                case 5:
                    System.out.println("--- Buscar Livro por Autor ---");
                    System.out.println("Digite o nome do autor que esta procurando");
                    String autor = scanner.nextLine();

                    List<Livro> livrosDoAutor = biblioteca.listarPorAutor().stream()
                                    .filter(l-> l.getAutor().equalsIgnoreCase(autor))
                                    .toList();

                    if(livrosDoAutor.isEmpty()){
                        System.out.println("Nenhum livro encontrado para o autor: " + autor);
                    } else {
                        System.out.println("\nLivros encontrados:");
                        livrosDoAutor.stream().forEach(l-> System.out.println("Titulo: " + l.getTitulo()));
                    }
                    break;

                case 6:
                    System.out.println("--- Livros Ordenados por Ano ---");
                    biblioteca.listarPorAnoPublicacao().stream()
                            .forEach(l -> System.out.println("Livro: " +  l.getTitulo() + " | Ano: " + l.getAnoPublicacao())
                            );
                    break;

                case 7:
                    System.out.println("--- Livros Emprestados ---");
                    biblioteca.livrosEmprestados();
                    break;

                case 8:
                    System.out.println("--- Emprestar Livro ---");
                    System.out.println("Digite o nome do livro: ");
                    Scanner sc = new Scanner(System.in);
                    String nomeLivroEmprestado = sc.nextLine();

                    Livro livroEmprestado = new Livro(nomeLivroEmprestado);
                    biblioteca.emprestimoDeLivro(livroEmprestado.getTitulo());
                    break;

                case 9:
                    System.out.println("--- Devolver Livro ---");
                    System.out.println("Digite o nome do livro: ");
                    sc = new Scanner(System.in);
                    String nomeLivroDevolvido = sc.nextLine();

                    Livro livroDevolvido = new Livro(nomeLivroDevolvido);
                    biblioteca.devolveDeLivro(livroDevolvido.getTitulo());
                    break;

                case 10:
                    System.out.println("Saindo do sistema... Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }

        } while (opcao != 10);

        scanner.close();
    }


}
