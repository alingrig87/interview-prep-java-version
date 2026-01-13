public class Exercises {

/*
 * Day 135 - Trie: Probleme de Bază
  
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
 * EXERCIȚIU 1: Implement Word Dictionary
 * ============================================
 * 
 * Scrie o funcție care implementează un dicționar folosind Trie.
 * 
 * HINT: Implementează addWord și search
 * 
 * Exemplu:
 * Input: addWord("hello"), search("hello")
 * Output: 1 (găsit)
 */
    public static void exercitiu1() {
        // TODO: Implementează Word Dictionary
        // TODO: Testează funcționalitatea
}

/* ============================================
 * EXERCIȚIU 2: Replace Words
 * ============================================
 * 
 * Scrie o funcție care înlocuiește cuvintele cu rădăcina lor
 * dacă rădăcina există în dicționar.
 * 
 * HINT: Construiește Trie cu rădăcini
 * HINT: Pentru fiecare cuvânt, găsește cea mai scurtă rădăcină
 * 
 * Exemplu:
 * Input: roots = ["cat", "bat", "rat"], sentence = "the cattle was rattled"
 * Output: "the cat was rat"
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția replaceWords
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Word Search II
 * ============================================
 * 
 * Scrie o funcție care găsește toate cuvintele dintr-un grid
 * folosind Trie.
 * 
 * HINT: Construiește Trie cu cuvintele
 * HINT: Folosește DFS pe grid pentru a găsi cuvintele
 * 
 * Exemplu:
 * Input: Grid și lista de cuvinte
 * Output: Toate cuvintele găsite
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția findWords
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Maximum XOR
 * ============================================
 * 
 * Scrie o funcție care găsește XOR-ul maxim între un număr
 * și orice număr dintr-un array folosind Trie.
 * 
 * HINT: Construiește Trie binar pentru numere
 * HINT: Pentru fiecare număr, găsește complementul optim
 * 
 * Exemplu:
 * Input: nums = [3, 10, 5, 25, 2, 8], num = 5
 * Output: XOR maxim
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția findMaximumXOR
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Implement Magic Dictionary
 * ============================================
 * 
 * Scrie o funcție care implementează un dicționar magic
 * (permite o singură diferență de caracter).
 * 
 * HINT: Construiește Trie normal
 * HINT: La search, permite o diferență
 * 
 * Exemplu:
 * Input: addWord("hello"), search("hallo") (o diferență)
 * Output: 1 (găsit)
 */
    public static void exercitiu5() {
        // TODO: Implementează Magic Dictionary
        // TODO: Testează funcționalitatea
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 135 - Trie: Probleme de Bază ===\n\n");
    
    System.out.println("Exercițiu 1: Implement Word Dictionary\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Replace Words\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Word Search II\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Maximum XOR\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Implement Magic Dictionary\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
