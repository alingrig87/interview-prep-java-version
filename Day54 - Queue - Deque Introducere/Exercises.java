import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class Exercises {

/*
 * Day 54 - Queue: Deque Introducere
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */


    int front;
    int rear;
    int size;
};

/* ============================================
 * EXERCIȚIU 1: Implementare Deque de Bază
 * ============================================
 * 
 * Scrie funcțiile pentru un deque (double-ended queue):
 * init, isEmpty, isFull, pushFront, pushRear, popFront, popRear.
 * 
 * HINT: Deque permite adăugare/eliminare de la ambele capete
 * HINT: Folosește array circular
 * 
 * Exemplu:
 * Input: pushFront(1), pushRear(2), pushFront(3)
 * Output: popFront() = 3, popRear() = 2
 */
    public static void exercitiu1() {
        // TODO: Implementează toate funcțiile deque
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 2: Deque cu Linked List
 * ============================================
 * 
 * Scrie o implementare de deque folosind linked list.
 * 
 * HINT: Folosește doubly linked list pentru eficiență
 * HINT: Permite inserare/ștergere O(1) de la ambele capete
 * 
 * Exemplu:
 * Input: pushFront(1), pushRear(2)
 * Output: Deque funcțional
 */
    public static void exercitiu2() {
        // TODO: Implementează deque cu linked list
        // TODO: Testează funcționalitatea
}

/* ============================================
 * EXERCIȚIU 3: Front și Rear Operations
 * ============================================
 * 
 * Scrie funcții care returnează elementele din față și din spate
 * fără să le elimine.
 * 
 * HINT: getFront() returnează data[front]
 * HINT: getRear() returnează data[rear]
 * 
 * Exemplu:
 * Input: deque cu [3, 1, 2]
 * Output: getFront() = 3, getRear() = 2
 */
    public static void exercitiu3() {
        // TODO: Implementează getFront și getRear
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 4: Deque ca Stack
 * ============================================
 * 
 * Scrie funcții care folosesc deque ca stack (LIFO).
 * 
 * HINT: Folosește doar pushRear și popRear
 * 
 * Exemplu:
 * Input: pushRear(1), pushRear(2), pushRear(3)
 * Output: popRear() = 3, popRear() = 2
 */
    public static void exercitiu4() {
        // TODO: Implementează stack folosind deque
        // TODO: Testează funcționalitatea
}

/* ============================================
 * EXERCIȚIU 5: Deque ca Queue
 * ============================================
 * 
 * Scrie funcții care folosesc deque ca queue (FIFO).
 * 
 * HINT: Folosește pushRear și popFront
 * 
 * Exemplu:
 * Input: pushRear(1), pushRear(2), pushRear(3)
 * Output: popFront() = 1, popFront() = 2
 */
    public static void exercitiu5() {
        // TODO: Implementează queue folosind deque
        // TODO: Testează funcționalitatea
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 54 - Queue: Deque Introducere ===\n\n");
    
    System.out.println("Exercițiu 1: Implementare Deque de Bază\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Deque cu Linked List\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Front și Rear Operations\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Deque ca Stack\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Deque ca Queue\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
