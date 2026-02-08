package CadastroInteligenteDePessoas;

import java.util.Objects;

public class Pessoa {

    private String nome;
    private int idade;

    public Pessoa(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Pessoa pessoa = (Pessoa) object;
        return idade == pessoa.idade && Objects.equals(nome, pessoa.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, idade);
    }

    /*
     ---- Justificação da sobrescrita ----------------------------------------------------
     Sem a sobrescrita desses métodos o java não conseguiria identificar corretamente a
     igualdade entre dois objetos com atributos iguais.
     Veja que o equals usa o "Object" que usa igualdade de referência, ou seja, dois
     objetos só são iguais se ocuparem o exato mesmo endereço na memória heap.


     Já O hashCode gera um número inteiro (um "resumo" do objeto). Ele é usado por
     coleções baseadas em hashing, como HashSet, HashMap e Hashtable.
     ---------------------------------------------------------------------------------------
    */

    @Override
    public String toString() {
        return "Pessoa{" +
                "nome='" + nome + '\'' +
                ", idade=" + idade +
                '}';
    }
}
