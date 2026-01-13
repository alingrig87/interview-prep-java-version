public class Exercises {

/*
 * Day 63 - Hash Table: Coliziuni Chaining
  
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

/* ============================================
 * EXERCIȚIU 1: Implementare Chaining Completă
 * ============================================
 * 
 * Scrie funcțiile complete pentru hash table cu chaining:
 * init, insert, search, delete.
 * 
 * HINT: Fiecare bucket este o listă înlănțuită
 * HINT: La coliziune, adaugă nodul la începutul listei
 * 
 * Exemplu:
 * Input: insert(5, 10), insert(105, 20) (coliziune dacă TABLE_SIZE = 100)
 * Output: Ambele perechi stocate corect
 */
    public static void exercitiu1() {
        // TODO: Implementează toate funcțiile cu chaining
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 2: Ștergere cu Chaining
 * ============================================
 * 
 * Scrie o funcție care șterge o pereche (key, value) din hash table.
 * 
 * HINT: Găsește bucket-ul folosind hash
 * HINT: Parcurge lista și șterge nodul cu cheia dată
 * 
 * Exemplu:
 * Input: key = 5
 * Output: Pereche ștearsă din hash table
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția delete
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Numărare Coliziuni
 * ============================================
 * 
 * Scrie o funcție care numără câte coliziuni sunt în hash table.
 * 
 * HINT: Parcurge toate bucket-urile
 * HINT: Numără bucket-urile cu mai mult de un element
 * 
 * Exemplu:
 * Input: Hash table cu coliziuni
 * Output: Numărul de coliziuni
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția countCollisions
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Load Factor
 * ============================================
 * 
 * Scrie o funcție care calculează load factor-ul hash table-ului.
 * 
 * HINT: load_factor = număr_elemente / TABLE_SIZE
 * 
 * Exemplu:
 * Input: Hash table cu 50 elemente, TABLE_SIZE = 100
 * Output: 0.5
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția calculateLoadFactor
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Rehashing
 * ============================================
 * 
 * Scrie o funcție care rehash-ează hash table-ul când load factor-ul
 * devine prea mare.
 * 
 * HINT: Creează un nou hash table mai mare
 * HINT: Reinserează toate elementele în noul tabel
 * 
 * Exemplu:
 * Input: Hash table cu load factor > 0.75
 * Output: Hash table rehash-at cu dimensiune dublă
 */
    public static void exercitiu5() {
        // TODO: Implementează rehashing
        // TODO: Testează funcționalitatea
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 63 - Hash Table: Coliziuni Chaining ===\n\n");
    
    System.out.println("Exercițiu 1: Implementare Chaining Completă\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Ștergere cu Chaining\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Numărare Coliziuni\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Load Factor\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Rehashing\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
