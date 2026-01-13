import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 20 - Arrays: Sliding Window - Probleme complexe
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Minimum Window Substring
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai scurt substring care conține
 * toate caracterele dintr-un pattern dat.
 * 
 * HINT: Folosește sliding window variabil
 * HINT: Menține un hash table pentru caracterele din pattern
 * HINT: Expandă window-ul până când conține toate caracterele
 * HINT: Contractă window-ul pentru a găsi minimul
 * 
 * Exemplu:
 * Input: s = "ADOBECODEBANC", pattern = "ABC"
 * Output: "BANC"
 */
    public static void exercitiu1() {
        // TODO: Declară string-uri de test
        // TODO: Scrie funcția Minimum Window Substring
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Longest Substring with At Most K Distinct Characters
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai lung substring care conține
 * maximum k caractere distincte.
 * 
 * HINT: Folosește sliding window variabil
 * HINT: Menține un hash table pentru frecvența caracterelor
 * HINT: Expandă când numărul de caractere distincte <= k
 * HINT: Contractă când numărul de caractere distincte > k
 * 
 * Exemplu:
 * Input: s = "eceba", k = 2
 * Output: 3 (substring "ece")
 */
    public static void exercitiu2() {
        // TODO: Declară string-uri de test
        // TODO: Scrie funcția
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Subarray Sum Equals K
 * ============================================
 * 
 * Scrie o funcție care numără câte subarray-uri au suma egală cu k.
 * 
 * HINT: Folosește prefix sum și hash table
 * HINT: Pentru fiecare poziție, verifică dacă prefix_sum - k există în hash
 * 
 * Exemplu:
 * Input: arr = [1, 1, 1], n = 3, k = 2
 * Output: 2 (subarray-urile [1,1] și [1,1])
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care numără subarray-urile
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Maximum Average Subarray
 * ============================================
 * 
 * Scrie o funcție care găsește subarray-ul de lungime k cu media maximă.
 * 
 * HINT: Folosește sliding window de lungime fixă k
 * HINT: Calculează suma pentru fiecare window
 * HINT: Returnează media maximă
 * 
 * Exemplu:
 * Input: arr = [1, 12, -5, -6, 50, 3], n = 6, k = 4
 * Output: 12.75 (subarray [12, -5, -6, 50])
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Sliding Window Maximum
 * ============================================
 * 
 * Scrie o funcție care găsește maximul pentru fiecare window
 * de lungime k într-un array.
 * 
 * HINT: Folosește deque (double-ended queue) pentru eficiență
 * HINT: Sau folosește sliding window și găsește maximul pentru fiecare
 * 
 * Exemplu:
 * Input: arr = [1, 3, -1, -3, 5, 3, 6, 7], n = 8, k = 3
 * Output: [3, 3, 5, 5, 6, 7]
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care găsește maximele
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 20 - Arrays: Sliding Window - Probleme complexe ===\n\n");
    
    System.out.println("Exercițiu 1: Minimum Window Substring\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Longest Substring with At Most K Distinct Characters\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Subarray Sum Equals K\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Maximum Average Subarray\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Sliding Window Maximum\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
