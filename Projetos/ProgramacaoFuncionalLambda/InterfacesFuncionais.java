package ProgramacaoFuncionalLambda;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class InterfacesFuncionais {

    public static void main(String[] args) {
        // Utilização de funções com lambda

        Predicate<String> palavraIniciaComA = s -> s.startsWith("A");
        System.out.println(palavraIniciaComA.test("Gabi"));
        System.out.println(palavraIniciaComA.test("Ana"));
        System.out.println(palavraIniciaComA.test("Luiz"));
        System.out.println(palavraIniciaComA.test("Zeudo"));
        System.out.println(palavraIniciaComA.test("Carlos"));

        Consumer<String> imprimir = palavra  -> System.out.println(palavra);
        imprimir.accept("ola mundo");


        // Existem varias funções, esses são alguns exemplos, voce pode ver consultando
        // a biblioteca function

        Function<String, Integer> tamanhoDeUmaPalavra = palavra -> palavra.length();
        System.out.println(tamanhoDeUmaPalavra.apply("ola mundo"));

        Supplier<Double> gerarValorAleatorio = () -> Math.random();
        System.out.println(gerarValorAleatorio.get());
    }
}
