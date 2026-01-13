import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;
import java.util.LinkedList;

public class Exercises {

/*
 * Day 107 - Graph: BFS Implementare
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class Graph {
    int numVertices;
    int** matrix;
    int* visited;
};


    int front;
    int rear;
};

/* ============================================
 * EXERCIȚIU 1: BFS Complet - Adjacency Matrix
 * ============================================
 * 
 * Scrie o implementare completă a BFS pentru un graph
 * reprezentat cu adjacency matrix.
 * 
 * HINT: Implementează BFS cu queue
 * HINT: Gestionează nodurile vizitate
 * 
 * Exemplu:
 * Input: Graph cu adjacency matrix
 * Output: Parcurgere BFS completă
 */
    public static void exercitiu1() {
        // TODO: Implementează BFS pentru adjacency matrix
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: BFS Complet - Adjacency List
 * ============================================
 * 
 * Scrie o implementare completă a BFS pentru un graph
 * reprezentat cu adjacency list.
 * 
 * HINT: Parcurge lista de vecini pentru fiecare nod
 * 
 * Exemplu:
 * Input: Graph cu adjacency list
 * Output: Parcurgere BFS completă
 */
    public static void exercitiu2() {
        // TODO: Implementează BFS pentru adjacency list
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: BFS cu Parent Tracking
 * ============================================
 * 
 * Scrie o funcție care ține evidența părinților în timpul BFS.
 * 
 * HINT: Stochează părintele fiecărui nod
 * HINT: Permite reconstruirea căilor
 * 
 * Exemplu:
 * Input: Graph
 * Output: Parent array pentru fiecare nod
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția BFSWithParent
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: BFS Shortest Path
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai scurt drum între două noduri
 * folosind BFS.
 * 
 * HINT: BFS găsește automat cel mai scurt drum în grafuri neponderate
 * HINT: Reconstruiește calea folosind parent array
 * 
 * Exemplu:
 * Input: Graph, start, end
 * Output: Cel mai scurt drum
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția BFSShortestPath
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: BFS cu Componente Conexe
 * ============================================
 * 
 * Scrie o funcție care găsește toate componentele conexe folosind BFS.
 * 
 * HINT: Apelează BFS pentru fiecare nod nevizitat
 * HINT: Fiecare apel BFS găsește o componentă conexă
 * 
 * Exemplu:
 * Input: Graph
 * Output: Numărul de componente conexe și nodurile din fiecare
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția findConnectedComponentsBFS
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 107 - Graph: BFS Implementare ===\n\n");
    
    System.out.println("Exercițiu 1: BFS Complet - Adjacency Matrix\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: BFS Complet - Adjacency List\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: BFS cu Parent Tracking\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: BFS Shortest Path\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: BFS cu Componente Conexe\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
