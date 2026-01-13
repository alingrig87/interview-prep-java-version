public class Exercises {

/*
 * Day 108 - Graph: DFS vs BFS Comparație
  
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
 * EXERCIȚIU 1: Comparare Ordine Parcurgere
 * ============================================
 * 
 * Scrie funcții care parcurg același graph cu DFS și BFS
 * și compară ordinea de parcurgere.
 * 
 * HINT: Implementează ambele metode
 * HINT: Afișează ordinea pentru comparație
 * 
 * Exemplu:
 * Input: Graph
 * Output: Ordinea DFS vs BFS
 */
    public static void exercitiu1() {
        // TODO: Implementează și compară DFS vs BFS
        // TODO: Testează și afișează rezultatele
}

/* ============================================
 * EXERCIȚIU 2: Comparare Performanță
 * ============================================
 * 
 * Scrie o funcție care compară performanța DFS și BFS
 * pe același graph.
 * 
 * HINT: Măsoară timpul de execuție pentru ambele
 * HINT: Compară numărul de noduri vizitate
 * 
 * Exemplu:
 * Input: Graph
 * Output: Comparație performanță
 */
    public static void exercitiu2() {
        // TODO: Implementează comparația performanță
        // TODO: Testează și afișează rezultatele
}

/* ============================================
 * EXERCIȚIU 3: Cazuri de Utilizare
 * ============================================
 * 
 * Scrie funcții care demonstrează când să folosești DFS vs BFS.
 * 
 * HINT: DFS pentru: detectare ciclu, topologic sort, path finding
 * HINT: BFS pentru: shortest path, level order, minimum spanning tree
 * 
 * Exemplu:
 * Input: Diferite scenarii
 * Output: Recomandări pentru fiecare metodă
 */
    public static void exercitiu3() {
        // TODO: Implementează exemple pentru fiecare caz
        // TODO: Testează și explică
}

/* ============================================
 * EXERCIȚIU 4: Comparare Memorie Utilizată
 * ============================================
 * 
 * Scrie o funcție care compară memoria utilizată de DFS și BFS.
 * 
 * HINT: DFS folosește stack (call stack sau explicit)
 * HINT: BFS folosește queue
 * HINT: Compară dimensiunea maximă a structurilor
 * 
 * Exemplu:
 * Input: Graph
 * Output: Comparație memorie
 */
    public static void exercitiu4() {
        // TODO: Implementează comparația memorie
        // TODO: Testează și afișează rezultatele
}

/* ============================================
 * EXERCIȚIU 5: Hybrid Approach
 * ============================================
 * 
 * Scrie o funcție care combină DFS și BFS pentru rezolvarea
 * unei probleme complexe.
 * 
 * HINT: Folosește ambele metode în scenarii diferite
 * 
 * Exemplu:
 * Input: Problemă complexă
 * Output: Rezolvare folosind ambele metode
 */
    public static void exercitiu5() {
        // TODO: Implementează hybrid approach
        // TODO: Testează funcționalitatea
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 108 - Graph: DFS vs BFS Comparație ===\n\n");
    
    System.out.println("Exercițiu 1: Comparare Ordine Parcurgere\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Comparare Performanță\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Cazuri de Utilizare\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Comparare Memorie Utilizată\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Hybrid Approach\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
