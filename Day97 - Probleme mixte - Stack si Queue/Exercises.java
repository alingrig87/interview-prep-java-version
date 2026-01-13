import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class Exercises {

/*
 * Day 97 - Probleme Mixte: Stack și Queue
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */


    int top;
};


    int front;
    int rear;
};

/* ============================================
 * EXERCIȚIU 1: Implementare Queue cu Două Stack-uri
 * ============================================
 * 
 * Scrie o implementare completă a unui queue folosind două stack-uri.
 * 
 * HINT: Un stack pentru enqueue, altul pentru dequeue
 * HINT: Când dequeue stack este gol, mută toate elementele
 * 
 * Exemplu:
 * Input: enqueue(1), enqueue(2), enqueue(3)
 * Output: dequeue() = 1, dequeue() = 2
 */
    public static void exercitiu1() {
        // TODO: Implementează queue cu două stack-uri
        // TODO: Testează funcționalitatea
}

/* ============================================
 * EXERCIȚIU 2: Implementare Stack cu Două Queue-uri
 * ============================================
 * 
 * Scrie o implementare completă a unui stack folosind două queue-uri.
 * 
 * HINT: Un queue principal, altul auxiliar
 * HINT: Pentru pop, mută toate elementele în queue auxiliar până rămâne unul
 * 
 * Exemplu:
 * Input: push(1), push(2), push(3)
 * Output: pop() = 3, pop() = 2
 */
    public static void exercitiu2() {
        // TODO: Implementează stack cu două queue-uri
        // TODO: Testează funcționalitatea
}

/* ============================================
 * EXERCIȚIU 3: Next Greater Element folosind Stack
 * ============================================
 * 
 * Scrie o funcție care găsește următorul element mai mare pentru fiecare
 * element dintr-un array folosind stack.
 * 
 * HINT: Folosește monotonic stack descrescător
 * 
 * Exemplu:
 * Input: arr = [4, 5, 2, 25]
 * Output: [5, 25, 25, -1]
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția nextGreaterElement
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Sliding Window Maximum cu Deque
 * ============================================
 * 
 * Scrie o funcție care găsește maximul pentru fiecare window de lungime k
 * folosind deque.
 * 
 * HINT: Folosește deque pentru a menține elementele în ordine descrescătoare
 * 
 * Exemplu:
 * Input: arr = [1, 3, -1, -3, 5, 3, 6, 7], k = 3
 * Output: [3, 3, 5, 5, 6, 7]
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția slidingWindowMax
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Design Min Stack
 * ============================================
 * 
 * Scrie o structură de date care implementează stack cu operația getMin() în O(1).
 * 
 * HINT: Folosește două stack-uri: unul pentru elemente, altul pentru minime
 * 
 * Exemplu:
 * Input: push(-2), push(0), push(-3), getMin(), pop(), getMin()
 * Output: -3, -2
 */
    public static void exercitiu5() {
        // TODO: Implementează MinStack
        // TODO: Testează funcționalitatea
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 97 - Probleme Mixte: Stack și Queue ===\n\n");
    
    System.out.println("Exercițiu 1: Implementare Queue cu Două Stack-uri\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Implementare Stack cu Două Queue-uri\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Next Greater Element folosind Stack\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Sliding Window Maximum cu Deque\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Design Min Stack\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
