package SistGerenciamentoBibliProjeto;

import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BibliotecaService {


    public void mostrarLivrosEmprestados(Biblioteca biblioteca) {
        System.out.println("Livros Emprestados: ");
        biblioteca.getLivros().stream()
                .filter(Livro::getEmprestado)
                .forEach(livro -> System.out.println(livro.getTitulo()));
    }

    public List<Livro> listarLivros(Biblioteca biblioteca) {
        return biblioteca.getLivros().stream()
                .toList();
    }

    public List<Livro> listarPorTitulo(Biblioteca biblioteca){
        return biblioteca.getLivros().stream()
                .sorted(Comparator.comparing(Livro::getTitulo, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public List<Livro> listarPorAutor(Biblioteca biblioteca){
        return biblioteca.getLivros().stream()
                .sorted(Comparator.comparing(Livro::getAutor, String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    public List<Livro> listarPorAno(Biblioteca biblioteca){
        return biblioteca.getLivros().stream()
                .sorted(Comparator.comparingInt(Livro::getAnoPublicacao))
                .toList();
    }

    public <T> void salvarEmArquivo(List<T> lista, String caminhoArquivo){

        // OBS p/ esse "try"
        // Isso é um "try-with-resources", nele os arquivos sao abertos e fechados assim que
        // o try acabada, diferentemente do try convencional que terial que ser fechados
        // manualmente.

        try(FileOutputStream fos = new FileOutputStream(caminhoArquivo);
            ObjectOutputStream oos = new ObjectOutputStream(fos)) {

            oos.writeObject(lista);
            System.out.println("Dados salvos com sucesso em: " + caminhoArquivo);
        }
        catch (IOException e){
            System.err.println("Erro ao salvar no arquivo: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public <T> List<T> carregarDoArquivo(String caminhoArquivo){

        try(FileInputStream fis = new FileInputStream(caminhoArquivo);
            ObjectInputStream ois = new ObjectInputStream(fis)){

            return (List<T>) ois.readObject();
        }
        catch (IOException | ClassNotFoundException e){
            System.out.println("Arquivo " + caminhoArquivo + " nao encontrado ou vazio. Criando nova lista");
            return new ArrayList<>();
        }
    }
}
