import java.util.Queue;
import java.util.LinkedList;

public class Exercises {

/*
 * Day 106 - Graph: BFS Introducere
  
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


    int front;
    int rear;
};

/* ============================================
 * EXERCIȚIU 1: BFS - Implementare de Bază
 * ============================================
 * 
 * Scrie o funcție care parcurge un graph folosind BFS.
 * 
 * HINT: Folosește queue pentru a parcurge nivel cu nivel
 * HINT: Marchează nodurile ca vizitate
 * 
 * Exemplu:
 * Input: Graph și nod de start
 * Output: Parcurgere BFS
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția BFS
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: BFS cu Level Tracking
 * ============================================
 * 
 * Scrie o funcție care parcurge graph-ul cu BFS și ține evidența nivelului.
 * 
 * HINT: Folosește marker sau numără elementele pe nivel
 * HINT: Incrementează nivelul la fiecare iterație
 * 
 * Exemplu:
 * Input: Graph și nod de start
 * Output: Noduri cu nivelurile lor
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția BFSWithLevel
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: BFS cu Return Path
 * ============================================
 * 
 * Scrie o funcție care parcurge graph-ul cu BFS și returnează calea.
 * 
 * HINT: Ține minte părintele fiecărui nod
 * HINT: Reconstruiește calea de la start la destinație
 * 
 * Exemplu:
 * Input: Graph, start, end
 * Output: Calea de la start la end
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția BFSPath
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: BFS pentru Toate Nodurile
 * ============================================
 * 
 * Scrie o funcție care parcurge toate nodurile unui graph folosind BFS
 * (chiar dacă graph-ul nu este conectat).
 * 
 * HINT: Apelează BFS pentru fiecare nod nevizitat
 * 
 * Exemplu:
 * Input: Graph
 * Output: Toate nodurile parcurse
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția BFSAll
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: BFS cu Distance Tracking
 * ============================================
 * 
 * Scrie o funcție care calculează distanța de la un nod de start
 * la toate celelalte noduri folosind BFS.
 * 
 * HINT: BFS găsește automat distanțele minime în grafuri neponderate
 * HINT: Incrementează distanța pentru fiecare nivel
 * 
 * Exemplu:
 * Input: Graph și nod de start
 * Output: Distanțe de la start la toate nodurile
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția BFSWithDistance
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 106 - Graph: BFS Introducere ===\n\n");
    
    System.out.println("Exercițiu 1: BFS - Implementare de Bază\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: BFS cu Level Tracking\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: BFS cu Return Path\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: BFS pentru Toate Nodurile\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: BFS cu Distance Tracking\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
