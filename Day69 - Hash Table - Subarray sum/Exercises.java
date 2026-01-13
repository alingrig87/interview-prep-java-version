public class Exercises {

/*
 * Day 69 - Hash Table: Subarray Sum
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Subarray Sum Equals K
 * ============================================
 * 
 * Scrie o funcție care numără câte subarray-uri au suma egală cu k.
 * 
 * HINT: Folosește prefix sum și hash table
 * HINT: Pentru fiecare prefix[i], caută dacă prefix[i] - k există
 * 
 * Exemplu:
 * Input: arr = [1, 1, 1], k = 2
 * Output: 2 (subarray-urile [1,1] și [1,1])
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția subarraySum
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Găsire Subarray cu Sumă Țintă
 * ============================================
 * 
 * Scrie o funcție care găsește un subarray cu suma egală cu ținta.
 * 
 * HINT: Similar cu exercițiul anterior, dar returnează indicii
 * 
 * Exemplu:
 * Input: arr = [1, 4, 20, 3, 10, 5], target = 33
 * Output: (2, 4) (subarray [20, 3, 10])
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția findSubarraySum
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Subarray Sum Divisible by K
 * ============================================
 * 
 * Scrie o funcție care numără câte subarray-uri au suma divizibilă cu k.
 * 
 * HINT: Folosește prefix sum modulo k
 * HINT: Dacă prefix[i] % k == prefix[j] % k, subarray [i+1, j] este divizibil
 * 
 * Exemplu:
 * Input: arr = [4, 5, 0, -2, -3, 1], k = 5
 * Output: 7
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția subarraySumDivisible
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Maximum Size Subarray Sum Equals K
 * ============================================
 * 
 * Scrie o funcție care găsește lungimea maximă a unui subarray
 * cu suma egală cu k.
 * 
 * HINT: Similar cu subarray sum, dar ții minte lungimea maximă
 * 
 * Exemplu:
 * Input: arr = [1, -1, 5, -2, 3], k = 3
 * Output: 4 (subarray [1, -1, 5, -2])
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția maxSubarrayLength
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Subarray Sum in Range
 * ============================================
 * 
 * Scrie o funcție care numără câte subarray-uri au suma între lower și upper.
 * 
 * HINT: Folosește prefix sum
 * HINT: Pentru fiecare prefix[i], caută prefix[j] astfel încât
 *       lower <= prefix[i] - prefix[j] <= upper
 * 
 * Exemplu:
 * Input: arr = [-2, 5, -1], lower = -2, upper = 2
 * Output: 3
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția subarraySumInRange
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 69 - Hash Table: Subarray Sum ===\n\n");
    
    System.out.println("Exercițiu 1: Subarray Sum Equals K\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Găsire Subarray cu Sumă Țintă\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Subarray Sum Divisible by K\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Maximum Size Subarray Sum Equals K\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Subarray Sum in Range\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
