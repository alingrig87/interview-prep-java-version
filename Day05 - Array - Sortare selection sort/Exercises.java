/*
 * Day 05 - Arrays: Sortare Selection Sort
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
 * EXERCIȚIU 1: Selection Sort - Implementare de Bază
 * ============================================
 * 
 * Scrie o funcție care sortează un array folosind algoritmul Selection Sort.
 * Selection Sort găsește elementul minim și îl plasează la poziția corectă.
 * 
 * HINT: Pentru fiecare poziție i (0 la n-1)
 * HINT: Găsește elementul minim din restul array-ului (de la i la n-1)
 * HINT: Schimbă elementul minim cu elementul de la poziția i
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [1, 2, 5, 8, 9]
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Selection Sort
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Găsire Index Minim
 * ============================================
 * 
 * Scrie o funcție helper care găsește indexul elementului minim
 * dintr-un array, începând de la o poziție dată.
 * 
 * HINT: Funcția primește array, dimensiune și index de start
 * HINT: Returnează indexul elementului minim din porțiunea [start, n-1]
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5, start = 1
 * Output: 3 (elementul minim din [2, 8, 1, 9] este 1 la index 3)
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția helper pentru găsire minim
        // TODO: Testează funcția cu diferite poziții de start
}

/* ============================================
 * EXERCIȚIU 3: Selection Sort Descrescător
 * ============================================
 * 
 * Scrie o funcție care sortează un array în ordine descrescătoare
 * folosind Selection Sort (găsește maximul în loc de minim).
 * 
 * HINT: În loc să cauți minimul, caută maximul
 * HINT: Schimbă maximul cu elementul de la poziția curentă
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [9, 8, 5, 2, 1]
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Selection Sort descrescător
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Numărare Comparații
 * ============================================
 * 
 * Scrie o funcție care sortează un array cu Selection Sort și
 * returnează numărul total de comparații făcute.
 * 
 * HINT: Folosește un contor care se incrementează la fiecare comparare
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [1, 2, 5, 8, 9], num_comparatii = 10
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care numără comparațiile
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Selection Sort cu Două Selecții
 * ============================================
 * 
 * Scrie o versiune optimizată care la fiecare iterație găsește
 * atât minimul cât și maximul, reducând numărul de iterații.
 * 
 * HINT: La fiecare iterație, găsește minimul și maximul
 * HINT: Plasează minimul la început și maximul la sfârșit
 * HINT: Redu intervalul de căutare la fiecare iterație
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [1, 2, 5, 8, 9]
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Selection Sort optimizată
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 05 - Arrays: Sortare Selection Sort ===\n\n");
    
    System.out.println("Exercițiu 1: Selection Sort - Implementare de Bază\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Găsire Index Minim\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Selection Sort Descrescător\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Numărare Comparații\n");
    exercitiu4();
    System.out.println("\n");
    
        System.out.println("Exercițiu 5: Selection Sort cu Două Selecții");
        exercitiu5();
        System.out.println();
    }
}
}
