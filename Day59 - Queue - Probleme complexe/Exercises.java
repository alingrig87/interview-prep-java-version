import java.util.Queue;
import java.util.LinkedList;

public class Exercises {

/*
 * Day 59 - Queue: Probleme Complexe
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */


    int front;
    int rear;
};

/* ============================================
 * EXERCIȚIU 1: Design Circular Queue
 * ============================================
 * 
 * Scrie o implementare completă a unui circular queue cu toate operațiile.
 * 
 * HINT: Implementează init, enqueue, dequeue, front, rear, isEmpty, isFull
 * 
 * Exemplu:
 * Input: Operații multiple
 * Output: Queue funcțional
 */
    public static void exercitiu1() {
        // TODO: Implementează circular queue complet
        // TODO: Testează toate operațiile
}

/* ============================================
 * EXERCIȚIU 2: Design Hit Counter
 * ============================================
 * 
 * Scrie o structură de date care numără hit-urile din ultimele 5 minute.
 * 
 * HINT: Folosește queue pentru a ține minte timpul hit-urilor
 * HINT: Elimină hit-urile mai vechi de 5 minute
 * 
 * Exemplu:
 * Input: hit(1), hit(2), hit(300), getHits(301)
 * Output: 3 (hit-uri în ultimele 5 minute)
 */
    public static void exercitiu2() {
        // TODO: Implementează hit counter
        // TODO: Testează funcționalitatea
}

/* ============================================
 * EXERCIȚIU 3: Moving Average from Data Stream
 * ============================================
 * 
 * Scrie o structură de date care calculează media mobilă pentru ultimele
 * k elemente dintr-un stream.
 * 
 * HINT: Folosește queue pentru a menține ultimele k elemente
 * HINT: Calculează media când primești un element nou
 * 
 * Exemplu:
 * Input: k = 3, next(1) -> 1.0, next(10) -> 5.5, next(3) -> 4.67
 * Output: Medii calculate
 */
    public static void exercitiu3() {
        // TODO: Implementează moving average
        // TODO: Testează funcționalitatea
}

/* ============================================
 * EXERCIȚIU 4: Design Snake Game
 * ============================================
 * 
 * Scrie o implementare de bază a jocului Snake folosind queue.
 * 
 * HINT: Folosește queue pentru a reprezenta corpul șarpelui
 * HINT: Head este rear, tail este front
 * HINT: La mișcare, adaugi noua poziție și elimini tail (dacă nu mănânci)
 * 
 * Exemplu:
 * Input: Mișcări și mâncare
 * Output: Joc funcțional
 */
    public static void exercitiu4() {
        // TODO: Implementează snake game
        // TODO: Testează funcționalitatea
}

/* ============================================
 * EXERCIȚIU 5: Task Scheduler
 * ============================================
 * 
 * Scrie o funcție care programează task-uri cu cooldown period
 * folosind queue.
 * 
 * HINT: Folosește queue pentru a ține minte task-urile în cooldown
 * HINT: Elimină task-urile care au terminat cooldown-ul
 * 
 * Exemplu:
 * Input: tasks = ['A','A','A','B','B','B'], n = 2
 * Output: 8 (timp minim pentru a executa toate task-urile)
 */
    public static void exercitiu5() {
        // TODO: Implementează task scheduler
        // TODO: Testează funcționalitatea
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 59 - Queue: Probleme Complexe ===\n\n");
    
    System.out.println("Exercițiu 1: Design Circular Queue\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Design Hit Counter\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Moving Average from Data Stream\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Design Snake Game\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Task Scheduler\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
