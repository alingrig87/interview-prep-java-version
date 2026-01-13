public class Exercises {

/*
 * Day 65 - Hash Table: Implementare Simplă
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class HashNode {
    int key;
    int value;
    HashNode next;
};

class HashTable {
    HashNode buckets[TABLE_SIZE];
    int size;
};

/* ============================================
 * EXERCIȚIU 1: Implementare Completă Hash Table
 * ============================================
 * 
 * Scrie o implementare completă a unui hash table cu toate operațiile:
 * init, insert, search, delete, size, isEmpty.
 * 
 * HINT: Folosește chaining pentru rezolvarea coliziunilor
 * HINT: Implementează toate operațiile de bază
 * 
 * Exemplu:
 * Input: insert(1, 10), insert(2, 20), search(1)
 * Output: value = 10
 */
    public static void exercitiu1() {
        // TODO: Implementează hash table complet
        // TODO: Testează toate operațiile
}

/* ============================================
 * EXERCIȚIU 2: Hash Table pentru String-uri
 * ============================================
 * 
 * Scrie o implementare de hash table care folosește string-uri ca chei.
 * 
 * HINT: Folosește funcție hash pentru string-uri (djb2)
 * HINT: Stochează string-urile în noduri
 * 
 * Exemplu:
 * Input: insert("name", "John"), search("name")
 * Output: "John"
 */
    public static void exercitiu2() {
        // TODO: Implementează hash table pentru string-uri
        // TODO: Testează funcționalitatea
}

/* ============================================
 * EXERCIȚIU 3: Display Hash Table
 * ============================================
 * 
 * Scrie o funcție care afișează toate elementele din hash table.
 * 
 * HINT: Parcurge toate bucket-urile și liste-le
 * 
 * Exemplu:
 * Input: Hash table cu elemente
 * Output: Toate perechile (key, value) afișate
 */
    public static void exercitiu3() {
        // TODO: Implementează display
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Clear Hash Table
 * ============================================
 * 
 * Scrie o funcție care șterge toate elementele din hash table.
 * 
 * HINT: Parcurge toate bucket-urile și eliberează listele
 * HINT: Resetează size la 0
 * 
 * Exemplu:
 * Input: Hash table cu elemente
 * Output: Hash table gol
 */
    public static void exercitiu4() {
        // TODO: Implementează clear
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Hash Table cu Auto-Rehashing
 * ============================================
 * 
 * Scrie o implementare care rehash-ează automat când load factor-ul
 * depășește un prag.
 * 
 * HINT: Verifică load factor la fiecare insert
 * HINT: Dacă > 0.75, rehash-ează
 * 
 * Exemplu:
 * Input: Insert multiple elemente
 * Output: Rehashing automat când este necesar
 */
    public static void exercitiu5() {
        // TODO: Implementează auto-rehashing
        // TODO: Testează funcționalitatea
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 65 - Hash Table: Implementare Simplă ===\n\n");
    
    System.out.println("Exercițiu 1: Implementare Completă Hash Table\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Hash Table pentru String-uri\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Display Hash Table\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Clear Hash Table\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Hash Table cu Auto-Rehashing\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
