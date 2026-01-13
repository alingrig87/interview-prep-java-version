/*
 * Day 51 - Queue: Introducere Concept FIFO
 * 
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în metodele corespunzătoare
 * - Poți folosi fie implementarea de la zero (Queue.java), fie java.util.Queue
 * - Testează codul cu input-uri diferite
 */

import java.util.Queue;
import java.util.LinkedList;
import java.util.ArrayDeque;

public class Exercises {

    /* ============================================
     * EXERCIȚIU 1: Inițializare Queue
     * ============================================
     * 
     * Scrie cod care inițializează un queue gol.
     * 
     * HINT: Creează un obiect Queue nou
     * HINT: Sau folosește java.util.Queue (LinkedList sau ArrayDeque)
     * 
     * Exemplu:
     * Input: -
     * Output: queue inițializat gol
     */
    public static void exercitiu1() {
        // TODO: Creează un queue gol (folosind Queue.java sau java.util.Queue)
        // TODO: Verifică că queue-ul este gol
    }

    /* ============================================
     * EXERCIȚIU 2: Verificare Queue Gol
     * ============================================
     * 
     * Scrie cod care verifică dacă un queue este gol.
     * 
     * HINT: Folosește metoda isEmpty()
     * 
     * Exemplu:
     * Input: queue gol
     * Output: true
     */
    public static void exercitiu2() {
        // TODO: Creează un queue gol
        // TODO: Verifică dacă este gol
        // TODO: Adaugă un element și verifică din nou
    }

    /* ============================================
     * EXERCIȚIU 3: Enqueue (Adăugare Element)
     * ============================================
     * 
     * Scrie cod care adaugă elemente în queue (enqueue).
     * 
     * HINT: Folosește metoda enqueue(element) sau add(element)
     * 
     * Exemplu:
     * Input: enqueue(5), enqueue(10), enqueue(15)
     * Output: queue cu [5, 10, 15] (5 este în față)
     */
    public static void exercitiu3() {
        // TODO: Creează un queue
        // TODO: Adaugă câteva elemente
        // TODO: Afișează queue-ul
    }

    /* ============================================
     * EXERCIȚIU 4: Dequeue (Eliminare Element)
     * ============================================
     * 
     * Scrie cod care elimină și returnează primul element (dequeue).
     * 
     * HINT: Folosește metoda dequeue() sau poll()
     * HINT: Verifică că queue-ul nu este gol înainte
     * 
     * Exemplu:
     * Input: queue cu [1, 2, 3]
     * Output: 1 (elementul eliminat), queue devine [2, 3]
     */
    public static void exercitiu4() {
        // TODO: Creează un queue cu elemente
        // TODO: Elimină elemente cu dequeue()
        // TODO: Afișează elementele eliminate
    }

    /* ============================================
     * EXERCIȚIU 5: Front (Vizualizare Element)
     * ============================================
     * 
     * Scrie cod care returnează primul element fără să-l elimine (front).
     * 
     * HINT: Folosește metoda front() sau peek()
     * 
     * Exemplu:
     * Input: queue cu [1, 2, 3]
     * Output: 1 (elementul din față, queue rămâne [1, 2, 3])
     */
    public static void exercitiu5() {
        // TODO: Creează un queue cu elemente
        // TODO: Vezi primul element cu front() sau peek()
        // TODO: Verifică că queue-ul nu s-a schimbat
    }

    /* ============================================
     * MAIN - Testează toate exercițiile
     * ============================================
     */
    public static void main(String[] args) {
        System.out.println("=== Day 51 - Queue: Introducere Concept FIFO ===\n");
        
        System.out.println("Exercițiu 1: Inițializare Queue");
        exercitiu1();
        System.out.println();
        
        System.out.println("Exercițiu 2: Verificare Queue Gol");
        exercitiu2();
        System.out.println();
        
        System.out.println("Exercițiu 3: Enqueue (Adăugare Element)");
        exercitiu3();
        System.out.println();
        
        System.out.println("Exercițiu 4: Dequeue (Eliminare Element)");
        exercitiu4();
        System.out.println();
        
        System.out.println("Exercițiu 5: Front (Vizualizare Element)");
        exercitiu5();
        System.out.println();
    }
}
