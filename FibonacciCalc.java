import java.util.HashMap;
import java.util.Map;

public class FibonacciCalc {

    private Map<Integer, Integer> memorization = new HashMap<>();
    
    public FibonacciCalc(int n){
        int fib = fibonacciRecMemo(n);
        System.out.println("O numero da posição " + n + " é: " + fib);
    }

    private int fibonacciRecMemo(int n){

        Integer valorEmMemoria = memorization.get(n);
        if (valorEmMemoria != null){
            return valorEmMemoria;
        }

        if(n<=2){
            return n;
        }
        int resultado = fibonacciRecMemo(n-1) + fibonacciRecMemo(n-2);
        memorization.put(n,resultado);
        return resultado;
    }

    private int fibonacciRec(int n){
        if(n<=2){
            return n;
        }
        return fibonacciRec(n-1) + fibonacciRec(n-2);
    }
}