import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ProblemaCountingStairs {

    private Map<Integer, Integer> memo =  new HashMap();

    public ProblemaCountingStairs() {
        Scanner scanner=new Scanner(System.in);
        int n= scanner.nextInt();
        System.out.println(countStairsRec(n));
    }

    public int countStairsRec(int n) {
        if(n == 1 || n == 2) {
            return n;
        }
        // Se já calculado retorna do HashMap
        if(memo.containsKey(n)) {
            return memo.get(n);
        }
        // Calcular e salva no HashMap
        int resultado = countStairsRec(n - 1) + countStairsRec(n - 2);
        memo.put(n,resultado);
        return resultado;
        // OBS: Sem o memorization: Complexidade O(2^n) -> Muito lento
        // Com o memorization: Complexidade O(n) -> Mais rápido
    }
}
