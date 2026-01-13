import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 93 - BST: Căutare și Validare
  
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
 * EXERCIȚIU 1: Căutare în BST - Recursiv
 * ============================================
 * 
 * Scrie o funcție recursivă care caută un element în BST.
 * 
 * HINT: Dacă val == root->data, găsit
 * HINT: Dacă val < root->data, caută în left
 * HINT: Dacă val > root->data, caută în right
 * 
 * Exemplu:
 * Input: BST și val = 5
 * Output: Pointer la nod cu data = 5 sau NULL
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția searchBST
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Căutare în BST - Iterativ
 * ============================================
 * 
 * Scrie o funcție iterativă care caută un element în BST.
 * 
 * HINT: Parcurge tree-ul până găsești sau ajungi la NULL
 * 
 * Exemplu:
 * Input: BST și val = 5
 * Output: Pointer la nod sau NULL
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția searchBSTIterative
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Validare BST - Metodă Completă
 * ============================================
 * 
 * Scrie o funcție care validează dacă un tree este BST corect.
 * 
 * HINT: Verifică: left < root < right pentru fiecare nod
 * HINT: Folosește limite min și max
 * 
 * Exemplu:
 * Input: Tree
 * Output: 1 (este BST valid) sau 0
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția validateBST
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Validare BST folosind Inorder
 * ============================================
 * 
 * Scrie o funcție care validează BST verificând dacă inorder este sortat.
 * 
 * HINT: Parcurge în inorder și verifică dacă elementele sunt sortate
 * 
 * Exemplu:
 * Input: Tree
 * Output: 1 (BST valid) sau 0
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția validateBSTInorder
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Găsire Violări în BST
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
    public static void exercitiu5() {
        // TODO: Scrie funcția findBSTViolations
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 93 - BST: Căutare și Validare ===\n\n");
    
    System.out.println("Exercițiu 1: Căutare în BST - Recursiv\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Căutare în BST - Iterativ\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Validare BST - Metodă Completă\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Validare BST folosind Inorder\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Găsire Violări în BST\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
