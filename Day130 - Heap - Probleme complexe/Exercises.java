public class Exercises {

/*
 * Day 130 - Heap: Probleme Complexe
  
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
 * EXERCIȚIU 1: Design Twitter
 * ============================================
 * 
 * Scrie o funcție care implementează funcționalitatea de feed Twitter
 * folosind heap (top K tweets recente).
 * 
 * HINT: Folosește min heap pentru a păstra K cele mai recente tweets
 * HINT: Timestamp pentru ordonare
 * 
 * Exemplu:
 * Input: Tweets și follow-uri
 * Output: Feed cu top K tweets
 */
    public static void exercitiu1() {
        // TODO: Implementează Twitter feed
        // TODO: Testează funcționalitatea
}

/* ============================================
 * EXERCIȚIU 2: Find Median from Data Stream
 * ============================================
 * 
 * Scrie o funcție care găsește mediana dintr-un stream de date folosind heap.
 * 
 * HINT: Folosește două heap-uri: max heap pentru jumătatea inferioară,
 *       min heap pentru jumătatea superioară
 * HINT: Median = top-ul heap-ului mai mare sau media celor două top-uri
 * 
 * Exemplu:
 * Input: Stream de numere
 * Output: Median la fiecare moment
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția findMedian
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Sliding Window Median
 * ============================================
 * 
 * Scrie o funcție care calculează mediana pentru fiecare window de lungime k.
 * 
 * HINT: Similar cu find median, dar șterge elementele vechi
 * HINT: Folosește două heap-uri
 * 
 * Exemplu:
 * Input: arr = [1,3,-1,-3,5,3,6,7], k = 3
 * Output: [1.0, -1.0, -1.0, 3.0, 5.0, 6.0]
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția medianSlidingWindow
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Reorganize String
 * ============================================
 * 
 * Scrie o funcție care reorganizează un string astfel încât
 * niciun caracter să nu fie adiacent cu același caracter.
 * 
 * HINT: Folosește max heap sortat după frecvență
 * HINT: Extrage cele două caractere cu frecvența cea mai mare
 * 
 * Exemplu:
 * Input: s = "aab"
 * Output: "aba"
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția reorganizeString
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Task Scheduler
 * ============================================
 * 
 * Scrie o funcție care programează task-uri cu cooldown period.
 * 
 * HINT: Folosește max heap pentru a alege task-ul cu cea mai mare frecvență
 * HINT: Respectă cooldown period
 * 
 * Exemplu:
 * Input: tasks = ["A","A","A","B","B","B"], n = 2
 * Output: Timpul minim necesar
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția leastInterval
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 130 - Heap: Probleme Complexe ===\n\n");
    
    System.out.println("Exercițiu 1: Design Twitter\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Find Median from Data Stream\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Sliding Window Median\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Reorganize String\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Task Scheduler\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
