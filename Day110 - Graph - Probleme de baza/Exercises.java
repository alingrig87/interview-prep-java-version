import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 110 - Graph: Probleme de Bază
  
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

/* ============================================
 * EXERCIȚIU 1: Numărare Noduri și Muchii
 * ============================================
 * 
 * Scrie funcții care numără nodurile și muchiile dintr-un graph.
 * 
 * HINT: Numărul de noduri = numVertices
 * HINT: Numărul de muchii = suma elementelor din matrice / 2 (neorientat)
 * 
 * Exemplu:
 * Input: Graph
 * Output: Număr noduri și muchii
 */
    public static void exercitiu1() {
        // TODO: Scrie funcțiile countVertices și countEdges
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 2: Verificare Graph Complet
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un graph este complet
 * (fiecare nod este conectat cu toate celelalte).
 * 
 * HINT: Graph complet = fiecare nod are gradul (V-1)
 * 
 * Exemplu:
 * Input: Graph
 * Output: 1 (complet) sau 0 (nu este complet)
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția isComplete
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Calculare Grad Nod
 * ============================================
 * 
 * Scrie o funcție care calculează gradul unui nod (numărul de vecini).
 * 
 * HINT: Pentru graph neorientat, numără muchiile
 * HINT: Pentru graph orientat, calculează in-degree și out-degree
 * 
 * Exemplu:
 * Input: Graph și nod dat
 * Output: Gradul nodului
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția getDegree
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Verificare Graph Bipartit
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un graph este bipartit
 * (poate fi colorat cu 2 culori fără conflicte).
 * 
 * HINT: Folosește BFS sau DFS cu colorare
 * HINT: Dacă vecinii au aceeași culoare, nu este bipartit
 * 
 * Exemplu:
 * Input: Graph
 * Output: 1 (bipartit) sau 0 (nu este bipartit)
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția isBipartite
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Găsire Noduri Izolate
 * ============================================
 * 
 * Scrie o funcție care găsește toate nodurile izolate (fără muchii).
 * 
 * HINT: Nod izolat = grad 0
 * 
 * Exemplu:
 * Input: Graph
 * Output: Lista cu nodurile izolate
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția findIsolatedNodes
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 110 - Graph: Probleme de Bază ===\n\n");
    
    System.out.println("Exercițiu 1: Numărare Noduri și Muchii\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Verificare Graph Complet\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Calculare Grad Nod\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Verificare Graph Bipartit\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Găsire Noduri Izolate\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
