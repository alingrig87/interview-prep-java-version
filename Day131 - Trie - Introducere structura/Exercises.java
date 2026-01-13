public class Exercises {

/*
 * Day 131 - Trie: Introducere Structură
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class TrieNode {
    TrieNode children[ALPHABET_SIZE];
    bool isEndOfWord;
};

/* ============================================
 * EXERCIȚIU 1: Concept Trie - Structură
 * ============================================
 * 
 * Scrie o funcție care explică structura unui Trie.
 * 
 * HINT: Trie = tree pentru stocarea string-urilor
 * HINT: Fiecare nod reprezintă un caracter
 * HINT: Calea de la root la un nod formează un prefix
 * 
 * Exemplu:
 * Input: -
 * Output: Explicație structură Trie
 */
    public static void exercitiu1() {
        // TODO: Explică conceptul Trie
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Creare Nod Trie
 * ============================================
 * 
 * Scrie o funcție care creează un nou nod Trie.
 * 
 * HINT: Alocă memorie pentru nod
 * HINT: Inițializează toți copiii cu NULL
 * HINT: isEndOfWord = false
 * 
 * Exemplu:
 * Input: -
 * Output: Nod Trie creat
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția createTrieNode
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Reprezentare Trie
 * ============================================
 * 
 * Scrie o funcție care explică cum se reprezintă un Trie.
 * 
 * HINT: Array de copii pentru fiecare caracter
 * HINT: Flag pentru sfârșit de cuvânt
 * 
 * Exemplu:
 * Input: -
 * Output: Explicație reprezentare
 */
    public static void exercitiu3() {
        // TODO: Explică reprezentarea Trie
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Trie vs Hash Table
 * ============================================
 * 
 * Scrie o funcție care compară Trie cu Hash Table pentru string-uri.
 * 
 * HINT: Trie: prefix search eficient, spațiu variabil
 * HINT: Hash Table: lookup O(1), dar nu suportă prefix search
 * 
 * Exemplu:
 * Input: -
 * Output: Comparație Trie vs Hash Table
 */
    public static void exercitiu4() {
        // TODO: Compară Trie vs Hash Table
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Aplicații Trie
 * ============================================
 * 
 * Scrie o funcție care explică aplicațiile unui Trie.
 * 
 * HINT: Autocomplete, spell checker, IP routing, prefix matching
 * 
 * Exemplu:
 * Input: -
 * Output: Explicație aplicații
 */
    public static void exercitiu5() {
        // TODO: Explică aplicațiile Trie
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 131 - Trie: Introducere Structură ===\n\n");
    
    System.out.println("Exercițiu 1: Concept Trie - Structură\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Creare Nod Trie\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Reprezentare Trie\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Trie vs Hash Table\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Aplicații Trie\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
