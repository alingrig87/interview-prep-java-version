import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 96 - Probleme Mixte: Arrays și Linked Lists
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class ListNode {
    int val;
    ListNode next;
};

/* ============================================
 * EXERCIȚIU 1: Convert Array to Linked List
 * ============================================
 * 
 * Scrie o funcție care convertește un array într-o linked list.
 * 
 * HINT: Parcurge array-ul și creează noduri
 * HINT: Conectează nodurile în ordine
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5]
 * Output: Linked list: 1 -> 2 -> 3 -> 4 -> 5 -> NULL
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția arrayToList
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Convert Linked List to Array
 * ============================================
 * 
 * Scrie o funcție care convertește o linked list într-un array.
 * 
 * HINT: Numără nodurile, alocă array, parcurge lista și umple array-ul
 * 
 * Exemplu:
 * Input: Linked list: 1 -> 2 -> 3 -> NULL
 * Output: arr = [1, 2, 3]
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția listToArray
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Merge Sorted Array și Linked List
 * ============================================
 * 
 * Scrie o funcție care combină un array sortat și o linked list sortată
 * într-un array sortat.
 * 
 * HINT: Folosește two pointers pentru ambele structuri
 * HINT: Compară elementele și adaugă pe cel mai mic
 * 
 * Exemplu:
 * Input: arr = [1, 3, 5], list = 2 -> 4 -> NULL
 * Output: [1, 2, 3, 4, 5]
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția mergeArrayAndList
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Intersection Array și Linked List
 * ============================================
 * 
 * Scrie o funcție care găsește elementele comune dintre un array
 * și o linked list.
 * 
 * HINT: Folosește hash set pentru array
 * HINT: Parcurge lista și verifică în set
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3], list = 2 -> 3 -> 4 -> NULL
 * Output: [2, 3]
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția intersection
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Reorder List (Array Style)
 * ============================================
 * 
 * Scrie o funcție care reordonează o linked list: L0 -> L1 -> ... -> Ln-1 -> Ln
 * devine L0 -> Ln -> L1 -> Ln-1 -> ...
 * 
 * HINT: Găsește mijlocul, inversează a doua jumătate, intercalează
 * 
 * Exemplu:
 * Input: 1 -> 2 -> 3 -> 4 -> NULL
 * Output: 1 -> 4 -> 2 -> 3 -> NULL
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția reorderList
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 96 - Probleme Mixte: Arrays și Linked Lists ===\n\n");
    
    System.out.println("Exercițiu 1: Convert Array to Linked List\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Convert Linked List to Array\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Merge Sorted Array și Linked List\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Intersection Array și Linked List\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Reorder List (Array Style)\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
