import java.util.HashSet;

public class Exercises {

/*
 * Day 75 - Set: Probleme Practice
  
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
 * EXERCIȚIU 1: Intersection of Two Arrays
 * ============================================
 * 
 * Scrie o funcție care găsește intersecția a două array-uri.
 * 
 * HINT: Adaugă elementele primului array în set
 * HINT: Verifică care elemente din al doilea array sunt în set
 * 
 * Exemplu:
 * Input: arr1 = [1, 2, 2, 1], arr2 = [2, 2]
 * Output: [2]
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția intersectionArrays
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Happy Number
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un număr este "happy"
 * (suma pătratelor cifrelor repetată ajunge la 1).
 * 
 * HINT: Folosește set pentru a detecta cicluri
 * HINT: Dacă un număr apare din nou, nu este happy
 * 
 * Exemplu:
 * Input: n = 19
 * Output: 1 (19 este happy: 1²+9²=82, 8²+2²=68, 6²+8²=100, 1²+0²+0²=1)
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția isHappy
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Contains Duplicate
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un array conține duplicate.
 * 
 * HINT: Folosește set pentru verificare rapidă
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 1]
 * Output: 1 (are duplicate)
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția containsDuplicate
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Single Number
 * ============================================
 * 
 * Scrie o funcție care găsește elementul care apare o singură dată
 * (toate celelalte apar de două ori).
 * 
 * HINT: Folosește XOR sau set pentru a găsi elementul unic
 * 
 * Exemplu:
 * Input: arr = [2, 2, 1]
 * Output: 1
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția singleNumber
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Missing Number
 * ============================================
 * 
 * Scrie o funcție care găsește numărul lipsă dintr-un array care conține
 * numere de la 0 la n (cu un număr lipsă).
 * 
 * HINT: Folosește set pentru a marca numerele prezente
 * HINT: Caută numărul care lipsește
 * 
 * Exemplu:
 * Input: arr = [3, 0, 1], n = 3
 * Output: 2
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția missingNumber
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 75 - Set: Probleme Practice ===\n\n");
    
    System.out.println("Exercițiu 1: Intersection of Two Arrays\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Happy Number\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Contains Duplicate\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Single Number\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Missing Number\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
