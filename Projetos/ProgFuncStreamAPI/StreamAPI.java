package ProgFuncStreamAPI;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamAPI {

    // StreamAPI vai servir para processar coleções de dados (listas, sets, etc.)
    // de forma declarativa — você diz o que quer fazer com os dados,
    // não como fazer passo a passo.

    public static void main(String[] args) {

        List<Pessoa> pessoas = new ArrayList<>(List.of(
                new Pessoa("Ana", 28, "São Paulo", 5000),
                new Pessoa("Bruno", 34, "Rio de Janeiro", 7200),
                new Pessoa("Carla", 22, "São Paulo", 3200),
                new Pessoa("Diego", 41, "Belo Horizonte", 6100),
                new Pessoa("Elisa", 30, "Rio de Janeiro", 4800)
        ));

        // Criar uma stream:
        Stream<Pessoa> s = pessoas.stream();
        // Essa stream vai ter varias funções mas é imutavel

        // S/ usar streamAPI
        System.out.println(somarIdades(pessoas));

        // Usando StreamAPI
        s.mapToInt(Pessoa::getIdade).sum();
        System.out.println(somarIdades(pessoas));
        // Aqui o mapToInt so vai aceitar inteiros, logo getNome nao funcionaria,
        // Nesse caso em uma linha ele pega aqueles dados e ja faz a operacao de soma

        //Outra forma:
        pessoas.stream().mapToInt(Pessoa::getIdade).sum();

        // Outra funcao
        // Lembra que strams sao imutaveis? veja:
        List<Pessoa> pessoasListaDoStream = pessoas.stream().toList();
        // Transformei em uma lista, mas se eu tentar modificar vai dar erro:
        pessoasListaDoStream.add(new Pessoa("Tonhao", 45, "São Paulo", 9000));

        // Para resolver é necessario fazer isso:
        List<Pessoa> pessoasListaDoStreamCorreto = pessoas.stream().collect(Collectors.toList());
        // O Collector vai transformar isso numa lista pra gente
        // Pode transformar num Set, Map, ...


        // Outras operacoes
        /* Filter, limit, skip, findList, forEach */
        // Vou usar a mesma lista

        pessoas = pessoas.stream().filter(p -> p.getNome().startsWith("M")
                && p.getIdade() > 18)
                .limit(2)
                .skip(1)
                .collect(Collectors.toUnmodifiableList());

        for(Pessoa p : pessoas){
            System.out.println(p);
        }

        // map:
        // map é uma operação intermediária do Stream que transforma cada elemento do stream
        // em outro elemento (pode ser de um tipo totalmente diferente).
        List<Integer> idadesEmDobro = pessoas.stream()
                .map(p -> p.getIdade() * 2)
                .collect(Collectors.toList());
        }




    // Funcao comum antes utilizada:
        private static int somarIdades(List<Pessoa> pessoa) {
            int somaIdades = 0;
            for (Pessoa p : pessoa) {
                somaIdades += p.getSalario();
            }
            return somaIdades;


        }

}
