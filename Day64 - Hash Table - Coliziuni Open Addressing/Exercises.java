import java.util.HashSet;

public class Exercises {

/*
 * Day 64 - Hash Table: Coliziuni Open Addressing
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

#define DELETED -1
#define EMPTY -2

/* ============================================
 * EXERCIȚIU 1: Linear Probing
 * ============================================
 * 
 * Scrie funcțiile pentru hash table cu linear probing:
 * init, insert, search, delete.
 * 
 * HINT: La coliziune, verifică următoarea poziție: (hash + i) % TABLE_SIZE
 * HINT: Continuă până găsești o poziție liberă
 * 
 * Exemplu:
 * Input: insert(5, 10), insert(105, 20) (coliziune)
 * Output: Al doilea element găsește următoarea poziție liberă
 */
    public static void exercitiu1() {
        // TODO: Implementează linear probing
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 2: Quadratic Probing
 * ============================================
 * 
 * Scrie funcțiile pentru hash table cu quadratic probing.
 * 
 * HINT: La coliziune, verifică: (hash + i*i) % TABLE_SIZE
 * HINT: Evită clustering-ul de la linear probing
 * 
 * Exemplu:
 * Input: insert cu coliziuni
 * Output: Elemente plasate folosind quadratic probing
 */
    public static void exercitiu2() {
        // TODO: Implementează quadratic probing
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 3: Double Hashing
 * ============================================
 * 
 * Scrie funcțiile pentru hash table cu double hashing.
 * 
 * HINT: Folosește două funcții hash: h1(k) și h2(k)
 * HINT: La coliziune: (h1(k) + i * h2(k)) % TABLE_SIZE
 * 
 * Exemplu:
 * Input: insert cu coliziuni
 * Output: Elemente plasate folosind double hashing
 */
    public static void exercitiu3() {
        // TODO: Implementează double hashing
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 4: Comparare Metode Open Addressing
 * ============================================
 * 
 * Scrie o funcție care compară performanța diferitelor metode
 * de open addressing.
 * 
 * HINT: Testează linear, quadratic și double hashing
 * HINT: Măsoară numărul de probe-uri necesare
 * 
 * Exemplu:
 * Input: Set de chei de test
 * Output: Comparație performanță
 */
    public static void exercitiu4() {
        // TODO: Implementează comparația
        // TODO: Testează și afișează rezultatele
}

/* ============================================
 * EXERCIȚIU 5: Rehashing pentru Open Addressing
 * ============================================
 * 
 * Scrie o funcție care rehash-ează hash table-ul cu open addressing.
 * 
 * HINT: Similar cu chaining, dar folosește open addressing
 * HINT: Reinserează toate elementele în noul tabel
 * 
 * Exemplu:
 * Input: Hash table cu load factor > 0.75
 * Output: Hash table rehash-at
 */
    public static void exercitiu5() {
        // TODO: Implementează rehashing pentru open addressing
        // TODO: Testează funcționalitatea
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 64 - Hash Table: Coliziuni Open Addressing ===\n\n");
    
    System.out.println("Exercițiu 1: Linear Probing\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Quadratic Probing\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Double Hashing\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Comparare Metode Open Addressing\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Rehashing pentru Open Addressing\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
