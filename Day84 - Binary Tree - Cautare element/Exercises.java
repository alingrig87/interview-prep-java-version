import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 84 - Binary Tree: Căutare Element
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;
};

/* ============================================
 * EXERCIȚIU 1: Căutare Element - DFS Recursiv
 * ============================================
 * 
 * Scrie o funcție care caută un element în tree folosind DFS recursiv.
 * 
 * HINT: Verifică root, apoi caută în left și right
 * HINT: Returnează pointer la nod dacă găsește, altfel NULL
 * 
 * Exemplu:
 * Input: Tree și val = 5
 * Output: Pointer la nod cu data = 5 sau NULL
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția searchDFS
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Căutare Element - BFS
 * ============================================
 * 
 * Scrie o funcție care caută un element în tree folosind BFS.
 * 
 * HINT: Folosește queue pentru parcurgere nivel cu nivel
 * HINT: Returnează primul nod găsit cu valoarea dată
 * 
 * Exemplu:
 * Input: Tree și val = 5
 * Output: Pointer la nod cu data = 5 sau NULL
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția searchBFS
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Verificare Existență Element
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un element există în tree.
 * 
 * HINT: Similar cu căutare, dar returnează 1/0 în loc de pointer
 * 
 * Exemplu:
 * Input: Tree și val = 5
 * Output: 1 (există) sau 0 (nu există)
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția contains
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Găsire Toate Apariții
 * ============================================
 * 
 * Scrie o funcție care găsește toate nodurile cu o valoare dată.
 * 
 * HINT: Parcurge tree-ul și colectează toate nodurile cu valoarea
 * 
 * Exemplu:
 * Input: Tree și val = 5
 * Output: Listă cu toate nodurile cu data = 5
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția findAll
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Găsire Nod cu Valoare Minimă/Maximă
 * ============================================
 * 
 * Scrie funcții care găsesc nodurile cu valoarea minimă și maximă.
 * 
 * HINT: Parcurge tree-ul și ține minte min/max
 * 
 * Exemplu:
 * Input: Tree
 * Output: Noduri cu valoarea minimă și maximă
 */
    public static void exercitiu5() {
        // TODO: Scrie funcțiile findMin și findMax
        // TODO: Testează funcțiile
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 84 - Binary Tree: Căutare Element ===\n\n");
    
    System.out.println("Exercițiu 1: Căutare Element - DFS Recursiv\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Căutare Element - BFS\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Verificare Existență Element\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Găsire Toate Apariții\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Găsire Nod cu Valoare Minimă/Maximă\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
