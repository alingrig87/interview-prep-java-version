import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class Exercises {

/*
 * Day 101 - Graph: Introducere Reprezentări
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Reprezentare Graph cu Adjacency Matrix
 * ============================================
 * 
 * Scrie o funcție care creează și inițializează un graph
 * folosind adjacency matrix.
 * 
 * HINT: Folosește matrice 2D pentru a reprezenta muchiile
 * HINT: matrix[i][j] = 1 dacă există muchie, 0 altfel
 * 
 * Exemplu:
 * Input: num_vertices = 4
 * Output: Matrice inițializată
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția createAdjacencyMatrix
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Reprezentare Graph cu Adjacency List
 * ============================================
 * 
 * Scrie o funcție care creează un graph folosind adjacency list.
 * 
 * HINT: Folosește array de liste înlănțuite
 * HINT: Fiecare listă conține vecinii unui nod
 * 
 * Exemplu:
 * Input: num_vertices = 4
 * Output: Array de liste inițializat
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția createAdjacencyList
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Adăugare Muchie - Adjacency Matrix
 * ============================================
 * 
 * Scrie o funcție care adaugă o muchie într-un graph reprezentat
 * cu adjacency matrix.
 * 
 * HINT: Setează matrix[u][v] = 1 (și matrix[v][u] = 1 pentru neorientat)
 * 
 * Exemplu:
 * Input: graph, u = 0, v = 1
 * Output: Muchie adăugată
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția addEdgeMatrix
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Adăugare Muchie - Adjacency List
 * ============================================
 * 
 * Scrie o funcție care adaugă o muchie într-un graph reprezentat
 * cu adjacency list.
 * 
 * HINT: Adaugă v în lista lui u (și u în lista lui v pentru neorientat)
 * 
 * Exemplu:
 * Input: graph, u = 0, v = 1
 * Output: Muchie adăugată
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția addEdgeList
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Comparare Reprezentări
 * ============================================
 * 
 * Scrie o funcție care compară spațiul și timpul necesar pentru
 * cele două reprezentări.
 * 
 * HINT: Compară complexitatea spațială și temporală
 * HINT: Matrix: O(V²) spațiu, O(1) pentru verificare muchie
 * HINT: List: O(V+E) spațiu, O(V) pentru verificare muchie
 * 
 * Exemplu:
 * Input: Graph cu V noduri și E muchii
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
    System.out.println("=== Day 101 - Graph: Introducere Reprezentări ===\n\n");
    
    System.out.println("Exercițiu 1: Reprezentare Graph cu Adjacency Matrix\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Reprezentare Graph cu Adjacency List\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Adăugare Muchie - Adjacency Matrix\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Adăugare Muchie - Adjacency List\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Comparare Reprezentări\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
