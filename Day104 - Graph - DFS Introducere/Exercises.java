import java.util.Stack;

public class Exercises {

/*
 * Day 104 - Graph: DFS Introducere
  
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
 * EXERCIȚIU 1: DFS Recursiv - Implementare de Bază
 * ============================================
 * 
 * Scrie o funcție care parcurge un graph folosind DFS recursiv.
 * 
 * HINT: Marchează nodul ca vizitat
 * HINT: Apelează recursiv pentru toți vecinii nevizitați
 * 
 * Exemplu:
 * Input: Graph și nod de start
 * Output: Parcurgere DFS
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția DFS
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: DFS Iterativ cu Stack
 * ============================================
 * 
 * Scrie o funcție care parcurge un graph folosind DFS iterativ cu stack.
 * 
 * HINT: Folosește stack pentru a simula recursivitatea
 * HINT: Push nodul de start, apoi procesează până stack-ul este gol
 * 
 * Exemplu:
 * Input: Graph și nod de start
 * Output: Parcurgere DFS iterativă
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția DFSIterative
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: DFS cu Return Path
 * ============================================
 * 
 * Scrie o funcție care parcurge graph-ul cu DFS și returnează calea.
 * 
 * HINT: Ține minte calea în timpul parcurgerii
 * 
 * Exemplu:
 * Input: Graph și nod de start
 * Output: Calea parcursă
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția DFSPath
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: DFS pentru Toate Nodurile
 * ============================================
 * 
 * Scrie o funcție care parcurge toate nodurile unui graph folosind DFS
 * (chiar dacă graph-ul nu este conectat).
 * 
 * HINT: Apelează DFS pentru fiecare nod nevizitat
 * 
 * Exemplu:
 * Input: Graph
 * Output: Toate nodurile parcurse
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția DFSAll
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: DFS cu Timestamp (Discovery/Finish)
 * ============================================
 * 
 * Scrie o funcție care calculează timpul de discovery și finish
 * pentru fiecare nod în DFS.
 * 
 * HINT: Incrementează un contor la începutul și sfârșitul vizitării
 * 
 * Exemplu:
 * Input: Graph
 * Output: Timestamp-uri pentru fiecare nod
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția DFSWithTimestamp
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 104 - Graph: DFS Introducere ===\n\n");
    
    System.out.println("Exercițiu 1: DFS Recursiv - Implementare de Bază\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: DFS Iterativ cu Stack\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: DFS cu Return Path\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: DFS pentru Toate Nodurile\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: DFS cu Timestamp (Discovery/Finish)\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
