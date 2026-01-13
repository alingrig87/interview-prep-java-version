import java.util.Queue;
import java.util.LinkedList;

public class Exercises {

/*
 * Day 113 - Graph: Dijkstra Teorie
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

#define INF INT_MAX

class Graph {
    int numVertices;
    int** matrix;
    int* distance;
    int* visited;
};

/* ============================================
 * EXERCIȚIU 1: Dijkstra - Concept și Pași
 * ============================================
 * 
 * Scrie o funcție care explică pașii algoritmului Dijkstra.
 * 
 * HINT: 1. Inițializează distanțe cu INF, dist[start] = 0
 * HINT: 2. Alege nodul cu distanța minimă nevizitat
 * HINT: 3. Relaxează muchiile adiacente
 * HINT: 4. Repetă până când toate nodurile sunt vizitate
 * 
 * Exemplu:
 * Input: Graph ponderat
 * Output: Explicație pași
 */
    public static void exercitiu1() {
        // TODO: Implementează și explică Dijkstra
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Dijkstra cu Priority Queue Concept
 * ============================================
 * 
 * Scrie o funcție care explică cum funcționează Dijkstra cu priority queue.
 * 
 * HINT: Priority queue menține nodurile sortate după distanță
 * HINT: Extrage mereu nodul cu distanța minimă
 * 
 * Exemplu:
 * Input: Graph
 * Output: Explicație cu priority queue
 */
    public static void exercitiu2() {
        // TODO: Explică conceptul priority queue în Dijkstra
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Dijkstra vs BFS
 * ============================================
 * 
 * Scrie o funcție care compară Dijkstra cu BFS pentru shortest path.
 * 
 * HINT: BFS pentru grafuri neponderate, Dijkstra pentru ponderate
 * HINT: Compară complexitate și cazuri de utilizare
 * 
 * Exemplu:
 * Input: Diferite scenarii
 * Output: Comparație detaliată
 */
    public static void exercitiu3() {
        // TODO: Implementează comparația
        // TODO: Testează și afișează rezultatele
}

/* ============================================
 * EXERCIȚIU 4: Limite Dijkstra
 * ============================================
 * 
 * Scrie o funcție care explică limitările algoritmului Dijkstra.
 * 
 * HINT: Nu funcționează cu muchii negative
 * HINT: Nu funcționează cu cicluri negative
 * HINT: Funcționează doar pentru grafuri cu ponderi nenegative
 * 
 * Exemplu:
 * Input: Graph cu muchii negative
 * Output: Explicație limitări
 */
    public static void exercitiu4() {
        // TODO: Explică limitările
        // TODO: Testează cu exemple
}

/* ============================================
 * EXERCIȚIU 5: Optimizări Dijkstra
 * ============================================
 * 
 * Scrie o funcție care explică optimizările posibile pentru Dijkstra.
 * 
 * HINT: Folosirea heap-ului în loc de array pentru priority queue
 * HINT: Early termination când găsești destinația
 * 
 * Exemplu:
 * Input: Graph
 * Output: Explicație optimizări
 */
    public static void exercitiu5() {
        // TODO: Explică optimizările
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 113 - Graph: Dijkstra Teorie ===\n\n");
    
    System.out.println("Exercițiu 1: Dijkstra - Concept și Pași\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Dijkstra cu Priority Queue Concept\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Dijkstra vs BFS\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Limite Dijkstra\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Optimizări Dijkstra\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
