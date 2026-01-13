import java.util.ArrayList;
import java.util.Arrays;
import java.util.Stack;

public class Exercises {

/*
 * Day 109 - Graph: Detectare Ciclu
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class Graph {
    int numVertices;
    int** matrix;
    int* visited;
    int* recStack;
};

/* ============================================
 * EXERCIȚIU 1: Detectare Ciclu - Graph Dirijat (DFS)
 * ============================================
 * 
 * Scrie o funcție care detectează dacă un graph dirijat are ciclu folosind DFS.
 * 
 * HINT: Folosește recursion stack pentru a detecta back edges
 * HINT: Dacă un nod este în recursion stack și este vizitat din nou, există ciclu
 * 
 * Exemplu:
 * Input: Graph dirijat
 * Output: 1 (are ciclu) sau 0 (nu are ciclu)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția hasCycleDirected
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Detectare Ciclu - Graph Neorientat (DFS)
 * ============================================
 * 
 * Scrie o funcție care detectează dacă un graph neorientat are ciclu folosind DFS.
 * 
 * HINT: Dacă un vecin este vizitat și nu este părintele, există ciclu
 * 
 * Exemplu:
 * Input: Graph neorientat
 * Output: 1 (are ciclu) sau 0 (nu are ciclu)
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția hasCycleUndirected
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Găsire Toate Ciclurile
 * ============================================
 * 
 * Scrie o funcție care găsește toate ciclurile dintr-un graph.
 * 
 * HINT: Modifică algoritmul de detectare pentru a colecta toate ciclurile
 * 
 * Exemplu:
 * Input: Graph
 * Output: Lista cu toate ciclurile
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția findAllCycles
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Detectare Ciclu cu Union-Find
 * ============================================
 * 
 * Scrie o funcție care detectează ciclu folosind Union-Find (pentru graph neorientat).
 * 
 * HINT: Pentru fiecare muchie, verifică dacă nodurile sunt în același set
 * HINT: Dacă da, există ciclu
 * 
 * Exemplu:
 * Input: Graph neorientat
 * Output: 1 (are ciclu) sau 0
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția hasCycleUnionFind
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Găsire Lungime Ciclu
 * ============================================
 * 
 * Scrie o funcție care găsește lungimea celui mai scurt ciclu într-un graph.
 * 
 * HINT: Pentru fiecare nod, folosește BFS pentru a găsi cel mai scurt ciclu
 * 
 * Exemplu:
 * Input: Graph
 * Output: Lungimea celui mai scurt ciclu
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția shortestCycleLength
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 109 - Graph: Detectare Ciclu ===\n\n");
    
    System.out.println("Exercițiu 1: Detectare Ciclu - Graph Dirijat (DFS)\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Detectare Ciclu - Graph Neorientat (DFS)\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Găsire Toate Ciclurile\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Detectare Ciclu cu Union-Find\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Găsire Lungime Ciclu\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
