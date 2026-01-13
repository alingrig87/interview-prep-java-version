import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 119 - Graph: Probleme Complexe
  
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
 * EXERCIȚIU 1: Critical Connections
 * ============================================
 * 
 * Scrie o funcție care găsește toate muchiile critice (bridge-uri)
 * într-un graph neorientat.
 * 
 * HINT: Folosește algoritmul lui Tarjan
 * HINT: O muchie este critică dacă eliminarea ei deconectează graph-ul
 * 
 * Exemplu:
 * Input: Graph neorientat
 * Output: Lista cu muchiile critice
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția findCriticalConnections
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Redundant Connection
 * ============================================
 * 
 * Scrie o funcție care găsește prima muchie redundantă care poate fi eliminată
 * pentru a face graph-ul un tree.
 * 
 * HINT: Folosește Union-Find pentru a detecta prima muchie care creează ciclu
 * 
 * Exemplu:
 * Input: Graph
 * Output: Muchia redundantă
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția findRedundantConnection
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Accounts Merge
 * ============================================
 * 
 * Scrie o funcție care combină conturile care au email-uri comune.
 * 
 * HINT: Construiește un graph unde nodurile sunt email-uri
 * HINT: Conturile cu email-uri comune sunt în aceeași componentă conexă
 * 
 * Exemplu:
 * Input: accounts = [["John","john@mail.com"],["John","johnny@mail.com"],["Mary","mary@mail.com"]]
 * Output: Conturi combinate
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția accountsMerge
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Evaluate Division
 * ============================================
 * 
 * Scrie o funcție care evaluează diviziuni reprezentate ca graph.
 * 
 * HINT: Construiește un graph ponderat
 * HINT: Folosește DFS pentru a găsi calea și calculează produsul
 * 
 * Exemplu:
 * Input: equations = [["a","b"],["b","c"]], values = [2.0,3.0], queries = [["a","c"]]
 * Output: [6.0]
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția calcEquation
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Clone Graph
 * ============================================
 * 
 * Scrie o funcție care clonează un graph (creează o copie completă).
 * 
 * HINT: Folosește DFS sau BFS pentru a parcurge graph-ul
 * HINT: Folosește hash map pentru a mapa nodurile vechi la cele noi
 * 
 * Exemplu:
 * Input: Graph
 * Output: Graph clonat
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția cloneGraph
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 119 - Graph: Probleme Complexe ===\n\n");
    
    System.out.println("Exercițiu 1: Critical Connections\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Redundant Connection\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Accounts Merge\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Evaluate Division\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Clone Graph\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
