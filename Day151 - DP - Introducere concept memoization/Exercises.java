public class Exercises {

/*
 * Day 151 - DP: Introducere Concept Memoization
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Fibonacci cu Memoization
 * ============================================
 * 
 * Implementează Fibonacci folosind memoization.
 * 
 * HINT: Creează un array memo pentru a stoca rezultatele
 * HINT: Verifică dacă rezultatul este deja calculat
 * HINT: Dacă nu, calculează și stochează
 * 
 * Exemplu:
 * Input: n = 10
 * Output: 55
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția fibMemo
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Factorial cu Memoization
 * ============================================
 * 
 * Implementează factorial folosind memoization.
 * 
 * HINT: Similar cu Fibonacci
 * HINT: fact(n) = n * fact(n-1)
 * HINT: Base case: n <= 1 return 1
 * 
 * Exemplu:
 * Input: n = 5
 * Output: 120
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția factMemo
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Putere cu Memoization
 * ============================================
 * 
 * Calculează a^n folosind memoization.
 * 
 * HINT: Folosește memoization pentru a evita recalculări
 * HINT: power(a, n) = a * power(a, n-1)
 * HINT: Base case: n == 0 return 1
 * 
 * Exemplu:
 * Input: a = 2, n = 10
 * Output: 1024
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția powerMemo
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Sumă Array cu Memoization
 * ============================================
 * 
 * Calculează suma unui array folosind memoization.
 * 
 * HINT: sum(arr, i) = arr[i] + sum(arr, i-1)
 * HINT: Stochează sumele parțiale
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5
 * Output: 15
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția sumArrayMemo
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Comparare Performanță
 * ============================================
 * 
 * Compară performanța Fibonacci cu și fără memoization.
 * 
 * HINT: Măsoară timpul pentru ambele abordări
 * HINT: Folosește valori mari de n pentru a vedea diferența
 * 
 * Exemplu:
 * Input: n = 40
 * Output: Comparație timp
 */
    public static void exercitiu5() {
        // TODO: Compară fib(n) cu și fără memoization
        // TODO: Afișează diferența de timp
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 151 - DP: Introducere Concept Memoization ===\n\n");
    
    System.out.println("Exercițiu 1: Fibonacci cu Memoization\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Factorial cu Memoization\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Putere cu Memoization\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Sumă Array cu Memoization\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Comparare Performanță\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
