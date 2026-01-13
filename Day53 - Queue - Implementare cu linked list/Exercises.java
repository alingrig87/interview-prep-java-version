import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;
import java.util.LinkedList;

public class Exercises {

/*
 * Day 53 - Queue: Implementare cu Linked List
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class Node {
    int data;
    Node next;
};

class Queue {
    Node front;
    Node rear;
};

/* ============================================
 * EXERCIȚIU 1: Implementare Queue cu Linked List
 * ============================================
 * 
 * Scrie funcțiile complete pentru un queue implementat cu linked list:
 * init, isEmpty, enqueue, dequeue.
 * 
 * HINT: Folosește două pointeri: front și rear
 * HINT: Enqueue adaugă la rear, dequeue elimină de la front
 * 
 * Exemplu:
 * Input: enqueue(1), enqueue(2), enqueue(3)
 * Output: dequeue() = 1, dequeue() = 2
 */
    public static void exercitiu1() {
        // TODO: Implementează toate funcțiile queue
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 2: Queue cu Size Tracking
 * ============================================
 * 
 * Scrie o implementare care ține evidența dimensiunii queue-ului.
 * 
 * HINT: Adaugă câmp size în structură
 * HINT: Actualizează size la enqueue/dequeue
 * 
 * Exemplu:
 * Input: enqueue 3 elemente
 * Output: size() = 3
 */
    public static void exercitiu2() {
        // TODO: Implementează queue cu size
        // TODO: Testează funcția size
}

/* ============================================
 * EXERCIȚIU 3: Front și Rear Operations
 * ============================================
 * 
 * Scrie funcții care returnează elementul din față și din spate.
 * 
 * HINT: front() returnează front->data
 * HINT: rear() returnează rear->data
 * 
 * Exemplu:
 * Input: queue cu [1, 2, 3]
 * Output: front() = 1, rear() = 3
 */
    public static void exercitiu3() {
        // TODO: Implementează front și rear
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 4: Display Queue
 * ============================================
 * 
 * Scrie o funcție care afișează toate elementele din queue.
 * 
 * HINT: Parcurge de la front la rear
 * 
 * Exemplu:
 * Input: queue cu [1, 2, 3]
 * Output: 1 2 3
 */
    public static void exercitiu4() {
        // TODO: Implementează display
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Conversie Array la Queue
 * ============================================
 * 
 * Scrie o funcție care convertește un array într-un queue.
 * 
 * HINT: Parcurge array-ul și enqueue fiecare element
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5]
 * Output: Queue cu elementele din array
 */
    public static void exercitiu5() {
        // TODO: Implementează conversia
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 53 - Queue: Implementare cu Linked List ===\n\n");
    
    System.out.println("Exercițiu 1: Implementare Queue cu Linked List\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Queue cu Size Tracking\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Front și Rear Operations\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Display Queue\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Conversie Array la Queue\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
