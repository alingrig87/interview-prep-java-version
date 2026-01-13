import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 09 - Arrays: Comparație Algoritmi Sortare
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Comparare Timp de Execuție
 * ============================================
 * 
 * Scrie o funcție care compară timpul de execuție al diferiților
 * algoritmi de sortare (Bubble, Selection, Insertion, Merge, Quick)
 * pe același array.
 * 
 * HINT: Folosește clock() pentru a măsura timpul
 * HINT: Creează copii ale array-ului pentru fiecare algoritm
 * HINT: Măsoară timpul pentru fiecare algoritm și compară
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9, ...] (array mare)
 * Output: Timpii de execuție pentru fiecare algoritm
 */
    public static void exercitiu1() {
        // TODO: Declară un array mare de test
        // TODO: Implementează măsurarea timpului pentru fiecare algoritm
        // TODO: Compară și afișează rezultatele
}

/* ============================================
 * EXERCIȚIU 2: Comparare Număr de Comparații
 * ============================================
 * 
 * Scrie o funcție care compară numărul de comparații făcute
 * de diferiți algoritmi de sortare.
 * 
 * HINT: Modifică fiecare algoritm pentru a număra comparațiile
 * HINT: Testează pe același array și compară rezultatele
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: Numărul de comparații pentru fiecare algoritm
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Implementează numărarea comparațiilor
        // TODO: Compară și afișează rezultatele
}

/* ============================================
 * EXERCIȚIU 3: Comparare Număr de Schimbări
 * ============================================
 * 
 * Scrie o funcție care compară numărul de schimbări (swaps)
 * făcute de diferiți algoritmi de sortare.
 * 
 * HINT: Modifică fiecare algoritm pentru a număra schimbările
 * HINT: Testează pe același array și compară rezultatele
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: Numărul de schimbări pentru fiecare algoritm
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Implementează numărarea schimbărilor
        // TODO: Compară și afișează rezultatele
}

/* ============================================
 * EXERCIȚIU 4: Test pe Array-uri Sortate
 * ============================================
 * 
 * Scrie o funcție care testează performanța algoritmilor
 * pe array-uri deja sortate (best case pentru majoritatea).
 * 
 * HINT: Creează array-uri sortate de diferite dimensiuni
 * HINT: Testează fiecare algoritm și compară performanța
 * 
 * Exemplu:
 * Input: Array-uri sortate de dimensiuni 10, 100, 1000
 * Output: Timpii de execuție pentru fiecare algoritm
 */
    public static void exercitiu4() {
        // TODO: Creează array-uri sortate de test
        // TODO: Testează fiecare algoritm
        // TODO: Compară și afișează rezultatele
}

/* ============================================
 * EXERCIȚIU 5: Test pe Array-uri Sortate Invers
 * ============================================
 * 
 * Scrie o funcție care testează performanța algoritmilor
 * pe array-uri sortate în ordine inversă (worst case pentru majoritatea).
 * 
 * HINT: Creează array-uri sortate descrescător
 * HINT: Testează fiecare algoritm și compară performanța
 * HINT: Identifică care algoritm se comportă cel mai bine
 * 
 * Exemplu:
 * Input: Array-uri sortate descrescător de dimensiuni 10, 100, 1000
 * Output: Timpii de execuție pentru fiecare algoritm
 */
    public static void exercitiu5() {
        // TODO: Creează array-uri sortate descrescător
        // TODO: Testează fiecare algoritm
        // TODO: Compară și afișează rezultatele
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 09 - Arrays: Comparație Algoritmi Sortare ===\n\n");
    
    System.out.println("Exercițiu 1: Comparare Timp de Execuție\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Comparare Număr de Comparații\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Comparare Număr de Schimbări\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Test pe Array-uri Sortate\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Test pe Array-uri Sortate Invers\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
