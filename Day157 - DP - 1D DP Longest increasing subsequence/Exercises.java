public class Exercises {

/*
 * Day 157 - DP: 1D DP Longest Increasing Subsequence
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Longest Increasing Subsequence
 * ============================================
 * 
 * Găsește lungimea celei mai lungi secvențe strict crescătoare.
 * 
 * HINT: LIS(i) = 1 + max(LIS(j)) pentru j < i unde arr[j] < arr[i]
 * HINT: Base case: LIS(0) = 1
 * 
 * Exemplu:
 * Input: arr = [10, 9, 2, 5, 3, 7, 101, 18]
 * Output: 4 ([2, 3, 7, 18])
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția lis
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Longest Decreasing Subsequence
 * ============================================
 * 
 * Găsește lungimea celei mai lungi secvențe strict descrescătoare.
 * 
 * HINT: Similar cu LIS, dar arr[j] > arr[i]
 * 
 * Exemplu:
 * Input: arr = [10, 9, 2, 5, 3, 7, 101, 18]
 * Output: 3
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția lds
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Longest Bitonic Subsequence
 * ============================================
 * 
 * Găsește lungimea celei mai lungi secvențe bitonice (crescătoare apoi descrescătoare).
 * 
 * HINT: Combină LIS și LDS
 * HINT: Pentru fiecare poziție, calculează LIS până acolo și LDS de acolo
 * 
 * Exemplu:
 * Input: arr = [1, 11, 2, 10, 4, 5, 2, 1]
 * Output: 6
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția bitonic
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: LIS - Reconstruire Soluție
 * ============================================
 * 
 * Găsește nu doar lungimea, ci și elementele din LIS.
 * 
 * HINT: Păstrează un array parent pentru a reconstrui soluția
 * HINT: parent[i] = indexul elementului anterior în LIS
 * 
 * Exemplu:
 * Input: arr = [10, 9, 2, 5, 3, 7, 101, 18]
 * Output: [2, 3, 7, 18]
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția lisWithPath
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Number of Longest Increasing Subsequences
 * ============================================
 * 
 * Găsește numărul de LIS-uri de lungime maximă.
 * 
 * HINT: Păstrează atât lungimea, cât și numărul de moduri
 * HINT: count[i] = sum(count[j]) pentru toate j unde LIS[j] + 1 == LIS[i]
 * 
 * Exemplu:
 * Input: arr = [1, 3, 5, 4, 7]
 * Output: 2
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția numberOfLIS
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 157 - DP: 1D DP Longest Increasing Subsequence ===\n\n");
    
    System.out.println("Exercițiu 1: Longest Increasing Subsequence\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Longest Decreasing Subsequence\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Longest Bitonic Subsequence\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: LIS - Reconstruire Soluție\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Number of Longest Increasing Subsequences\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
