import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 35 - Linked List: Inversare Listă Simplă
  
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
 * EXERCIȚIU 1: Inversare Listă (Iterativ)
 * ============================================
 * 
 * Scrie o funcție care inversează o listă simplă iterativ.
 * 
 * HINT: Folosește trei pointeri: prev, curr, next
 * HINT: Parcurge lista și inversează legăturile
 * HINT: prev = NULL, curr = head
 * HINT: Pentru fiecare nod: next = curr->next, curr->next = prev, prev = curr, curr = next
 * HINT: Returnează prev ca noul head
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 3 -> NULL
 * Output: Listă: 3 -> 2 -> 1 -> NULL
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția reverseList
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Inversare Listă (Recursiv)
 * ============================================
 * 
 * Scrie o funcție care inversează o listă simplă recursiv.
 * 
 * HINT: Base case: dacă head == NULL sau head->next == NULL, returnează head
 * HINT: Apelează recursiv pentru restul listei
 * HINT: Inversează legătura: head->next->next = head, head->next = NULL
 * HINT: Returnează noul head (ultimul nod)
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 3 -> NULL
 * Output: Listă: 3 -> 2 -> 1 -> NULL
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția reverseListRecursive
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Inversare Listă între Două Poziții
 * ============================================
 * 
 * Scrie o funcție care inversează o porțiune a listei între două poziții.
 * 
 * HINT: Găsește nodul de la poziția left și nodul anterior
 * HINT: Inversează sublista de la left la right
 * HINT: Reconectează nodurile
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 3 -> 4 -> 5 -> NULL, left = 2, right = 4
 * Output: Listă: 1 -> 4 -> 3 -> 2 -> 5 -> NULL
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția reverseBetween
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Inversare Listă în Grupuri de K
 * ============================================
 * 
 * Scrie o funcție care inversează lista în grupuri de k elemente.
 * 
 * HINT: Inversează primele k noduri
 * HINT: Apelează recursiv pentru restul listei
 * HINT: Reconectează grupurile
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 3 -> 4 -> 5 -> NULL, k = 2
 * Output: Listă: 2 -> 1 -> 4 -> 3 -> 5 -> NULL
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția reverseKGroup
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Verificare Listă Palindrom
 * ============================================
 * 
 * Scrie o funcție care verifică dacă o listă este palindrom.
 * 
 * HINT: Găsește mijlocul listei folosind two pointers
 * HINT: Inversează a doua jumătate
 * HINT: Compară prima jumătate cu a doua jumătate inversată
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 2 -> 1 -> NULL
 * Output: 1 (este palindrom)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția isPalindrome
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 35 - Linked List: Inversare Listă Simplă ===\n\n");
    
    System.out.println("Exercițiu 1: Inversare Listă (Iterativ)\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Inversare Listă (Recursiv)\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Inversare Listă între Două Poziții\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Inversare Listă în Grupuri de K\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Verificare Listă Palindrom\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
