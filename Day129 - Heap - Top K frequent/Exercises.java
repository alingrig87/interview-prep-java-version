public class Exercises {

/*
 * Day 129 - Heap: Top K Frequent
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */


class MinHeap {
    FrequencyNode array;
    int size;
    int capacity;
};

/* ============================================
 * EXERCIȚIU 1: Top K Frequent Elements
 * ============================================
 * 
 * Scrie o funcție care găsește k elementele cu cea mai mare frecvență.
 * 
 * HINT: Numără frecvențele folosind hash table
 * HINT: Folosește min heap de dimensiune k sortat după frecvență
 * HINT: Păstrează doar k cele mai frecvente
 * 
 * Exemplu:
 * Input: arr = [1,1,1,2,2,3], k = 2
 * Output: [1, 2]
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția topKFrequent
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Top K Frequent Words
 * ============================================
 * 
 * Scrie o funcție care găsește k cuvintele cu cea mai mare frecvență.
 * 
 * HINT: Similar cu top K frequent elements, dar pentru string-uri
 * HINT: Folosește hash table pentru frecvențe
 * 
 * Exemplu:
 * Input: words = ["i","love","leetcode","i","love","coding"], k = 2
 * Output: ["i", "love"]
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția topKFrequentWords
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Top K Frequent Characters
 * ============================================
 * 
 * Scrie o funcție care găsește k caracterele cu cea mai mare frecvență.
 * 
 * HINT: Numără frecvențele caracterelor
 * HINT: Folosește min heap pentru a păstra k cele mai frecvente
 * 
 * Exemplu:
 * Input: s = "aabbcc", k = 2
 * Output: ['a', 'b'] sau ['a', 'c']
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția topKFrequentChars
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Top K Frequent cu Sortare
 * ============================================
 * 
 * Scrie o funcție care găsește top K frequent folosind sortare.
 * 
 * HINT: Numără frecvențele, sortează după frecvență, returnează top K
 * 
 * Exemplu:
 * Input: arr = [1,1,1,2,2,3], k = 2
 * Output: [1, 2]
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția topKFrequentSorted
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Comparare Metode Top K Frequent
 * ============================================
 * 
 * Scrie o funcție care compară heap vs sortare pentru top K frequent.
 * 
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
    System.out.println("=== Day 129 - Heap: Top K Frequent ===\n\n");
    
    System.out.println("Exercițiu 1: Top K Frequent Elements\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Top K Frequent Words\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Top K Frequent Characters\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Top K Frequent cu Sortare\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Comparare Metode Top K Frequent\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
