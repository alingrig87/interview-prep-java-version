import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 08 - Arrays: Quick Sort
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Partition - Implementare de Bază
 * ============================================
 * 
 * Scrie o funcție partition care reorganizează un array astfel încât:
 * - Toate elementele mai mici decât pivot sunt la stânga
 * - Pivot-ul este în poziția corectă
 * - Toate elementele mai mari decât pivot sunt la dreapta
 * 
 * HINT: Alege ultimul element ca pivot
 * HINT: Folosește doi pointeri: i (elemente mai mici) și j (parcurgere)
 * HINT: Schimbă elementele astfel încât pivot să fie în poziția corectă
 * HINT: Returnează poziția pivot-ului
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], low = 0, high = 4
 * Output: arr = [2, 1, 5, 8, 9], return 2 (poziția pivot-ului 5)
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția partition
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Quick Sort - Implementare Recursivă
 * ============================================
 * 
 * Scrie o funcție care sortează un array folosind algoritmul Quick Sort.
 * Quick Sort folosește strategia Divide and Conquer cu partition.
 * 
 * HINT: Apelează partition pentru a plasa pivot-ul în poziția corectă
 * HINT: Sortează recursiv partea stângă (elemente < pivot)
 * HINT: Sortează recursiv partea dreaptă (elemente > pivot)
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [1, 2, 5, 8, 9]
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Quick Sort recursivă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Quick Sort cu Pivot Median
 * ============================================
 * 
 * Scrie o versiune optimizată care alege pivot-ul ca mediană dintre
 * primul, mijlocul și ultimul element (pentru a evita worst case).
 * 
 * HINT: Compară primul, mijlocul și ultimul element
 * HINT: Alege medianul ca pivot
 * HINT: Schimbă pivot-ul ales cu ultimul element înainte de partition
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [1, 2, 5, 8, 9]
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Quick Sort cu pivot median
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Quick Select - Găsire K-th Element
 * ============================================
 * 
 * Scrie o funcție care găsește elementul de la poziția k (k-th smallest)
 * fără să sorteze întreg array-ul, folosind logica Quick Sort.
 * 
 * HINT: După partition, verifică dacă pivot-ul este la poziția k
 * HINT: Dacă k < pivot_index, caută în partea stângă
 * HINT: Dacă k > pivot_index, caută în partea dreaptă
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5, k = 2
 * Output: 5 (al 3-lea cel mai mic element, index 2)
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Quick Select
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Quick Sort - Versiune Iterativă
 * ============================================
 * 
 * Scrie o versiune iterativă a Quick Sort folosind un stack
 * pentru a simula recursivitatea.
 * 
 * HINT: Folosește un stack pentru a stoca perechile (low, high)
 * HINT: În loc de apeluri recursive, adaugă perechile în stack
 * HINT: Procesează stack-ul până când este gol
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [1, 2, 5, 8, 9]
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Quick Sort iterativă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 08 - Arrays: Quick Sort ===\n\n");
    
    System.out.println("Exercițiu 1: Partition - Implementare de Bază\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Quick Sort - Implementare Recursivă\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Quick Sort cu Pivot Median\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Quick Select - Găsire K-th Element\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Quick Sort - Versiune Iterativă\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
