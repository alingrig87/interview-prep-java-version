import java.util.Queue;
import java.util.LinkedList;

public class Exercises {

/*
 * Day 112 - Graph: BFS Shortest Path Unweighted
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class Graph {
    int numVertices;
    int** matrix;
    int* visited;
    int* distance;
    int* parent;
};


    int front;
    int rear;
};

/* ============================================
 * EXERCIȚIU 1: BFS Shortest Path - Implementare
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai scurt drum între două noduri
 * folosind BFS.
 * 
 * HINT: BFS găsește automat cel mai scurt drum în grafuri neponderate
 * HINT: Ține minte distanța și părintele pentru fiecare nod
 * 
 * Exemplu:
 * Input: Graph, start = 0, end = 5
 * Output: Lungimea drumului și calea
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția BFSShortestPath
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Reconstruire Cale
 * ============================================
 * 
 * Scrie o funcție care reconstruiește calea de la start la end
 * folosind parent array.
 * 
 * HINT: Parcurge parent array de la end la start
 * HINT: Inversează calea pentru a obține ordinea corectă
 * 
 * Exemplu:
 * Input: Parent array, start, end
 * Output: Calea completă
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția reconstructPath
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Shortest Path to All Nodes
 * ============================================
 * 
 * Scrie o funcție care calculează distanța minimă de la un nod
 * la toate celelalte noduri.
 * 
 * HINT: Apelează BFS și returnează array-ul de distanțe
 * 
 * Exemplu:
 * Input: Graph și nod de start
 * Output: Array cu distanțe la toate nodurile
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția shortestPathToAll
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Multiple Shortest Paths
 * ============================================
 * 
 * Scrie o funcție care găsește toate căile de lungime minimă
 * între două noduri.
 * 
 * HINT: Modifică BFS pentru a colecta toate căile de lungime minimă
 * 
 * Exemplu:
 * Input: Graph, start, end
 * Output: Toate căile de lungime minimă
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția findAllShortestPaths
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Shortest Path în Grid
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai scurt drum într-un grid 2D
 * folosind BFS.
 * 
 * HINT: Tratează grid-ul ca graph
 * HINT: Vecinii sunt celulele adiacente (sus, jos, stânga, dreapta)
 * 
 * Exemplu:
 * Input: Grid și start, end
 * Output: Cel mai scurt drum
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția shortestPathGrid
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 112 - Graph: BFS Shortest Path Unweighted ===\n\n");
    
    System.out.println("Exercițiu 1: BFS Shortest Path - Implementare\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Reconstruire Cale\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Shortest Path to All Nodes\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Multiple Shortest Paths\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Shortest Path în Grid\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
