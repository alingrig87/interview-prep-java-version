public class Exercises {

/*
 * Day 78 - Binary Tree: Parcurgere Preorder
  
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
 * EXERCIȚIU 1: Preorder Traversal Recursiv
 * ============================================
 * 
 * Scrie o funcție care parcurge tree-ul în preorder (Root, Left, Right) recursiv.
 * 
 * HINT: Afișează root, apoi apelează recursiv pentru left, apoi right
 * 
 * Exemplu:
 * Input: Tree:    1
 *                / \
 *               2   3
 * Output: 1 2 3
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția preorderRecursive
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Preorder Traversal Iterativ
 * ============================================
 * 
 * Scrie o funcție care parcurge tree-ul în preorder iterativ folosind stack.
 * 
 * HINT: Folosește stack pentru a simula recursivitatea
 * HINT: Push root, apoi right, apoi left (pentru a procesa left primul)
 * 
 * Exemplu:
 * Input: Tree:    1
 *                / \
 *               2   3
 * Output: 1 2 3
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția preorderIterative
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Preorder cu Return Array
 * ============================================
 * 
 * Scrie o funcție care returnează elementele în preorder într-un array.
 * 
 * HINT: Alocă array și umple-l în preorder
 * 
 * Exemplu:
 * Input: Tree cu elemente
 * Output: Array cu elemente în preorder
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția preorderToArray
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Preorder cu Sumă
 * ============================================
 * 
 * Scrie o funcție care calculează suma elementelor în preorder.
 * 
 * HINT: Parcurge în preorder și adună elementele
 * 
 * Exemplu:
 * Input: Tree:    1
 *                / \
 *               2   3
 * Output: 6
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția preorderSum
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Preorder cu Condiție
 * ============================================
 * 
 * Scrie o funcție care afișează doar elementele pare în preorder.
 * 
 * HINT: Parcurge în preorder și verifică condiția
 * 
 * Exemplu:
 * Input: Tree:    1
 *                / \
 *               2   3
 * Output: 2 (doar elementele pare)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția preorderEven
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 78 - Binary Tree: Parcurgere Preorder ===\n\n");
    
    System.out.println("Exercițiu 1: Preorder Traversal Recursiv\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Preorder Traversal Iterativ\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Preorder cu Return Array\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Preorder cu Sumă\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Preorder cu Condiție\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
