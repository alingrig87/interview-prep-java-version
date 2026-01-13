public class Exercises {

/*
 * Day 136 - Trie: Word Search
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class TrieNode {
    TrieNode children[ALPHABET_SIZE];
    bool isEndOfWord;
    char* word; // stochează cuvântul complet
};

class Trie {
    TrieNode root;
};

/* ============================================
 * EXERCIȚIU 1: Word Search cu Trie
 * ============================================
 * 
 * Scrie o funcție care găsește toate cuvintele dintr-un grid
 * folosind Trie.
 * 
 * HINT: Construiește Trie cu cuvintele
 * HINT: Folosește DFS pe grid cu backtracking
 * HINT: Verifică în Trie la fiecare pas
 * 
 * Exemplu:
 * Input: Grid și lista de cuvinte
 * Output: Toate cuvintele găsite
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția findWords
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Word Search II Optimizat
 * ============================================
 * 
 * Scrie o versiune optimizată care elimină cuvintele găsite din Trie.
 * 
 * HINT: După ce găsești un cuvânt, marchează-l ca găsit
 * HINT: Evită căutări duplicate
 * 
 * Exemplu:
 * Input: Grid și cuvinte
 * Output: Cuvinte găsite optimizat
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția findWordsOptimized
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Word Search cu Wildcard
 * ============================================
 * 
 * Scrie o funcție care caută cuvinte în grid care se potrivesc
 * cu un pattern (poate conține wildcard-uri).
 * 
 * HINT: Modifică Trie search pentru a suporta wildcard-uri
 * 
 * Exemplu:
 * Input: Grid și pattern "h*llo"
 * Output: Cuvinte care se potrivesc
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția wordSearchWildcard
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Longest Word în Grid
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai lung cuvânt dintr-un grid.
 * 
 * HINT: Construiește Trie cu toate cuvintele posibile
 * HINT: Găsește cel mai lung cuvânt valid
 * 
 * Exemplu:
 * Input: Grid
 * Output: Cel mai lung cuvânt
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția findLongestWord
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Word Search cu Restricții
 * ============================================
 * 
 * Scrie o funcție care caută cuvinte cu restricții
 * (ex: lungime minimă, caractere permise).
 * 
 * HINT: Adaugă verificări de restricții în DFS
 * 
 * Exemplu:
 * Input: Grid, cuvinte, restricții
 * Output: Cuvinte care respectă restricțiile
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția wordSearchWithConstraints
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 136 - Trie: Word Search ===\n\n");
    
    System.out.println("Exercițiu 1: Word Search cu Trie\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Word Search II Optimizat\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Word Search cu Wildcard\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Longest Word în Grid\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Word Search cu Restricții\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
