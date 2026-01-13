import java.util.HashSet;

public class Exercises {

/*
 * Day 71 - Set: Introducere Concept
  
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
 * EXERCIȚIU 1: Inițializare Set
 * ============================================
 * 
 * Scrie o funcție care inițializează un set gol.
 * 
 * HINT: Setează toate bucket-urile la NULL și size = 0
 * 
 * Exemplu:
 * Input: set
 * Output: set inițializat
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția initSet
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Adăugare Element în Set
 * ============================================
 * 
 * Scrie o funcție care adaugă un element în set (dacă nu există deja).
 * 
 * HINT: Verifică dacă elementul există
 * HINT: Dacă nu există, adaugă-l folosind hash table
 * 
 * Exemplu:
 * Input: add(5), add(3), add(5)
 * Output: Set conține {5, 3} (fără duplicate)
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția add
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Verificare Existență Element
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un element există în set.
 * 
 * HINT: Folosește hash table pentru căutare O(1)
 * 
 * Exemplu:
 * Input: contains(5)
 * Output: 1 (dacă există) sau 0 (dacă nu există)
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția contains
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Ștergere Element din Set
 * ============================================
 * 
 * Scrie o funcție care șterge un element din set.
 * 
 * HINT: Găsește elementul folosind hash
 * HINT: Șterge-l din lista corespunzătoare
 * 
 * Exemplu:
 * Input: remove(5)
 * Output: Element șters din set
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția remove
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Size și IsEmpty
 * ============================================
 * 
 * Scrie funcții care returnează dimensiunea set-ului și verifică dacă este gol.
 * 
 * HINT: size() returnează câmpul size
 * HINT: isEmpty() verifică dacă size == 0
 * 
 * Exemplu:
 * Input: Set cu 3 elemente
 * Output: size() = 3, isEmpty() = 0
 */
    public static void exercitiu5() {
        // TODO: Scrie funcțiile size și isEmpty
        // TODO: Testează funcțiile
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 71 - Set: Introducere Concept ===\n\n");
    
    System.out.println("Exercițiu 1: Inițializare Set\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Adăugare Element în Set\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Verificare Existență Element\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Ștergere Element din Set\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Size și IsEmpty\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
