import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 116 - Graph: Connected Components
  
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
 * EXERCIȚIU 1: Numărare Componente Conexe
 * ============================================
 * 
 * Scrie o funcție care numără câte componente conexe are un graph neorientat.
 * 
 * HINT: Apelează DFS sau BFS pentru fiecare nod nevizitat
 * HINT: Fiecare apel găsește o componentă conexă
 * 
 * Exemplu:
 * Input: Graph neorientat
 * Output: Numărul de componente conexe
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția countConnectedComponents
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Găsire Toate Componentele Conexe
 * ============================================
 * 
 * Scrie o funcție care găsește toate componentele conexe și nodurile din fiecare.
 * 
 * HINT: Colectează nodurile din fiecare componentă în timpul DFS/BFS
 * 
 * Exemplu:
 * Input: Graph
 * Output: Lista cu toate componentele conexe
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția findAllComponents
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Componentă Cea Mai Mare
 * ============================================
 * 
 * Scrie o funcție care găsește componenta conexă cu cele mai multe noduri.
 * 
 * HINT: Numără nodurile din fiecare componentă
 * HINT: Returnează componenta cu numărul maxim
 * 
 * Exemplu:
 * Input: Graph
 * Output: Componenta cea mai mare
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția largestComponent
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Strongly Connected Components (SCC)
 * ============================================
 * 
 * Scrie o funcție care găsește componentele tare conexe într-un graph dirijat.
 * 
 * HINT: Folosește algoritmul lui Kosaraju sau Tarjan
 * HINT: Kosaraju: DFS pe graph, apoi DFS pe graph transpus
 * 
 * Exemplu:
 * Input: Graph dirijat
 * Output: Toate componentele tare conexe
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția findSCC
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Verificare Conectivitate
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un graph este conectat
 * (are o singură componentă conexă).
 * 
 * HINT: Numără componentele conexe
 * HINT: Dacă numărul == 1, graph-ul este conectat
 * 
 * Exemplu:
 * Input: Graph
 * Output: 1 (conectat) sau 0 (nu este conectat)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția isConnected
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 116 - Graph: Connected Components ===\n\n");
    
    System.out.println("Exercițiu 1: Numărare Componente Conexe\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Găsire Toate Componentele Conexe\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Componentă Cea Mai Mare\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Strongly Connected Components (SCC)\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Verificare Conectivitate\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
