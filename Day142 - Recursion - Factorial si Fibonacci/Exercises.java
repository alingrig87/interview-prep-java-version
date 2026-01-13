public class Exercises {

/*
 * Day 142 - Recursion: Factorial și Fibonacci
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Factorial Recursiv
 * ============================================
 * 
 * Scrie o funcție recursivă care calculează factorialul unui număr.
 * 
 * HINT: n! = n * (n-1)!
 * HINT: Base case: 0! = 1, 1! = 1
 * 
 * Exemplu:
 * Input: n = 5
 * Output: 120
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția factorial
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Fibonacci Recursiv
 * ============================================
 * 
 * Scrie o funcție recursivă care calculează al n-lea număr Fibonacci.
 * 
 * HINT: fib(n) = fib(n-1) + fib(n-2)
 * HINT: Base case: fib(0) = 0, fib(1) = 1
 * 
 * Exemplu:
 * Input: n = 6
 * Output: 8
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția fibonacci
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Fibonacci cu Memoization
 * ============================================
 * 
 * Scrie o versiune optimizată a Fibonacci folosind memoization.
 * 
 * HINT: Stochează rezultatele calculate pentru a evita recalcularea
 * 
 * Exemplu:
 * Input: n = 40
 * Output: 102334155 (calculat rapid)
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția fibonacciMemo
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Comparare Factorial - Recursiv vs Iterativ
 * ============================================
 * 
 * Scrie funcții care compară versiunea recursivă și iterativă
 * pentru factorial.
 * 
 * HINT: Compară performanța și utilizarea memoriei
 * 
 * Exemplu:
 * Input: n = 10
 * Output: Comparație detaliată
 */
    public static void exercitiu4() {
        // TODO: Compară factorial recursiv vs iterativ
        // TODO: Testează și afișează rezultatele
}

/* ============================================
 * EXERCIȚIU 5: Fibonacci Tail Recursion
 * ============================================
 * 
 * Scrie o versiune tail-recursive a Fibonacci.
 * 
 * HINT: Folosește parametri auxiliari pentru a acumula rezultatul
 * 
 * Exemplu:
 * Input: n = 10
 * Output: 55
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția fibonacciTail
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 142 - Recursion: Factorial și Fibonacci ===\n\n");
    
    System.out.println("Exercițiu 1: Factorial Recursiv\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Fibonacci Recursiv\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Fibonacci cu Memoization\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Comparare Factorial - Recursiv vs Iterativ\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Fibonacci Tail Recursion\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
