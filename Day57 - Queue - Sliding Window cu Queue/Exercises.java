import java.util.Queue;
import java.util.LinkedList;

public class Exercises {

/*
 * Day 57 - Queue: Sliding Window cu Queue
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */


    int front;
    int rear;
};

/* ============================================
 * EXERCIȚIU 1: Sliding Window Maximum cu Queue
 * ============================================
 * 
 * Scrie o funcție care găsește maximul pentru fiecare window
 * de lungime k folosind queue (deque).
 * 
 * HINT: Folosește deque pentru a menține elementele în ordine descrescătoare
 * HINT: Elimină elemente mai mici când adaugi unul nou
 * 
 * Exemplu:
 * Input: arr = [1, 3, -1, -3, 5, 3, 6, 7], k = 3
 * Output: [3, 3, 5, 5, 6, 7]
 */
    public static void exercitiu1() {
        // TODO: Implementează sliding window maximum
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Sliding Window Minimum cu Queue
 * ============================================
 * 
 * Scrie o funcție care găsește minimul pentru fiecare window.
 * 
 * HINT: Similar cu maximum, dar menține ordine crescătoare
 * 
 * Exemplu:
 * Input: arr = [1, 3, -1, -3, 5, 3, 6, 7], k = 3
 * Output: [-1, -3, -3, -3, 3, 3]
 */
    public static void exercitiu2() {
        // TODO: Implementează sliding window minimum
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: First Negative in Window
 * ============================================
 * 
 * Scrie o funcție care găsește primul număr negativ în fiecare window.
 * 
 * HINT: Folosește queue pentru a ține minte numerele negative
 * HINT: Elimină elementele care ies din window
 * 
 * Exemplu:
 * Input: arr = [12, -1, -7, 8, -15, 30, 16, 28], k = 3
 * Output: [-1, -1, -7, -15, -15, 0]
 */
    public static void exercitiu3() {
        // TODO: Implementează first negative
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Sum of Minimums of Subarrays
 * ============================================
 * 
 * Scrie o funcție care calculează suma minimelor tuturor subarray-urilor
 * de lungime k.
 * 
 * HINT: Folosește sliding window minimum
 * HINT: Adună minimele pentru fiecare window
 * 
 * Exemplu:
 * Input: arr = [1, 3, -1, -3, 5, 3, 6, 7], k = 3
 * Output: Suma minimelor
 */
    public static void exercitiu4() {
        // TODO: Implementează sum of minimums
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Maximum of All Subarrays of Size K
 * ============================================
 * 
 * Scrie o funcție care găsește maximul pentru toate subarray-urile
 * de lungime k folosind queue optimizat.
 * 
 * HINT: Folosește deque pentru eficiență O(n)
 * 
 * Exemplu:
 * Input: arr = [1, 3, -1, -3, 5, 3, 6, 7], k = 3
 * Output: [3, 3, 5, 5, 6, 7]
 */
    public static void exercitiu5() {
        // TODO: Implementează maximum of subarrays
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 57 - Queue: Sliding Window cu Queue ===\n\n");
    
    System.out.println("Exercițiu 1: Sliding Window Maximum cu Queue\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Sliding Window Minimum cu Queue\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: First Negative in Window\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Sum of Minimums of Subarrays\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Maximum of All Subarrays of Size K\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
