import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 22 - Arrays: Prefix Sum - Sumă subarray
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Găsire Subarray cu Sumă Țintă
 * ============================================
 * 
 * Scrie o funcție care găsește un subarray cu suma egală cu ținta
 * folosind prefix sum și hash table.
 * 
 * HINT: Construiește prefix sum
 * HINT: Pentru fiecare prefix[i], caută dacă prefix[i] - target există
 * HINT: Dacă da, subarray-ul este de la poziția găsită + 1 la i
 * 
 * Exemplu:
 * Input: arr = [1, 4, 20, 3, 10, 5], n = 6, target = 33
 * Output: (2, 4) (subarray [20, 3, 10])
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care găsește subarray cu sumă țintă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Numărare Subarray-uri cu Sumă Țintă
 * ============================================
 * 
 * Scrie o funcție care numără câte subarray-uri au suma egală cu ținta.
 * 
 * HINT: Similar cu exercițiul anterior, dar numără toate aparițiile
 * HINT: Folosește hash table pentru a număra frecvența prefix sum-urilor
 * 
 * Exemplu:
 * Input: arr = [1, 1, 1], n = 3, target = 2
 * Output: 2 (subarray-urile [1,1] și [1,1])
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care numără subarray-urile
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Subarray cu Sumă Maximă folosind Prefix Sum
 * ============================================
 * 
 * Scrie o funcție care găsește subarray-ul cu suma maximă folosind
 * prefix sum (alternativă la Kadane's algorithm).
 * 
 * HINT: Construiește prefix sum
 * HINT: Pentru fiecare poziție, găsește minimul prefix sum anterior
 * HINT: Suma maximă = prefix[i] - min_prefix_anterior
 * 
 * Exemplu:
 * Input: arr = [-2, 1, -3, 4, -1, 2, 1, -5, 4], n = 9
 * Output: 6 (subarray [4, -1, 2, 1])
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția folosind prefix sum
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Subarray cu Sumă Divizibilă cu K
 * ============================================
 * 
 * Scrie o funcție care numără câte subarray-uri au suma divizibilă cu k.
 * 
 * HINT: Folosește prefix sum modulo k
 * HINT: Dacă prefix[i] % k == prefix[j] % k, atunci subarray [i+1, j] 
 *       are suma divizibilă cu k
 * HINT: Numără frecvența resturilor modulo k
 * 
 * Exemplu:
 * Input: arr = [4, 5, 0, -2, -3, 1], n = 6, k = 5
 * Output: 7
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care numără subarray-urile divizibile cu k
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Subarray cu Sumă în Interval
 * ============================================
 * 
 * Scrie o funcție care numără câte subarray-uri au suma între lower și upper.
 * 
 * HINT: Folosește prefix sum
 * HINT: Pentru fiecare prefix[i], caută prefix[j] astfel încât
 *       lower <= prefix[i] - prefix[j] <= upper
 * HINT: Reorganizează: prefix[j] >= prefix[i] - upper și 
 *       prefix[j] <= prefix[i] - lower
 * 
 * Exemplu:
 * Input: arr = [-2, 5, -1], n = 3, lower = -2, upper = 2
 * Output: 3
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care numără subarray-urile în interval
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 22 - Arrays: Prefix Sum - Sumă subarray ===\n\n");
    
    System.out.println("Exercițiu 1: Găsire Subarray cu Sumă Țintă\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Numărare Subarray-uri cu Sumă Țintă\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Subarray cu Sumă Maximă folosind Prefix Sum\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Subarray cu Sumă Divizibilă cu K\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Subarray cu Sumă în Interval\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
