public class Exercises {

/*
 * Day 125 - Heap: Probleme de Bază
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class Heap {
    int* array;
    int size;
    int capacity;
};

/* ============================================
 * EXERCIȚIU 1: Find Kth Largest
 * ============================================
 * 
 * Scrie o funcție care găsește al k-lea cel mai mare element folosind heap.
 * 
 * HINT: Construiește min heap de dimensiune k
 * HINT: Păstrează doar k cele mai mari elemente
 * 
 * Exemplu:
 * Input: arr = [3, 1, 4, 2, 5], k = 2
 * Output: 4 (al 2-lea cel mai mare)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția findKthLargest
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Find Kth Smallest
 * ============================================
 * 
 * Scrie o funcție care găsește al k-lea cel mai mic element folosind heap.
 * 
 * HINT: Construiește max heap de dimensiune k
 * HINT: Păstrează doar k cele mai mici elemente
 * 
 * Exemplu:
 * Input: arr = [3, 1, 4, 2, 5], k = 2
 * Output: 2 (al 2-lea cel mai mic)
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția findKthSmallest
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Last Stone Weight
 * ============================================
 * 
 * Scrie o funcție care simulează jocul cu pietre (smashează cele mai mari două).
 * 
 * HINT: Folosește max heap
 * HINT: Extrage cele două maxime, calculează diferența, adaugă înapoi
 * 
 * Exemplu:
 * Input: stones = [2, 7, 4, 1, 8, 1]
 * Output: Greutatea ultimei pietre
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția lastStoneWeight
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: K Closest Points to Origin
 * ============================================
 * 
 * Scrie o funcție care găsește k cele mai apropiate puncte de origine.
 * 
 * HINT: Folosește max heap pentru a păstra k cele mai apropiate
 * HINT: Compară distanțele
 * 
 * Exemplu:
 * Input: points = [[1,3],[-2,2]], k = 1
 * Output: [[-2,2]]
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția kClosest
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Sort Characters By Frequency
 * ============================================
 * 
 * Scrie o funcție care sortează caracterele după frecvență folosind heap.
 * 
 * HINT: Numără frecvențele, folosește max heap sortat după frecvență
 * 
 * Exemplu:
 * Input: s = "tree"
 * Output: "eert" sau "eetr"
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția frequencySort
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 125 - Heap: Probleme de Bază ===\n\n");
    
    System.out.println("Exercițiu 1: Find Kth Largest\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Find Kth Smallest\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Last Stone Weight\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: K Closest Points to Origin\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Sort Characters By Frequency\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
