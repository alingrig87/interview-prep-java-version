import java.util.HashSet;

public class Exercises {

/*
 * Day 73 - Set: Operații Union Intersection
  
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
 * EXERCIȚIU 1: Union Două Set-uri
 * ============================================
 * 
 * Scrie o funcție care returnează uniunea a două set-uri.
 * 
 * HINT: Adaugă toate elementele din ambele set-uri într-un set nou
 * HINT: Set-ul elimină automat duplicatele
 * 
 * Exemplu:
 * Input: set1 = {1, 2, 3}, set2 = {3, 4, 5}
 * Output: {1, 2, 3, 4, 5}
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția union
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Intersection Două Set-uri
 * ============================================
 * 
 * Scrie o funcție care returnează intersecția a două set-uri.
 * 
 * HINT: Parcurge un set și verifică dacă elementele există în celălalt
 * HINT: Adaugă doar elementele comune
 * 
 * Exemplu:
 * Input: set1 = {1, 2, 3}, set2 = {2, 3, 4}
 * Output: {2, 3}
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția intersection
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Difference Două Set-uri
 * ============================================
 * 
 * Scrie o funcție care returnează diferența a două set-uri (A - B).
 * 
 * HINT: Parcurge primul set și adaugă doar elementele care nu sunt în al doilea
 * 
 * Exemplu:
 * Input: set1 = {1, 2, 3}, set2 = {2, 3, 4}
 * Output: {1}
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția difference
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Symmetric Difference
 * ============================================
 * 
 * Scrie o funcție care returnează diferența simetrică (A Δ B = (A-B) ∪ (B-A)).
 * 
 * HINT: Elemente care sunt în A sau B, dar nu în ambele
 * 
 * Exemplu:
 * Input: set1 = {1, 2, 3}, set2 = {2, 3, 4}
 * Output: {1, 4}
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția symmetricDifference
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Subset Check
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un set este subset al altuia.
 * 
 * HINT: Verifică dacă toate elementele din primul set sunt în al doilea
 * 
 * Exemplu:
 * Input: set1 = {1, 2}, set2 = {1, 2, 3, 4}
 * Output: 1 (set1 este subset al set2)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția isSubset
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 73 - Set: Operații Union Intersection ===\n\n");
    
    System.out.println("Exercițiu 1: Union Două Set-uri\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Intersection Două Set-uri\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Difference Două Set-uri\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Symmetric Difference\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Subset Check\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
