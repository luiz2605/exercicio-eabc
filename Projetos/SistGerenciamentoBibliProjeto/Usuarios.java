package SistGerenciamentoBibliProjeto;

import java.io.Serializable;

public class Usuarios implements Serializable, Comparable<Usuarios> {

    private String nome;
    private String login;
    private String senha;

    public Usuarios(String nome, String login, String senha) {
        this.login = login;
        this.senha = senha;
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public int compareTo(Usuarios o) {
        return this.nome.compareToIgnoreCase(o.nome);
    }
}
