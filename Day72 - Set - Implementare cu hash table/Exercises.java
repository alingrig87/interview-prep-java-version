import java.util.HashSet;

public class Exercises {

/*
 * Day 72 - Set: Implementare cu Hash Table
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class SetNode {
    int data;
    SetNode next;
};

class Set {
    SetNode buckets[TABLE_SIZE];
    int size;
};

/* ============================================
 * EXERCIȚIU 1: Implementare Completă Set cu Hash Table
 * ============================================
 * 
 * Scrie o implementare completă a unui set folosind hash table:
 * init, add, remove, contains, size, isEmpty.
 * 
 * HINT: Folosește chaining pentru rezolvarea coliziunilor
 * HINT: Implementează toate operațiile de bază
 * 
 * Exemplu:
 * Input: add(1), add(2), contains(1), remove(1)
 * Output: Set funcțional
 */
    public static void exercitiu1() {
        // TODO: Implementează set complet
        // TODO: Testează toate operațiile
}

/* ============================================
 * EXERCIȚIU 2: Set cu Auto-Rehashing
 * ============================================
 * 
 * Scrie o implementare care rehash-ează automat când load factor-ul
 * depășește un prag.
 * 
 * HINT: Verifică load factor la fiecare add
 * HINT: Dacă > 0.75, rehash-ează
 * 
 * Exemplu:
 * Input: Add multiple elemente
 * Output: Rehashing automat când este necesar
 */
    public static void exercitiu2() {
        // TODO: Implementează auto-rehashing
        // TODO: Testează funcționalitatea
}

/* ============================================
 * EXERCIȚIU 3: Set pentru String-uri
 * ============================================
 * 
 * Scrie o implementare de set care stochează string-uri.
 * 
 * HINT: Folosește funcție hash pentru string-uri
 * HINT: Stochează string-urile în noduri
 * 
 * Exemplu:
 * Input: add("hello"), add("world"), contains("hello")
 * Output: Set funcțional pentru string-uri
 */
    public static void exercitiu3() {
        // TODO: Implementează set pentru string-uri
        // TODO: Testează funcționalitatea
}

/* ============================================
 * EXERCIȚIU 4: Display Set
 * ============================================
 * 
 * Scrie o funcție care afișează toate elementele din set.
 * 
 * HINT: Parcurge toate bucket-urile și liste-le
 * 
 * Exemplu:
 * Input: Set cu elemente
 * Output: Toate elementele afișate
 */
    public static void exercitiu4() {
        // TODO: Implementează display
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Clear Set
 * ============================================
 * 
 * Scrie o funcție care șterge toate elementele din set.
 * 
 * HINT: Parcurge toate bucket-urile și eliberează listele
 * HINT: Resetează size la 0
 * 
 * Exemplu:
 * Input: Set cu elemente
 * Output: Set gol
 */
    public static void exercitiu5() {
        // TODO: Implementează clear
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 72 - Set: Implementare cu Hash Table ===\n\n");
    
    System.out.println("Exercițiu 1: Implementare Completă Set cu Hash Table\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Set cu Auto-Rehashing\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Set pentru String-uri\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Display Set\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Clear Set\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
