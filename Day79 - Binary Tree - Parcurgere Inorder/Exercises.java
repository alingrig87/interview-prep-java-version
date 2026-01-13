public class Exercises {

/*
 * Day 79 - Binary Tree: Parcurgere Inorder
  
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
 * EXERCIȚIU 1: Inorder Traversal Recursiv
 * ============================================
 * 
 * Scrie o funcție care parcurge tree-ul în inorder (Left, Root, Right) recursiv.
 * 
 * HINT: Apelează recursiv pentru left, afișează root, apoi apelează pentru right
 * 
 * Exemplu:
 * Input: Tree:    1
 *                / \
 *               2   3
 * Output: 2 1 3
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția inorderRecursive
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Inorder Traversal Iterativ
 * ============================================
 * 
 * Scrie o funcție care parcurge tree-ul în inorder iterativ folosind stack.
 * 
 * HINT: Folosește stack pentru a simula recursivitatea
 * HINT: Mergi la stânga cât poți, apoi pop și procesează, apoi mergi la dreapta
 * 
 * Exemplu:
 * Input: Tree:    1
 *                / \
 *               2   3
 * Output: 2 1 3
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția inorderIterative
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Inorder cu Return Array
 * ============================================
 * 
 * Scrie o funcție care returnează elementele în inorder într-un array.
 * 
 * HINT: Alocă array și umple-l în inorder
 * 
 * Exemplu:
 * Input: Tree cu elemente
 * Output: Array cu elemente în inorder
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția inorderToArray
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Inorder Successor
 * ============================================
 * 
 * Scrie o funcție care găsește succesorul inorder al unui nod dat.
 * 
 * HINT: Dacă nodul are right subtree, succesorul este minimul din right
 * HINT: Altfel, succesorul este primul strămoș pentru care nodul este în left subtree
 * 
 * Exemplu:
 * Input: Tree și nod dat
 * Output: Succesorul inorder
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția inorderSuccessor
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Inorder Predecessor
 * ============================================
 * 
 * Scrie o funcție care găsește predecesorul inorder al unui nod dat.
 * 
 * HINT: Dacă nodul are left subtree, predecesorul este maximul din left
 * HINT: Altfel, predecesorul este primul strămoș pentru care nodul este în right subtree
 * 
 * Exemplu:
 * Input: Tree și nod dat
 * Output: Predecesorul inorder
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția inorderPredecessor
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 79 - Binary Tree: Parcurgere Inorder ===\n\n");
    
    System.out.println("Exercițiu 1: Inorder Traversal Recursiv\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Inorder Traversal Iterativ\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Inorder cu Return Array\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Inorder Successor\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Inorder Predecessor\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
