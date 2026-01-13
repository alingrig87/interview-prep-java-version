public class Exercises {

/*
 * Day 68 - Hash Table: Grouping Problems
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Group Anagrams
 * ============================================
 * 
 * Scrie o funcție care grupează string-uri care sunt anagrame.
 * 
 * HINT: Folosește hash table cu cheia = string sortat
 * HINT: Toate anagramele au aceeași cheie
 * 
 * Exemplu:
 * Input: ["eat", "tea", "tan", "ate", "nat", "bat"]
 * Output: [["eat","tea","ate"], ["tan","nat"], ["bat"]]
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția groupAnagrams
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Group by Sum
 * ============================================
 * 
 * Scrie o funcție care grupează elemente după suma lor.
 * 
 * HINT: Folosește hash table cu cheia = sumă
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], target sum = 5
 * Output: Grupuri cu suma 5
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția groupBySum
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Group by First Letter
 * ============================================
 * 
 * Scrie o funcție care grupează string-uri după prima literă.
 * 
 * HINT: Folosește hash table cu cheia = primul caracter
 * 
 * Exemplu:
 * Input: ["apple", "banana", "apricot", "blueberry"]
 * Output: Grupuri: a: [apple, apricot], b: [banana, blueberry]
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția groupByFirstLetter
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Group by Length
 * ============================================
 * 
 * Scrie o funcție care grupează string-uri după lungime.
 * 
 * HINT: Folosește hash table cu cheia = lungime
 * 
 * Exemplu:
 * Input: ["a", "bb", "ccc", "dd", "eee"]
 * Output: Grupuri: 1: [a], 2: [bb, dd], 3: [ccc, eee]
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția groupByLength
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Group by Custom Key
 * ============================================
 * 
 * Scrie o funcție generică care grupează elemente după o cheie custom.
 * 
 * HINT: Folosește funcție pentru a calcula cheia
 * HINT: Grupează elementele cu aceeași cheie
 * 
 * Exemplu:
 * Input: Elemente și funcție de cheie
 * Output: Grupuri după cheie
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția groupByCustomKey
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 68 - Hash Table: Grouping Problems ===\n\n");
    
    System.out.println("Exercițiu 1: Group Anagrams\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Group by Sum\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Group by First Letter\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Group by Length\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Group by Custom Key\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
