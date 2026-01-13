public class Exercises {

/*
 * Day 114 - Graph: Probleme Shortest Path
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

#define INF INT_MAX

class Graph {
    int numVertices;
    int** matrix;
    int* distance;
};

/* ============================================
 * EXERCIȚIU 1: Network Delay Time
 * ============================================
 * 
 * Scrie o funcție care calculează timpul necesar pentru ca toate nodurile
 * să primească semnalul de la un nod sursă.
 * 
 * HINT: Folosește Dijkstra pentru a găsi distanțele
 * HINT: Returnează distanța maximă (timpul necesar pentru ultimul nod)
 * 
 * Exemplu:
 * Input: Graph, source = 0
 * Output: Timpul necesar pentru toate nodurile
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția networkDelayTime
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Cheapest Flights Within K Stops
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai ieftin zbor cu maximum k opriri.
 * 
 * HINT: Modifică Dijkstra pentru a ține cont de numărul de opriri
 * HINT: Verifică dacă numărul de opriri <= k
 * 
 * Exemplu:
 * Input: Graph, src, dst, k = 1
 * Output: Prețul celui mai ieftin zbor
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția findCheapestPrice
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Path With Minimum Effort
 * ============================================
 * 
 * Scrie o funcție care găsește calea cu efort minim într-un grid.
 * 
 * HINT: Efort = diferența maximă de înălțime pe cale
 * HINT: Folosește Dijkstra modificat
 * 
 * Exemplu:
 * Input: Grid cu înălțimi
 * Output: Efortul minim
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția minimumEffortPath
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Shortest Path în Grid cu Obstacole
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai scurt drum într-un grid
 * cu obstacole folosind BFS.
 * 
 * HINT: Tratează obstacolele ca noduri nevizitabile
 * HINT: Folosește BFS pentru shortest path
 * 
 * Exemplu:
 * Input: Grid cu obstacole, start, end
 * Output: Cel mai scurt drum
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția shortestPathWithObstacles
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Shortest Path cu Restricții
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai scurt drum cu restricții
 * (ex: nu poți trece prin anumite noduri).
 * 
 * HINT: Modifică algoritmul de shortest path pentru a evita nodurile interzise
 * 
 * Exemplu:
 * Input: Graph, start, end, noduri interzise
 * Output: Cel mai scurt drum evitând restricțiile
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția shortestPathWithRestrictions
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 114 - Graph: Probleme Shortest Path ===\n\n");
    
    System.out.println("Exercițiu 1: Network Delay Time\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Cheapest Flights Within K Stops\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Path With Minimum Effort\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Shortest Path în Grid cu Obstacole\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Shortest Path cu Restricții\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
