import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 34 - Linked List: Parcurgere și Afișare
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class Node {
    int data;
    Node next;
};

/* ============================================
 * EXERCIȚIU 1: Afișare Listă (Iterativ)
 * ============================================
 * 
 * Scrie o funcție care afișează toate elementele unei liste iterativ.
 * 
 * HINT: Parcurge lista de la head
 * HINT: Afișează data fiecărui nod
 * HINT: Continuă până când next == NULL
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 3 -> NULL
 * Output: 1 2 3
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția printList
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Afișare Listă (Recursiv)
 * ============================================
 * 
 * Scrie o funcție care afișează toate elementele unei liste recursiv.
 * 
 * HINT: Dacă nod == NULL, returnează (base case)
 * HINT: Altfel, afișează data și apelează recursiv pentru next
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 3 -> NULL
 * Output: 1 2 3
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția printListRecursive
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Afișare Listă Inversă (Recursiv)
 * ============================================
 * 
 * Scrie o funcție care afișează elementele listei în ordine inversă recursiv.
 * 
 * HINT: Apelează recursiv pentru next înainte de a afișa data
 * HINT: Astfel, elementele se vor afișa în ordine inversă
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 3 -> NULL
 * Output: 3 2 1
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția printListReverse
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Parcurgere și Numărare
 * ============================================
 * 
 * Scrie o funcție care parcurge lista și numără câte noduri sunt.
 * 
 * HINT: Parcurge lista și incrementează un contor
 * HINT: Returnează numărul total de noduri
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 3 -> NULL
 * Output: 3
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția countNodes
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Parcurgere și Sumă
 * ============================================
 * 
 * Scrie o funcție care parcurge lista și calculează suma tuturor elementelor.
 * 
 * HINT: Parcurge lista și adună data fiecărui nod la o sumă
 * HINT: Returnează suma totală
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 3 -> NULL
 * Output: 6
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția sumList
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 34 - Linked List: Parcurgere și Afișare ===\n\n");
    
    System.out.println("Exercițiu 1: Afișare Listă (Iterativ)\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Afișare Listă (Recursiv)\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Afișare Listă Inversă (Recursiv)\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Parcurgere și Numărare\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Parcurgere și Sumă\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
