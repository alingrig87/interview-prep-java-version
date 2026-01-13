import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class Exercises {

/*
 * Day 43 - Stack: Implementare cu Linked List
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class Node {
    int data;
    Node next;
};

class Stack {
    Node top;
};

/* ============================================
 * EXERCIȚIU 1: Implementare Stack cu Linked List
 * ============================================
 * 
 * Scrie funcțiile complete pentru un stack implementat cu linked list:
 * init, isEmpty, push, pop, peek.
 * 
 * HINT: Folosește linked list cu head = top
 * HINT: Push adaugă la început, pop elimină de la început
 * 
 * Exemplu:
 * Input: push(1), push(2), push(3)
 * Output: peek() = 3, pop() = 3
 */
    public static void exercitiu1() {
        // TODO: Implementează toate funcțiile stack
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 2: Stack cu Size Tracking
 * ============================================
 * 
 * Scrie o implementare care ține evidența dimensiunii stack-ului.
 * 
 * HINT: Adaugă câmp size în structură
 * HINT: Actualizează size la push/pop
 * 
 * Exemplu:
 * Input: Push 3 elemente
 * Output: size() = 3
 */
    public static void exercitiu2() {
        // TODO: Implementează stack cu size
        // TODO: Testează funcția size
}

/* ============================================
 * EXERCIȚIU 3: Stack cu Două Linked Lists
 * ============================================
 * 
 * Scrie o implementare care folosește două linked lists pentru a simula
 * un stack care poate crește în ambele direcții.
 * 
 * HINT: Două liste separate pentru stânga și dreapta
 * 
 * Exemplu:
 * Input: Push stânga și dreapta
 * Output: Stack bidirecțional
 */
    public static void exercitiu3() {
        // TODO: Implementează stack bidirecțional
        // TODO: Testează funcționalitatea
}

/* ============================================
 * EXERCIȚIU 4: Conversie Array la Linked List Stack
 * ============================================
 * 
 * Scrie o funcție care convertește un array într-un stack implementat
 * cu linked list.
 * 
 * HINT: Parcurge array-ul și push fiecare element
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5]
 * Output: Stack cu elementele din array
 */
    public static void exercitiu4() {
        // TODO: Implementează conversia
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Comparare Stack Array vs Linked List
 * ============================================
 * 
 * Scrie funcții care compară performanța și utilizarea memoriei
 * între implementările cu array și linked list.
 * 
 * HINT: Testează operațiile și măsoară timpul/memoria
 * 
 * Exemplu:
 * Input: Operații multiple
 * Output: Comparație performanță
 */
    public static void exercitiu5() {
        // TODO: Implementează comparația
        // TODO: Testează și afișează rezultatele
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 43 - Stack: Implementare cu Linked List ===\n\n");
    
    System.out.println("Exercițiu 1: Implementare Stack cu Linked List\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Stack cu Size Tracking\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Stack cu Două Linked Lists\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Conversie Array la Linked List Stack\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Comparare Stack Array vs Linked List\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
