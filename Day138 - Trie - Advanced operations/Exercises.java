import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 138 - Trie: Advanced Operations
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class TrieNode {
    TrieNode children[ALPHABET_SIZE];
    bool isEndOfWord;
    int count;
};

class Trie {
    TrieNode root;
};

/* ============================================
 * EXERCIȚIU 1: Count All Words în Trie
 * ============================================
 * 
 * Scrie o funcție care numără câte cuvinte sunt în Trie.
 * 
 * HINT: Parcurge recursiv și numără nodurile cu isEndOfWord = true
 * 
 * Exemplu:
 * Input: Trie
 * Output: Numărul total de cuvinte
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția countAllWords
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Get All Words din Trie
 * ============================================
 * 
 * Scrie o funcție care returnează toate cuvintele din Trie.
 * 
 * HINT: Parcurge recursiv și colectează cuvintele
 * 
 * Exemplu:
 * Input: Trie
 * Output: Lista cu toate cuvintele
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția getAllWords
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Longest Word în Trie
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai lung cuvânt din Trie.
 * 
 * HINT: Parcurge recursiv și ține minte cel mai lung cuvânt
 * 
 * Exemplu:
 * Input: Trie
 * Output: Cel mai lung cuvânt
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția longestWord
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Shortest Word în Trie
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai scurt cuvânt din Trie.
 * 
 * HINT: Parcurge recursiv și ține minte cel mai scurt cuvânt
 * 
 * Exemplu:
 * Input: Trie
 * Output: Cel mai scurt cuvânt
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția shortestWord
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Clear Trie
 * ============================================
 * 
 * Scrie o funcție care șterge toate cuvintele din Trie.
 * 
 * HINT: Eliberează recursiv toate nodurile
 * 
 * Exemplu:
 * Input: Trie
 * Output: Trie gol
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția clearTrie
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 138 - Trie: Advanced Operations ===\n\n");
    
    System.out.println("Exercițiu 1: Count All Words în Trie\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Get All Words din Trie\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Longest Word în Trie\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Shortest Word în Trie\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Clear Trie\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
