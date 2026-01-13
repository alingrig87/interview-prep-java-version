import java.util.Queue;
import java.util.LinkedList;

public class Exercises {

/*
 * Day 55 - Queue: BFS Introducere
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */


    int front;
    int rear;
};

/* ============================================
 * EXERCIȚIU 1: BFS pe Array 1D
 * ============================================
 * 
 * Scrie o funcție care parcurge un array 1D folosind BFS
 * (deși nu are sens pentru array, este pentru înțelegere).
 * 
 * HINT: Folosește queue pentru a parcurge elementele
 * HINT: Adaugă elemente în queue și procesează-le
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5]
 * Output: Parcurgere BFS: 1, 2, 3, 4, 5
 */
    public static void exercitiu1() {
        // TODO: Implementează BFS pe array
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: BFS pe Matrice 2D
 * ============================================
 * 
 * Scrie o funcție care parcurge o matrice 2D folosind BFS
 * pornind de la o poziție dată.
 * 
 * HINT: Folosește queue pentru a stoca pozițiile (i, j)
 * HINT: Procesează vecinii (sus, jos, stânga, dreapta)
 * 
 * Exemplu:
 * Input: matrix 3x3, start = (0, 0)
 * Output: Parcurgere BFS a matricei
 */
    public static void exercitiu2() {
        // TODO: Implementează BFS pe matrice
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: BFS cu Level Tracking
 * ============================================
 * 
 * Scrie o funcție care parcurge folosind BFS și ține evidența
 * nivelului fiecărui nod.
 * 
 * HINT: Adaugă informație despre nivel în queue
 * HINT: Incrementează nivelul pentru vecini
 * 
 * Exemplu:
 * Input: Graful de start
 * Output: Noduri cu nivelurile lor
 */
    public static void exercitiu3() {
        // TODO: Implementează BFS cu level tracking
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: BFS Shortest Path (Unweighted)
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai scurt drum între două noduri
 * într-un graf neponderat folosind BFS.
 * 
 * HINT: BFS găsește automat cel mai scurt drum în grafuri neponderate
 * HINT: Ține minte distanța de la start la fiecare nod
 * 
 * Exemplu:
 * Input: Graful, start, end
 * Output: Lungimea celui mai scurt drum
 */
    public static void exercitiu4() {
        // TODO: Implementează BFS shortest path
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: BFS pe Grid cu Obstacole
 * ============================================
 * 
 * Scrie o funcție care parcurge un grid cu obstacole folosind BFS
 * și găsește drumul de la start la destinație.
 * 
 * HINT: Marchează obstacolele ca nevizitabile
 * HINT: Folosește BFS pentru a găsi drumul
 * 
 * Exemplu:
 * Input: Grid cu obstacole, start, end
 * Output: Drumul găsit sau -1 dacă nu există
 */
    public static void exercitiu5() {
        // TODO: Implementează BFS pe grid cu obstacole
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 55 - Queue: BFS Introducere ===\n\n");
    
    System.out.println("Exercițiu 1: BFS pe Array 1D\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: BFS pe Matrice 2D\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: BFS cu Level Tracking\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: BFS Shortest Path (Unweighted)\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: BFS pe Grid cu Obstacole\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
