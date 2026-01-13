/*
 * Day 04 - Arrays: Sortare Bubble Sort
 * 
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în metodele corespunzătoare
 * - Poți folosi fie array-uri Java primitive, fie ArrayList din Collections
 * - Testează codul cu input-uri diferite
 */

import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/* ============================================
 * EXERCIȚIU 1: Bubble Sort - Implementare de Bază
 * ============================================
 * 
 * Scrie o funcție care sortează un array folosind algoritmul Bubble Sort.
 * Bubble Sort compară elemente adiacente și le schimbă dacă sunt în ordine greșită.
 * 
 * HINT: Folosește două loop-uri imbricate
 * HINT: Loop-ul exterior parcurge array-ul de n-1 ori
 * HINT: Loop-ul interior compară elemente adiacente
 * HINT: Dacă arr[j] > arr[j+1], schimbă-le
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [1, 2, 5, 8, 9]
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Bubble Sort
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Bubble Sort - Versiune Optimizată
 * ============================================
 * 
 * Scrie o versiune optimizată a Bubble Sort care se oprește
 * dacă nu s-au făcut schimbări într-o iterație (array-ul este deja sortat).
 * 
 * HINT: Folosește o variabilă flag pentru a verifica dacă s-au făcut schimbări
 * HINT: Dacă nu s-au făcut schimbări, array-ul este sortat și poți opri
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5 (deja sortat)
 * Output: arr = [1, 2, 3, 4, 5] (se oprește rapid)
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Bubble Sort optimizată
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Sortare Descrescătoare
 * ============================================
 * 
 * Scrie o funcție care sortează un array în ordine descrescătoare folosind Bubble Sort.
 * 
 * HINT: Schimbă condiția de comparare (arr[j] < arr[j+1] în loc de >)
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [9, 8, 5, 2, 1]
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Bubble Sort descrescător
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Numărare Schimbări
 * ============================================
 * 
 * Scrie o funcție care sortează un array cu Bubble Sort și returnează
 * numărul total de schimbări (swaps) făcute.
 * 
 * HINT: Folosește un contor care se incrementează la fiecare swap
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [1, 2, 5, 8, 9], num_swaps = 4
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care numără schimbările
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Sortare Array de Structuri
 * ============================================
 * 
 * Scrie o funcție care sortează un array de structuri (ex: persoane cu vârstă)
 * folosind Bubble Sort, sortând după un câmp specific (ex: vârstă).
 * 
 * HINT: Definește o structură (ex: class Persoana { char nume[50]; int varsta; })
 * HINT: Compară câmpul după care vrei să sortezi
 * HINT: Schimbă structurile întregi, nu doar câmpul
 * 
 * Exemplu:
 * Input: persoane = [("Ion", 25), ("Maria", 20), ("Ana", 30)]
 * Output: persoane = [("Maria", 20), ("Ion", 25), ("Ana", 30)] (sortat după vârstă)
 */
    public static void exercitiu5() {
        // TODO: Definește structura
        // TODO: Declară un array de structuri de test
        // TODO: Scrie funcția care sortează după câmp
    // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 04 - Arrays: Sortare Bubble Sort ===\n\n");
    
    System.out.println("Exercițiu 1: Bubble Sort - Implementare de Bază\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Bubble Sort - Versiune Optimizată\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Sortare Descrescătoare\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Numărare Schimbări\n");
    exercitiu4();
    System.out.println("\n");
    
        System.out.println("Exercițiu 5: Sortare Array de Structuri");
        exercitiu5();
        System.out.println();
    }
}
}
