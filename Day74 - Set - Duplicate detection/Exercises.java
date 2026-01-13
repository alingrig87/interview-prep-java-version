import java.util.HashSet;

public class Exercises {

/*
 * Day 74 - Set: Duplicate Detection
  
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
 * EXERCIȚIU 1: Găsire Duplicate într-un Array
 * ============================================
 * 
 * Scrie o funcție care găsește toate duplicatele dintr-un array folosind set.
 * 
 * HINT: Parcurge array-ul și adaugă elementele în set
 * HINT: Dacă un element există deja, este duplicat
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 2, 4, 3]
 * Output: [2, 3]
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția findDuplicates
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Verificare Array cu Duplicate
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un array conține duplicate.
 * 
 * HINT: Folosește set pentru a verifica duplicatele rapid
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 2]
 * Output: 1 (are duplicate)
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția hasDuplicates
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Eliminare Duplicate din Array
 * ============================================
 * 
 * Scrie o funcție care elimină duplicatele dintr-un array folosind set.
 * 
 * HINT: Adaugă elementele în set și apoi reconstruiește array-ul
 * 
 * Exemplu:
 * Input: arr = [1, 2, 2, 3, 3, 4]
 * Output: [1, 2, 3, 4]
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția removeDuplicates
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Găsire Primul Duplicat
 * ============================================
 * 
 * Scrie o funcție care găsește primul element duplicat într-un array.
 * 
 * HINT: Parcurge array-ul și verifică în set
 * HINT: Returnează primul element care apare de două ori
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 2, 4, 3]
 * Output: 2 (primul duplicat)
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția findFirstDuplicate
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Numărare Aparții Duplicate
 * ============================================
 * 
 * Scrie o funcție care numără de câte ori apare fiecare element duplicat.
 * 
 * HINT: Folosește hash table pentru a număra frecvențele
 * HINT: Filtrează elementele cu frecvență > 1
 * 
 * Exemplu:
 * Input: arr = [1, 2, 2, 3, 3, 3]
 * Output: 2: 2 ori, 3: 3 ori
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția countDuplicateFrequencies
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 74 - Set: Duplicate Detection ===\n\n");
    
    System.out.println("Exercițiu 1: Găsire Duplicate într-un Array\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Verificare Array cu Duplicate\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Eliminare Duplicate din Array\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Găsire Primul Duplicat\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Numărare Aparții Duplicate\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
