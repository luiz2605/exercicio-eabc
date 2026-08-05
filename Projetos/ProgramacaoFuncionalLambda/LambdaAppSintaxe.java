package ProgramacaoFuncionalLambda;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LambdaAppSintaxe {
    public static void main(String[] args) {
        // funcao Lambda
        // parametro: Valores de entrada
        // -> : operador
        // corpo: o que a funcao faz
        // (parametro) -> {corpo da funcao}

        //formas comuns de escrita:
        // sem parametro: () -> sout("Ola")

        Runnable r = () -> System.out.println("Executando run");
        r.run();

        Comparator<String> comparator = (s1, s2) ->  s2.length() - s1.length();

        System.out.println(comparator.compare("Ola", "oi"));

        List<String> nomes = Arrays.asList("Gabi", "Ana", "Luiz");
        nomes.forEach(nome -> System.out.println(nome));
    }

}
