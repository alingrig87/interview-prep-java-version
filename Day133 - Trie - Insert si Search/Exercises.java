public class Exercises {

/*
 * Day 133 - Trie: Insert și Search
  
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
 * EXERCIȚIU 1: Insert Cuvânt în Trie
 * ============================================
 * 
 * Scrie o funcție care inserează un cuvânt în Trie.
 * 
 * HINT: Parcurge caracterele, creează noduri dacă nu există
 * HINT: La sfârșit, marchează isEndOfWord = true
 * 
 * Exemplu:
 * Input: Trie și "hello"
 * Output: Cuvânt inserat
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția insert
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Search Cuvânt în Trie
 * ============================================
 * 
 * Scrie o funcție care caută un cuvânt în Trie.
 * 
 * HINT: Parcurge caracterele, verifică dacă nodurile există
 * HINT: La sfârșit, verifică isEndOfWord
 * 
 * Exemplu:
 * Input: Trie și "hello"
 * Output: 1 (găsit) sau 0 (nu există)
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția search
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Insert Multiple Cuvinte
 * ============================================
 * 
 * Scrie o funcție care inserează multiple cuvinte în Trie.
 * 
 * HINT: Apelează insert pentru fiecare cuvânt
 * 
 * Exemplu:
 * Input: Trie și ["hello", "world", "hi"]
 * Output: Toate cuvintele inserate
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția insertMultiple
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Verificare Prefix Există
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un prefix există în Trie.
 * 
 * HINT: Similar cu search, dar nu verifică isEndOfWord
 * 
 * Exemplu:
 * Input: Trie și prefix "hel"
 * Output: 1 (există) sau 0 (nu există)
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția startsWith
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Delete Cuvânt din Trie
 * ============================================
 * 
 * Scrie o funcție care șterge un cuvânt din Trie.
 * 
 * HINT: Găsește cuvântul, marchează isEndOfWord = false
 * HINT: Șterge nodurile care nu mai sunt necesare
 * 
 * Exemplu:
 * Input: Trie și "hello"
 * Output: Cuvânt șters
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția delete
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 133 - Trie: Insert și Search ===\n\n");
    
    System.out.println("Exercițiu 1: Insert Cuvânt în Trie\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Search Cuvânt în Trie\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Insert Multiple Cuvinte\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Verificare Prefix Există\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Delete Cuvânt din Trie\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
