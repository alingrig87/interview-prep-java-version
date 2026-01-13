import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 07 - Arrays: Merge Sort
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Merge Două Array-uri Sortate
 * ============================================
 * 
 * Scrie o funcție care combină (merge) două array-uri sortate
 * într-un singur array sortat.
 * 
 * HINT: Folosește doi pointeri, unul pentru fiecare array
 * HINT: Compară elementele și adaugă pe cel mai mic în rezultat
 * HINT: Când un array se termină, adaugă restul din celălalt
 * 
 * Exemplu:
 * Input: arr1 = [1, 3, 5], n1 = 3, arr2 = [2, 4, 6], n2 = 3
 * Output: result = [1, 2, 3, 4, 5, 6]
 */
    public static void exercitiu1() {
        // TODO: Declară două array-uri sortate de test
        // TODO: Scrie funcția merge
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Merge Sort - Implementare Recursivă
 * ============================================
 * 
 * Scrie o funcție care sortează un array folosind algoritmul Merge Sort.
 * Merge Sort folosește strategia Divide and Conquer.
 * 
 * HINT: Împarte array-ul în două jumătăți
 * HINT: Sortează recursiv fiecare jumătate
 * HINT: Combină cele două jumătăți sortate folosind merge
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [1, 2, 5, 8, 9]
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Merge Sort recursivă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Merge Sort - Versiune Iterativă
 * ============================================
 * 
 * Scrie o versiune iterativă a Merge Sort care nu folosește recursivitate.
 * 
 * HINT: Folosește un loop care merge de la subarray-uri de dimensiune 1
 * HINT: La fiecare iterație, dublează dimensiunea subarray-urilor
 * HINT: Combină subarray-urile adiacente
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [1, 2, 5, 8, 9]
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Merge Sort iterativă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Numărare Inversiuni
 * ============================================
 * 
 * Scrie o funcție care numără inversiunile dintr-un array folosind Merge Sort.
 * O inversiune este o pereche (i, j) unde i < j și arr[i] > arr[j].
 * 
 * HINT: Modifică funcția merge pentru a număra inversiunile
 * HINT: Când un element din prima jumătate este mai mare decât unul din a doua,
 *       toate elementele rămase din prima jumătate formează inversiuni
 * 
 * Exemplu:
 * Input: arr = [2, 4, 1, 3, 5], n = 5
 * Output: num_inversiuni = 3 ((2,1), (4,1), (4,3))
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care numără inversiunile
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Merge Sort pe Structuri
 * ============================================
 * 
 * Scrie o funcție care sortează un array de structuri folosind Merge Sort,
 * sortând după un câmp specific (ex: vârstă).
 * 
 * HINT: Definește o structură (ex: struct Persoana)
 * HINT: Modifică funcțiile merge și mergeSort pentru a lucra cu structuri
 * HINT: Compară câmpul după care vrei să sortezi
 * 
 * Exemplu:
 * Input: persoane = [("Ion", 25), ("Maria", 20), ("Ana", 30)]
 * Output: persoane = [("Maria", 20), ("Ion", 25), ("Ana", 30)]
 */
    public static void exercitiu5() {
        // TODO: Definește structura
        // TODO: Declară un array de structuri de test
        // TODO: Scrie funcția Merge Sort pentru structuri
    // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 07 - Arrays: Merge Sort ===\n\n");
    
    System.out.println("Exercițiu 1: Merge Două Array-uri Sortate\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Merge Sort - Implementare Recursivă\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Merge Sort - Versiune Iterativă\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Numărare Inversiuni\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Merge Sort pe Structuri\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
