public class Exercises {

/*
 * Day 99 - Probleme Mixte: Binary Trees
  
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
 * EXERCIȚIU 1: Same Tree
 * ============================================
 * 
 * Scrie o funcție care verifică dacă două tree-uri sunt identice.
 * 
 * HINT: Verifică recursiv: root, left și right
 * 
 * Exemplu:
 * Input: Două tree-uri
 * Output: 1 (identice) sau 0 (diferite)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția isSameTree
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Subtree of Another Tree
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un tree este subtree al altuia.
 * 
 * HINT: Verifică dacă tree-ul este identic cu orice subtree
 * 
 * Exemplu:
 * Input: Două tree-uri
 * Output: 1 (este subtree) sau 0
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția isSubtree
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Maximum Depth of Binary Tree
 * ============================================
 * 
 * Scrie o funcție care calculează adâncimea maximă a unui tree.
 * 
 * HINT: Recursiv: depth = 1 + max(depth(left), depth(right))
 * 
 * Exemplu:
 * Input: Tree
 * Output: Adâncimea maximă
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția maxDepth
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Minimum Depth of Binary Tree
 * ============================================
 * 
 * Scrie o funcție care calculează adâncimea minimă a unui tree.
 * 
 * HINT: Similar cu maxDepth, dar caută minimul
 * HINT: Atenție la cazul când un subarbore este NULL
 * 
 * Exemplu:
 * Input: Tree
 * Output: Adâncimea minimă
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția minDepth
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Path Sum
 * ============================================
 * 
 * Scrie o funcție care verifică dacă există un drum de la root la frunză
 * cu suma egală cu ținta.
 * 
 * HINT: Recursiv: verifică dacă suma până la nod + valoarea nodului == target
 * HINT: Dacă este frunză și suma == target, returnează 1
 * 
 * Exemplu:
 * Input: Tree și target = 22
 * Output: 1 (există drum) sau 0
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția hasPathSum
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 99 - Probleme Mixte: Binary Trees ===\n\n");
    
    System.out.println("Exercițiu 1: Same Tree\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Subtree of Another Tree\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Maximum Depth of Binary Tree\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Minimum Depth of Binary Tree\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Path Sum\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
