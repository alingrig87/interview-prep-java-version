public class Exercises {

/*
 * Day 95 - BST: Probleme Practice
  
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
 * EXERCIȚIU 1: Convert Sorted Array to BST
 * ============================================
 * 
 * Scrie o funcție care construiește un BST dintr-un array sortat.
 * 
 * HINT: Root = elementul de la mijloc
 * HINT: Left = prima jumătate, Right = a doua jumătate
 * HINT: Recursiv divide and conquer
 * 
 * Exemplu:
 * Input: arr = [-10, -3, 0, 5, 9]
 * Output: BST balansat
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția sortedArrayToBST
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Validate BST
 * ============================================
 * 
 * Scrie o funcție care validează dacă un tree este BST valid.
 * 
 * HINT: Verifică: left < root < right cu limite min și max
 * 
 * Exemplu:
 * Input: Tree
 * Output: 1 (valid) sau 0 (invalid)
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția isValidBST
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Lowest Common Ancestor în BST
 * ============================================
 * 
 * Scrie o funcție care găsește LCA a două noduri în BST.
 * 
 * HINT: Folosește proprietatea BST
 * HINT: Dacă ambele noduri sunt mai mici, caută în left
 * HINT: Dacă ambele sunt mai mari, caută în right
 * HINT: Altfel, root este LCA
 * 
 * Exemplu:
 * Input: BST și două noduri
 * Output: LCA
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția lowestCommonAncestorBST
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Successor și Predecessor
 * ============================================
 * 
 * Scrie funcții care găsesc succesorul și predecesorul unui nod în BST.
 * 
 * HINT: Successor = minimul din right subtree sau primul strămoș mai mare
 * HINT: Predecessor = maximul din left subtree sau primul strămoș mai mic
 * 
 * Exemplu:
 * Input: BST și nod dat
 * Output: Successor și predecessor
 */
    public static void exercitiu4() {
        // TODO: Scrie funcțiile successor și predecessor
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 5: Closest Value în BST
 * ============================================
 * 
 * Scrie o funcție care găsește valoarea cea mai apropiată de țintă în BST.
 * 
 * HINT: Parcurge tree-ul și ține minte cea mai apropiată valoare
 * HINT: Folosește proprietatea BST pentru optimizare
 * 
 * Exemplu:
 * Input: BST și target = 3.714286
 * Output: Valoarea cea mai apropiată
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția closestValue
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 95 - BST: Probleme Practice ===\n\n");
    
    System.out.println("Exercițiu 1: Convert Sorted Array to BST\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Validate BST\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Lowest Common Ancestor în BST\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Successor și Predecessor\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Closest Value în BST\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
