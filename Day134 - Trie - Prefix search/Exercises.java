public class Exercises {

/*
 * Day 134 - Trie: Prefix Search
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class TrieNode {
    TrieNode children[ALPHABET_SIZE];
    bool isEndOfWord;
};

class Trie {
    TrieNode root;
};

/* ============================================
 * EXERCIȚIU 1: Găsire Toate Cuvinte cu Prefix
 * ============================================
 * 
 * Scrie o funcție care găsește toate cuvintele care încep cu un prefix dat.
 * 
 * HINT: Găsește nodul corespunzător prefixului
 * HINT: Parcurge recursiv subarborele și colectează cuvintele
 * 
 * Exemplu:
 * Input: Trie și prefix "he"
 * Output: ["hello", "help", "heaven"]
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția findAllWordsWithPrefix
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Autocomplete
 * ============================================
 * 
 * Scrie o funcție care implementează autocomplete pentru un prefix.
 * 
 * HINT: Similar cu findAllWordsWithPrefix
 * HINT: Returnează primele k sugestii
 * 
 * Exemplu:
 * Input: Trie, prefix "he", k = 2
 * Output: ["hello", "help"]
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția autocomplete
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Longest Common Prefix
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai lung prefix comun al tuturor cuvintelor.
 * 
 * HINT: Parcurge Trie-ul până găsești un nod cu mai mult de un copil
 * HINT: Sau până ajungi la sfârșitul unui cuvânt
 * 
 * Exemplu:
 * Input: Trie cu ["flower", "flow", "flight"]
 * Output: "fl"
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția longestCommonPrefix
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Count Words cu Prefix
 * ============================================
 * 
 * Scrie o funcție care numără câte cuvinte au un prefix dat.
 * 
 * HINT: Găsește nodul prefixului
 * HINT: Numără toate nodurile cu isEndOfWord = true în subarbore
 * 
 * Exemplu:
 * Input: Trie și prefix "he"
 * Output: 3 (numărul de cuvinte)
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția countWordsWithPrefix
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Prefix Matching cu Wildcard
 * ============================================
 * 
 * Scrie o funcție care caută cuvinte care se potrivesc cu un pattern
 * care poate conține wildcard-uri (ex: "h*llo").
 * 
 * HINT: Folosește backtracking pentru wildcard-uri
 * 
 * Exemplu:
 * Input: Trie și pattern "h*llo"
 * Output: ["hello", "hallo"]
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția prefixMatchWildcard
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 134 - Trie: Prefix Search ===\n\n");
    
    System.out.println("Exercițiu 1: Găsire Toate Cuvinte cu Prefix\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Autocomplete\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Longest Common Prefix\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Count Words cu Prefix\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Prefix Matching cu Wildcard\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
