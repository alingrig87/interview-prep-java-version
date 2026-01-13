import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 86 - Binary Tree: Validare BST
  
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
 * EXERCIȚIU 1: Validare BST - Metodă Simplă
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un tree este BST.
 * 
 * HINT: BST = left < root < right pentru fiecare nod
 * HINT: Verifică recursiv cu limite min și max
 * 
 * Exemplu:
 * Input: Tree:    2
 *                / \
 *               1   3
 * Output: 1 (este BST)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția isValidBST
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Validare BST folosind Inorder
 * ============================================
 * 
 * Scrie o funcție care verifică BST folosind parcurgerea inorder.
 * 
 * HINT: În BST, inorder traversal produce elemente sortate
 * HINT: Verifică dacă elementele sunt în ordine crescătoare
 * 
 * Exemplu:
 * Input: Tree
 * Output: 1 (este BST) sau 0 (nu este BST)
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția isValidBSTInorder
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Găsire Violări BST
 * ============================================
 * 
 * Scrie o funcție care găsește toate nodurile care încalcă proprietatea BST.
 * 
 * HINT: Parcurge tree-ul și identifică nodurile problematice
 * 
 * Exemplu:
 * Input: Tree care nu este BST
 * Output: Listă cu nodurile care încalcă proprietatea
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția findBSTViolations
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Corectare BST
 * ============================================
 * 
 * Scrie o funcție care corectează un tree care nu este BST
 * (schimbă valorile nodurilor pentru a face tree-ul BST).
 * 
 * HINT: Găsește nodurile problematice și corectează-le
 * HINT: Sau reconstruiește tree-ul corect
 * 
 * Exemplu:
 * Input: Tree care nu este BST
 * Output: Tree corectat să fie BST
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția fixBST
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Verificare BST Strict
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un tree este BST strict
 * (fără duplicate, left < root < right).
 * 
 * HINT: Similar cu validare BST, dar fără duplicate
 * 
 * Exemplu:
 * Input: Tree
 * Output: 1 (BST strict) sau 0
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția isStrictBST
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 86 - Binary Tree: Validare BST ===\n\n");
    
    System.out.println("Exercițiu 1: Validare BST - Metodă Simplă\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Validare BST folosind Inorder\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Găsire Violări BST\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Corectare BST\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Verificare BST Strict\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
