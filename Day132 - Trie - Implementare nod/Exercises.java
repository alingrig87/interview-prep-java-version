public class Exercises {

/*
 * Day 132 - Trie: Implementare Nod
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class TrieNode {
    TrieNode children[ALPHABET_SIZE];
    bool isEndOfWord;
    int count; // opțional: număr de cuvinte care trec prin acest nod
};

/* ============================================
 * EXERCIȚIU 1: Creare Nod Trie Complet
 * ============================================
 * 
 * Scrie o funcție care creează un nod Trie complet inițializat.
 * 
 * HINT: Alocă memorie, inițializează copiii, setează flag-uri
 * 
 * Exemplu:
 * Input: -
 * Output: Nod Trie creat și inițializat
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția createTrieNode
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Eliberare Nod Trie
 * ============================================
 * 
 * Scrie o funcție care eliberează memoria unui nod Trie recursiv.
 * 
 * HINT: Eliberează recursiv toți copiii, apoi nodul
 * 
 * Exemplu:
 * Input: Nod Trie
 * Output: Memoria eliberată
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția freeTrieNode
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Verificare Nod Gol
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un nod Trie este gol
 * (nu are copii și nu este sfârșit de cuvânt).
 * 
 * HINT: Verifică dacă toți copiii sunt NULL și isEndOfWord = false
 * 
 * Exemplu:
 * Input: Nod Trie
 * Output: 1 (gol) sau 0 (nu este gol)
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția isEmpty
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Numărare Copii
 * ============================================
 * 
 * Scrie o funcție care numără câți copii are un nod Trie.
 * 
 * HINT: Parcurge array-ul de copii și numără non-NULL
 * 
 * Exemplu:
 * Input: Nod Trie
 * Output: Numărul de copii
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția countChildren
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Verificare Nod Frunză
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un nod este frunză
 * (nu are copii).
 * 
 * HINT: Verifică dacă toți copiii sunt NULL
 * 
 * Exemplu:
 * Input: Nod Trie
 * Output: 1 (frunză) sau 0 (nu este frunză)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția isLeaf
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 132 - Trie: Implementare Nod ===\n\n");
    
    System.out.println("Exercițiu 1: Creare Nod Trie Complet\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Eliberare Nod Trie\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Verificare Nod Gol\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Numărare Copii\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Verificare Nod Frunză\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
