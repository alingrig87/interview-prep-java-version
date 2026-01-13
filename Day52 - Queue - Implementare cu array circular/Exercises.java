import java.util.Queue;
import java.util.LinkedList;

public class Exercises {

/*
 * Day 52 - Queue: Implementare cu Array Circular
  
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
 * EXERCIȚIU 1: Implementare Queue Circular
 * ============================================
 * 
 * Scrie funcțiile complete pentru un queue circular:
 * init, isEmpty, isFull, enqueue, dequeue.
 * 
 * HINT: Folosește modulo pentru a face array-ul circular
 * HINT: rear = (rear + 1) % MAX_SIZE
 * HINT: front = (front + 1) % MAX_SIZE
 * 
 * Exemplu:
 * Input: enqueue(1), enqueue(2), enqueue(3)
 * Output: dequeue() = 1, dequeue() = 2
 */
    public static void exercitiu1() {
        // TODO: Implementează toate funcțiile queue circular
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 2: Queue Circular cu Size Tracking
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
        // TODO: Implementează queue cu size tracking
        // TODO: Testează funcția size
}

/* ============================================
 * EXERCIȚIU 3: Queue Circular Dinamic
 * ============================================
 * 
 * Scrie o implementare care se redimensionează automat.
 * 
 * HINT: Folosește array dinamic (malloc/realloc)
 * HINT: Dublarează dimensiunea când este plin
 * 
 * Exemplu:
 * Input: Push multiple elemente peste capacitatea inițială
 * Output: Queue se redimensionează automat
 */
    public static void exercitiu3() {
        // TODO: Implementează queue dinamic
        // TODO: Testează redimensionarea
}

/* ============================================
 * EXERCIȚIU 4: Front și Rear Operations
 * ============================================
 * 
 * Scrie funcții care returnează elementul din față și din spate
 * fără să le elimine.
 * 
 * HINT: front() returnează data[front]
 * HINT: rear() returnează data[rear]
 * 
 * Exemplu:
 * Input: queue cu [1, 2, 3]
 * Output: front() = 1, rear() = 3
 */
    public static void exercitiu4() {
        // TODO: Implementează front și rear
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 5: Display Queue
 * ============================================
 * 
 * Scrie o funcție care afișează toate elementele din queue.
 * 
 * HINT: Parcurge de la front la rear folosind modulo
 * 
 * Exemplu:
 * Input: queue cu [1, 2, 3]
 * Output: 1 2 3
 */
    public static void exercitiu5() {
        // TODO: Implementează display
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 52 - Queue: Implementare cu Array Circular ===\n\n");
    
    System.out.println("Exercițiu 1: Implementare Queue Circular\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Queue Circular cu Size Tracking\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Queue Circular Dinamic\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Front și Rear Operations\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Display Queue\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
