public class Exercises {

/*
 * Day 152 - DP: Fibonacci cu Memoization
  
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
 * HINT: Creează array memo[n+1]
 * HINT: Inițializează cu -1
 * HINT: Verifică memo[n] înainte de calcul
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
 * EXERCIȚIU 2: Tribonacci cu Memoization
 * ============================================
 * 
 * Implementează Tribonacci (T(n) = T(n-1) + T(n-2) + T(n-3)) cu memoization.
 * 
 * HINT: Similar cu Fibonacci, dar 3 termeni
 * HINT: Base cases: T(0)=0, T(1)=1, T(2)=1
 * 
 * Exemplu:
 * Input: n = 10
 * Output: 149
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția tribMemo
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Comparare Performanță
 * ============================================
 * 
 * Compară Fibonacci cu și fără memoization.
 * 
 * HINT: Implementează ambele versiuni
 * HINT: Măsoară timpul pentru valori mari
 * 
 * Exemplu:
 * Input: n = 40
 * Output: Comparație timp
 */
    public static void exercitiu3() {
        // TODO: Compară performanța
        // TODO: Afișează rezultatele
}

/* ============================================
 * EXERCIȚIU 4: Fibonacci Bottom-up
 * ============================================
 * 
 * Implementează Fibonacci folosind bottom-up (iterativ).
 * 
 * HINT: Construiește de la 0 la n
 * HINT: dp[i] = dp[i-1] + dp[i-2]
 * 
 * Exemplu:
 * Input: n = 10
 * Output: 55
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția fibBottomUp
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Optimizare Spațiu
 * ============================================
 * 
 * Implementează Fibonacci folosind doar 2 variabile (optimizare spațiu).
 * 
 * HINT: Nu ai nevoie de tot array-ul
 * HINT: Doar ultimele 2 valori
 * 
 * Exemplu:
 * Input: n = 10
 * Output: 55
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția fibOptimized
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 152 - DP: Fibonacci cu Memoization ===\n\n");
    
    System.out.println("Exercițiu 1: Fibonacci cu Memoization\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Tribonacci cu Memoization\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Comparare Performanță\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Fibonacci Bottom-up\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Optimizare Spațiu\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
