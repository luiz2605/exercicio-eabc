package CadastroInteligenteDePessoas;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        HashSet<Pessoa> pessoas = new HashSet<>();

        Pessoa pessoa1 = new Pessoa("Luiz", 19);
        Pessoa pessoa2 = new Pessoa("Luiz", 19);
        Pessoa pessoa3 = new Pessoa("Yasmin", 18);
        Pessoa pessoa4 = new Pessoa("Eren", 20);
        Pessoa pessoa5 = new Pessoa("HomeLander", 30);
        Pessoa pessoa6 = new Pessoa("Reacher", 27);

        Set<Pessoa> pessoasAux = new HashSet<>(List.of(
                pessoa1, pessoa2, pessoa3, pessoa4, pessoa5, pessoa6
        ));

        /*
        Explicação das linhas 20 - 22:
        Na criação dos objetos, pessoa1 e pessoa2 ocupam endereços diferentes na memória,
        mas possuem os mesmos dados. Para que o Java entenda que eles representam a
        mesma entidade lógica, sobrescrevemos o método "equals" e o "hashCode".

        Nessas linhas, o List.of cria uma lista imutável contendo todas as referências.
        Ao passar essa lista para o construtor do HashSet, usamos o polimorfismo (tratando
        a implementação HashSet como a interface Set).

        O HashSet então processa cada objeto: ele usa o "hashCode" para definir em qual
        'balde' (bucket) de memória o objeto deve ficar. Quando chega na pessoa2, o Java
        percebe que ela aponta para o mesmo balde da pessoa1; então, o método "equals"
        é chamado para comparar os atributos. Como o equals confirma que são iguais,
        o Set impede a duplicidade e descarta a entrada da pessoa2, mantendo apenas
        elementos únicos na coleção final.
        */

        pessoas.addAll(pessoasAux);

        for (Pessoa pessoa : pessoas) {
            System.out.println(pessoa);
        }

        System.out.println(pessoas.size());

    }
}
