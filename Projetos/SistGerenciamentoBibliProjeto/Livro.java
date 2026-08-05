package SistGerenciamentoBibliProjeto;

import javax.xml.crypto.Data;
import java.io.Serializable;

public class Livro implements Serializable, Comparable<Livro> {

    private String titulo;
    private String autor;
    private int AnoPublicacao;
    private Boolean emprestado;

    public Livro(String titulo, String autor, int dataPublicacao, Boolean emprestado) {
        this.titulo = titulo;
        this.autor = autor;
        this.AnoPublicacao = dataPublicacao;
        this.emprestado = false;
    }

    // Constrututor para emprestimo
    public Livro(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public Boolean getEmprestado() {
        return emprestado;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnoPublicacao() {
        return AnoPublicacao;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        AnoPublicacao = anoPublicacao;
    }

    public void setEmprestado(Boolean emprestado) {
        this.emprestado = emprestado;
    }

    @Override
    public int compareTo(Livro outro) {
        int comparacaoTitulo = this.titulo.compareToIgnoreCase(outro.getTitulo());

        // Se os títulos forem diferentes (diferente de 0), retorna o resultado do título
        if (comparacaoTitulo != 0) {
            return comparacaoTitulo;
        }

        // Se os títulos forem IGUAIS, desempata pelo autor
        return this.autor.compareToIgnoreCase(outro.getAutor());
    }


}
