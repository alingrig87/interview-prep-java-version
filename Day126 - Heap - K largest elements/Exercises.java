public class Exercises {

/*
 * Day 126 - Heap: K Largest Elements
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class MinHeap {
    int* array;
    int size;
    int capacity;
};

/* ============================================
 * EXERCIȚIU 1: K Largest Elements - Min Heap
 * ============================================
 * 
 * Scrie o funcție care găsește k cele mai mari elemente folosind min heap.
 * 
 * HINT: Construiește min heap de dimensiune k
 * HINT: Păstrează doar k cele mai mari elemente
 * HINT: Dacă un element > min, înlocuiește min-ul
 * 
 * Exemplu:
 * Input: arr = [3, 1, 4, 2, 5], k = 3
 * Output: [3, 4, 5]
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția findKLargest
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: K Largest Elements - Max Heap
 * ============================================
 * 
 * Scrie o funcție care găsește k cele mai mari elemente folosind max heap.
 * 
 * HINT: Construiește max heap din toate elementele
 * HINT: Extrage k elemente
 * 
 * Exemplu:
 * Input: arr = [3, 1, 4, 2, 5], k = 3
 * Output: [5, 4, 3]
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția findKLargestMaxHeap
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: K Largest în Stream
 * ============================================
 * 
 * Scrie o funcție care menține k cele mai mari elemente dintr-un stream.
 * 
 * HINT: Folosește min heap de dimensiune k
 * HINT: La fiecare element nou, actualizează heap-ul
 * 
 * Exemplu:
 * Input: Stream de elemente, k = 3
 * Output: K cele mai mari la fiecare moment
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția kLargestInStream
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: K Largest cu Sortare
 * ============================================
 * 
 * Scrie o funcție care găsește k cele mai mari elemente folosind heap sort.
 * 
 * HINT: Construiește max heap
 * HINT: Extrage k elemente
 * 
 * Exemplu:
 * Input: arr = [3, 1, 4, 2, 5], k = 3
 * Output: [5, 4, 3]
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția findKLargestSorted
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Comparare Metode K Largest
 * ============================================
 * 
 * Scrie o funcție care compară diferitele metode de găsire a k celor mai mari.
 * 
 * HINT: Compară min heap, max heap, sortare
 * HINT: Compară complexitate și performanță
 * 
 * Exemplu:
 * Input: Array și k
 * Output: Comparație metode
 */
    public static void exercitiu5() {
        // TODO: Implementează comparația
        // TODO: Testează și afișează rezultatele
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 126 - Heap: K Largest Elements ===\n\n");
    
    System.out.println("Exercițiu 1: K Largest Elements - Min Heap\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: K Largest Elements - Max Heap\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: K Largest în Stream\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: K Largest cu Sortare\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Comparare Metode K Largest\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
