package ProgramacaoFuncionalLambda;

import java.sql.SQLOutput;
import java.util.*;

public class LambdaApp {
    public static void main(String[] args) {
        List<String> nomes = Arrays.asList("Gabi", "Ana", "Luiz");
        List<String> nomes2 = Arrays.asList("Zeudo", "Carlos", "Bianka");

        Collections.sort(nomes, new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                return o1.compareTo(o2);
            }
        });
        System.out.println(nomes);


        // Utlizando uma função Lambda
        Collections.sort(nomes2,(s1,s2) -> s1.compareTo(s2));
        System.out.println(nomes2);
    }
}
