package SistGerenciamentoBibliProjeto;

import SistGerenciamentoBibliProjeto.Exceptions.LivroIndisponivelException;
import SistGerenciamentoBibliProjeto.Exceptions.LivroJaExistenteException;
import SistGerenciamentoBibliProjeto.Exceptions.*;

import java.util.Arrays;
import java.util.List;

public class Biblioteca {

    private List<Livro> livros;
    private List<Usuarios> usuarios;
    private BibliotecaService service;

    public Biblioteca(List<Livro> livros, List<Usuarios> usuarios,  BibliotecaService service) {
        this.livros = livros;
        this.usuarios = usuarios;
        this.service = service;
    }

    public BibliotecaService getService() {
        return service;
    }

    public void setService(BibliotecaService service) {
        this.service = service;
    }

    public List<Livro> getLivros() {
        return livros;
    }

    public List<Usuarios> getUsuarios() {
        return usuarios;
    }

    public void setLivros(List<Livro> livros) {
        this.livros = livros;
    }

    public void setUsuarios(List<Usuarios> usuarios) {
        this.usuarios = usuarios;
    }

    public void cadastrarLivro(Livro novoLivro) {
        try {
            boolean livroExistente = livros.stream()
                    .anyMatch(l -> l.getTitulo().equalsIgnoreCase(novoLivro.getTitulo()));

            if (livroExistente) {
                throw new LivroJaExistenteException("Erro: O livro '" + novoLivro.getTitulo() + "' já está cadastrado!");
            }

            livros.add(novoLivro);
            service.salvarEmArquivo(livros, "livros.dat");

        } catch (LivroJaExistenteException e) {
            throw new RuntimeException("Erro: O livro '" + novoLivro.getTitulo() + "' já está cadastrado!");
        }

    }

    public void livrosEmprestados(){
        service.mostrarLivrosEmprestados(this);
    }

    public void cadastrarUsuario(Usuarios usuario) {
        this.usuarios.add(usuario);
        service.salvarEmArquivo(usuarios, "usuarios.dat");
    }

    public List<Livro> listarLivros() {
        return service.listarLivros(this);
    }

    public List<Livro> listarPorTitulo(){
        return service.listarLivros(this);
    }

    public List<Livro> listarPorAutor(){
        return service.listarPorAutor(this);
    }

    public List<Livro> listarPorAnoPublicacao(){
        return service.listarPorAno(this);
    }

    public List<Usuarios> listarUsuarios(){
        return usuarios.stream()
                .sorted()
                .toList();
    }
    public void emprestimoDeLivro(String titulo){

        Livro livroEncontrado = livros.stream()
                .filter(l-> l.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElseThrow(() -> new LivroNaoExisteException("O livro nao foi encontrado!"));

        if(livroEncontrado.getEmprestado()){
            throw new LivroIndisponivelException("O livro ja esta emprestado!");
        }

        livroEncontrado.setEmprestado(true);
        service.salvarEmArquivo(livros, "livros.dat");
    }

    public void devolveDeLivro(String titulo){
        Livro livroEncontrado = livros.stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElseThrow(() -> new LivroNaoExisteException("O livro nao foi encontrado!"));

        if (!livroEncontrado.getEmprestado()) {
            throw new RuntimeException("Erro: Este livro não está emprestado no momento.");
        }

        livroEncontrado.setEmprestado(false);
        service.salvarEmArquivo(livros, "livros.dat");
    }
}
