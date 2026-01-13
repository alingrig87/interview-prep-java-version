import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 18 - Arrays: Sliding Window - Substring caractere unice
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Cel Mai Lung Substring cu Caractere Unice
 * ============================================
 * 
 * Scrie o funcție care găsește lungimea celui mai lung substring
 * fără caractere duplicate.
 * 
 * HINT: Folosește sliding window cu hash table pentru tracking
 * HINT: Menține un window [left, right] cu caractere unice
 * HINT: Când întâlnești un duplicat, mută left până elimină duplicatul
 * 
 * Exemplu:
 * Input: "abcabcbb"
 * Output: 3 (substring "abc")
 */
    public static void exercitiu1() {
        // TODO: Declară string-uri de test
        // TODO: Scrie funcția care găsește cel mai lung substring unic
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Găsire Substring-ului cu Caractere Unice
 * ============================================
 * 
 * Scrie o funcție care nu doar găsește lungimea, ci și substring-ul
 * cu caractere unice.
 * 
 * HINT: Similar cu exercițiul anterior, dar ții minte substring-ul
 * 
 * Exemplu:
 * Input: "abcabcbb"
 * Output: "abc" (sau orice alt substring de lungime 3)
 */
    public static void exercitiu2() {
        // TODO: Declară string-uri de test
        // TODO: Scrie funcția care găsește substring-ul
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Cel Mai Lung Substring cu Maximum K Caractere Distincte
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai lung substring care conține
 * maximum k caractere distincte.
 * 
 * HINT: Folosește sliding window
 * HINT: Menține un contor pentru caracterele distincte
 * HINT: Când depășești k, mută left până reduci la k caractere distincte
 * 
 * Exemplu:
 * Input: "eceba", k = 2
 * Output: 3 (substring "ece")
 */
    public static void exercitiu3() {
        // TODO: Declară string-uri de test
        // TODO: Scrie funcția cu maximum k caractere distincte
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Substring cu Exact K Caractere Distincte
 * ============================================
 * 
 * Scrie o funcție care numără câte substring-uri au exact k caractere distincte.
 * 
 * HINT: Folosește sliding window
 * HINT: Pentru fiecare poziție, găsește cel mai lung substring cu maximum k
 *       și cel mai lung substring cu maximum k-1
 * HINT: Diferența dă numărul de substring-uri cu exact k
 * 
 * Exemplu:
 * Input: "abc", k = 2
 * Output: 2 (substring-urile "ab" și "bc")
 */
    public static void exercitiu4() {
        // TODO: Declară string-uri de test
        // TODO: Scrie funcția care numără substring-urile
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Cel Mai Lung Substring cu Caractere Unice - Array de Caractere
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai lung subarray (nu substring)
 * cu elemente unice într-un array de caractere.
 * 
 * HINT: Similar cu exercițiul 1, dar pentru array în loc de string
 * 
 * Exemplu:
 * Input: arr = ['a', 'b', 'c', 'a', 'b', 'c', 'b', 'b'], n = 8
 * Output: 3 (subarray ['a', 'b', 'c'])
 */
    public static void exercitiu5() {
        // TODO: Declară array-uri de caractere de test
        // TODO: Scrie funcția pentru array
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 18 - Arrays: Sliding Window - Substring caractere unice ===\n\n");
    
    System.out.println("Exercițiu 1: Cel Mai Lung Substring cu Caractere Unice\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Găsire Substring-ului cu Caractere Unice\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Cel Mai Lung Substring cu Maximum K Caractere Distincte\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Substring cu Exact K Caractere Distincte\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Cel Mai Lung Substring cu Caractere Unice - Array\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
