public class Fibonacci {

    public static void main(String[] args) {

        new FibonacciCalc(5);


    }

    // Versão Interativa
    /*public static void fibonacci(int n) {
        int valA = 0;
        int valB = 1;
        int fib = 0;
        for (int i = 1; i <= n; i++) {
            fib = valA + valB;
            valA = valB;
            valB = fib;
        }
        System.out.println(fib);
    }*/
}
