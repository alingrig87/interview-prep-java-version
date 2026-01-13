public class Exercises {

/*
 * Day 111 - Graph: Shortest Path Concept
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

#define INF INT_MAX

class Graph {
    int numVertices;
    int** matrix;
};

/* ============================================
 * EXERCIȚIU 1: BFS Shortest Path (Unweighted)
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai scurt drum într-un graph neponderat
 * folosind BFS.
 * 
 * HINT: BFS găsește automat cel mai scurt drum în grafuri neponderate
 * HINT: Ține minte distanța de la start la fiecare nod
 * 
 * Exemplu:
 * Input: Graph neponderat, start, end
 * Output: Lungimea celui mai scurt drum
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția BFSShortestPath
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Concept Dijkstra (Teorie)
 * ============================================
 * 
 * Scrie o funcție care explică conceptul algoritmului Dijkstra
 * pentru shortest path în grafuri ponderate.
 * 
 * HINT: Folosește priority queue pentru a alege nodul cu distanța minimă
 * HINT: Relaxează muchiile adiacente
 * 
 * Exemplu:
 * Input: Graph ponderat
 * Output: Explicație și pași algoritm
 */
    public static void exercitiu2() {
        // TODO: Implementează și explică conceptul Dijkstra
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Bellman-Ford Concept
 * ============================================
 * 
 * Scrie o funcție care explică conceptul algoritmului Bellman-Ford
 * pentru shortest path (poate gestiona muchii negative).
 * 
 * HINT: Relaxează toate muchiile de (V-1) ori
 * HINT: Verifică dacă există cicluri negative
 * 
 * Exemplu:
 * Input: Graph cu muchii negative posibile
 * Output: Explicație și pași algoritm
 */
    public static void exercitiu3() {
        // TODO: Implementează și explică conceptul Bellman-Ford
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Floyd-Warshall Concept
 * ============================================
 * 
 * Scrie o funcție care explică conceptul algoritmului Floyd-Warshall
 * pentru shortest path între toate perechile de noduri.
 * 
 * HINT: Folosește dynamic programming
 * HINT: dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j])
 * 
 * Exemplu:
 * Input: Graph
 * Output: Matricea de distanțe între toate perechile
 */
    public static void exercitiu4() {
        // TODO: Implementează și explică conceptul Floyd-Warshall
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Comparare Algoritmi Shortest Path
 * ============================================
 * 
 * Scrie o funcție care compară diferiții algoritmi de shortest path.
 * 
 * HINT: Compară BFS, Dijkstra, Bellman-Ford, Floyd-Warshall
 * HINT: Compară complexitate, cazuri de utilizare
 * 
 * Exemplu:
 * Input: Diferite scenarii
 * Output: Comparație detaliată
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
    System.out.println("=== Day 111 - Graph: Shortest Path Concept ===\n\n");
    
    System.out.println("Exercițiu 1: BFS Shortest Path (Unweighted)\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Concept Dijkstra (Teorie)\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Bellman-Ford Concept\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Floyd-Warshall Concept\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Comparare Algoritmi Shortest Path\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
