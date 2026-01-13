import java.util.HashSet;

public class Exercises {

/*
 * Day 98 - Probleme Mixte: Hash Tables și Sets
  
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
 * EXERCIȚIU 1: Two Sum cu Hash Table
 * ============================================
 * 
 * Scrie o funcție care găsește doi indici cu suma țintă folosind hash table.
 * 
 * HINT: Parcurge array-ul și pentru fiecare element, verifică dacă
 *       target - element există în hash table
 * 
 * Exemplu:
 * Input: arr = [2, 7, 11, 15], target = 9
 * Output: (0, 1)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția twoSum
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Group Anagrams
 * ============================================
 * 
 * Scrie o funcție care grupează string-uri care sunt anagrame.
 * 
 * HINT: Folosește hash table cu cheia = string sortat
 * 
 * Exemplu:
 * Input: ["eat", "tea", "tan", "ate", "nat", "bat"]
 * Output: [["eat","tea","ate"], ["tan","nat"], ["bat"]]
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția groupAnagrams
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Longest Consecutive Sequence
 * ============================================
 * 
 * Scrie o funcție care găsește lungimea celei mai lungi secvențe consecutive.
 * 
 * HINT: Folosește hash set pentru verificare rapidă
 * HINT: Pentru fiecare element, extinde secvența
 * 
 * Exemplu:
 * Input: arr = [100, 4, 200, 1, 3, 2]
 * Output: 4 (secvența [1, 2, 3, 4])
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția longestConsecutive
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Contains Duplicate
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un array conține duplicate folosind set.
 * 
 * HINT: Adaugă elementele în set și verifică duplicatele
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 1]
 * Output: 1 (are duplicate)
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția containsDuplicate
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Intersection of Two Arrays
 * ============================================
 * 
 * Scrie o funcție care găsește intersecția a două array-uri folosind set.
 * 
 * HINT: Adaugă elementele primului array în set
 * HINT: Verifică care elemente din al doilea array sunt în set
 * 
 * Exemplu:
 * Input: arr1 = [1, 2, 2, 1], arr2 = [2, 2]
 * Output: [2]
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția intersection
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 98 - Probleme Mixte: Hash Tables și Sets ===\n\n");
    
    System.out.println("Exercițiu 1: Two Sum cu Hash Table\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Group Anagrams\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Longest Consecutive Sequence\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Contains Duplicate\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Intersection of Two Arrays\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
