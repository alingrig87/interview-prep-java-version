public class Exercises {

/*
 * Day 80 - Binary Tree: Parcurgere Postorder
  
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
 * EXERCIȚIU 1: Postorder Traversal Recursiv
 * ============================================
 * 
 * Scrie o funcție care parcurge tree-ul în postorder (Left, Right, Root) recursiv.
 * 
 * HINT: Apelează recursiv pentru left, apoi right, apoi afișează root
 * 
 * Exemplu:
 * Input: Tree:    1
 *                / \
 *               2   3
 * Output: 2 3 1
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția postorderRecursive
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Postorder Traversal Iterativ
 * ============================================
 * 
 * Scrie o funcție care parcurge tree-ul în postorder iterativ folosind stack.
 * 
 * HINT: Folosește două stack-uri sau un stack cu marker
 * HINT: Push root, apoi right, apoi left
 * HINT: Pop și procesează în ordine inversă
 * 
 * Exemplu:
 * Input: Tree:    1
 *                / \
 *               2   3
 * Output: 2 3 1
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția postorderIterative
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Postorder cu Return Array
 * ============================================
 * 
 * Scrie o funcție care returnează elementele în postorder într-un array.
 * 
 * HINT: Alocă array și umple-l în postorder
 * 
 * Exemplu:
 * Input: Tree cu elemente
 * Output: Array cu elemente în postorder
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția postorderToArray
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Postorder cu Eliberare Memorie
 * ============================================
 * 
 * Scrie o funcție care eliberează memoria tree-ului folosind postorder.
 * 
 * HINT: Postorder este ideal pentru eliberare (procesează copiii înainte de părinte)
 * HINT: Eliberează left, right, apoi root
 * 
 * Exemplu:
 * Input: Tree
 * Output: Memoria eliberată
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția deleteTree
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Postorder cu Evaluare Expresie
 * ============================================
 * 
 * Scrie o funcție care evaluează o expresie aritmetică reprezentată ca tree
 * folosind postorder.
 * 
 * HINT: Postorder este ideal pentru evaluare (procesează operanzi înainte de operator)
 * HINT: Dacă este operand, returnează valoarea
 * HINT: Dacă este operator, evaluează left și right, apoi aplică operatorul
 * 
 * Exemplu:
 * Input: Tree:    +
 *                / \
 *               2   *
 *                  / \
 *                 3   4
 * Output: 14 (2 + 3*4)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția evaluateExpression
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 80 - Binary Tree: Parcurgere Postorder ===\n\n");
    
    System.out.println("Exercițiu 1: Postorder Traversal Recursiv\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Postorder Traversal Iterativ\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Postorder cu Return Array\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Postorder cu Eliberare Memorie\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Postorder cu Evaluare Expresie\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
