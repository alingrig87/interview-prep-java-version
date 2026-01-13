import java.util.HashSet;

public class Exercises {

/*
 * Day 103 - Graph: Adjacency Matrix Implementare
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class Graph {
    int numVertices;
    int** matrix;
};

/* ============================================
 * EXERCIȚIU 1: Creare Graph cu Adjacency Matrix
 * ============================================
 * 
 * Scrie o funcție care creează un graph cu num_vertices noduri.
 * 
 * HINT: Alocă memorie pentru matrice 2D
 * HINT: Inițializează toate elementele cu 0
 * 
 * Exemplu:
 * Input: num_vertices = 5
 * Output: Graph creat cu matrice 5x5
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția createGraph
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Adăugare Muchie
 * ============================================
 * 
 * Scrie o funcție care adaugă o muchie între două noduri.
 * 
 * HINT: Setează matrix[u][v] = 1
 * HINT: Pentru graph neorientat, setează și matrix[v][u] = 1
 * 
 * Exemplu:
 * Input: graph, u = 0, v = 1
 * Output: Muchie adăugată
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția addEdge
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Afișare Graph
 * ============================================
 * 
 * Scrie o funcție care afișează matricea de adiacență.
 * 
 * HINT: Parcurge matricea și afișează elementele
 * 
 * Exemplu:
 * Input: Graph
 * Output: Matricea de adiacență afișată
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția printGraph
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Ștergere Muchie
 * ============================================
 * 
 * Scrie o funcție care șterge o muchie între două noduri.
 * 
 * HINT: Setează matrix[u][v] = 0 (și matrix[v][u] = 0 pentru neorientat)
 * 
 * Exemplu:
 * Input: graph, u = 0, v = 1
 * Output: Muchie ștearsă
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția removeEdge
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Verificare Muchie
 * ============================================
 * 
 * Scrie o funcție care verifică dacă există o muchie între două noduri.
 * 
 * HINT: Returnează matrix[u][v]
 * 
 * Exemplu:
 * Input: graph, u = 0, v = 1
 * Output: 1 (există) sau 0 (nu există)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția hasEdge
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 103 - Graph: Adjacency Matrix Implementare ===\n\n");
    
    System.out.println("Exercițiu 1: Creare Graph cu Adjacency Matrix\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Adăugare Muchie\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Afișare Graph\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Ștergere Muchie\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Verificare Muchie\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
