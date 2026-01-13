import java.util.Stack;

public class Exercises {

/*
 * Day 115 - Graph: Topological Sort
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class Graph {
    int numVertices;
    int** matrix;
    int* visited;
    int* inDegree;
};


    int top;
};

/* ============================================
 * EXERCIȚIU 1: Topological Sort - DFS
 * ============================================
 * 
 * Scrie o funcție care realizează topological sort folosind DFS.
 * 
 * HINT: Parcurge graph-ul cu DFS
 * HINT: Când un nod este complet procesat, adaugă-l în stack
 * HINT: Ordinea inversă a stack-ului este topological sort
 * 
 * Exemplu:
 * Input: Graph dirijat aciclic
 * Output: Ordinea topologică
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția topologicalSortDFS
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Topological Sort - Kahn's Algorithm
 * ============================================
 * 
 * Scrie o funcție care realizează topological sort folosind algoritmul lui Kahn.
 * 
 * HINT: Găsește nodurile cu in-degree 0
 * HINT: Elimină-le și decrementează in-degree-ul vecinilor
 * HINT: Repetă până când toate nodurile sunt procesate
 * 
 * Exemplu:
 * Input: Graph dirijat aciclic
 * Output: Ordinea topologică
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția topologicalSortKahn
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Verificare Graph Aciclic
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un graph dirijat este aciclic
 * folosind topological sort.
 * 
 * HINT: Dacă topological sort conține toate nodurile, graph-ul este aciclic
 * HINT: Dacă nu, există ciclu
 * 
 * Exemplu:
 * Input: Graph dirijat
 * Output: 1 (aciclic) sau 0 (are ciclu)
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția isAcyclic
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: All Topological Sorts
 * ============================================
 * 
 * Scrie o funcție care găsește toate ordinele topologice posibile.
 * 
 * HINT: Folosește backtracking
 * HINT: Pentru fiecare nod cu in-degree 0, încearcă să-l adaugi
 * 
 * Exemplu:
 * Input: Graph
 * Output: Toate ordinele topologice
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția allTopologicalSorts
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Course Schedule
 * ============================================
 * 
 * Scrie o funcție care verifică dacă este posibil să termine toate cursurile
 * (graph de dependențe, topological sort).
 * 
 * HINT: Verifică dacă graph-ul este aciclic
 * HINT: Dacă da, este posibil să termine toate cursurile
 * 
 * Exemplu:
 * Input: numCourses = 2, prerequisites = [[1,0]]
 * Output: 1 (posibil) sau 0 (imposibil)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția canFinish
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 115 - Graph: Topological Sort ===\n\n");
    
    System.out.println("Exercițiu 1: Topological Sort - DFS\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Topological Sort - Kahn's Algorithm\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Verificare Graph Aciclic\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: All Topological Sorts\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Course Schedule\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
