import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 90 - Binary Tree: Probleme Complexe
  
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
 * EXERCIȚIU 1: Binary Tree Maximum Path Sum
 * ============================================
 * 
 * Scrie o funcție care găsește suma maximă a unui drum în tree
 * (drumul poate începe și se poate termina în orice nod).
 * 
 * HINT: Pentru fiecare nod, calculează suma maximă care trece prin el
 * HINT: Suma = node->data + max(0, left_sum) + max(0, right_sum)
 * HINT: Returnează maximul dintre toate sumele
 * 
 * Exemplu:
 * Input: Tree:   -10
 *                / \
 *               9   20
 *                  / \
 *                 15  7
 * Output: 42 (drumul 15 -> 20 -> 7)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția maxPathSum
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Lowest Common Ancestor (LCA)
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai apropiat strămoș comun (LCA)
 * a două noduri într-un binary tree.
 * 
 * HINT: Dacă unul dintre noduri este root, root este LCA
 * HINT: Caută nodurile în left și right
 * HINT: Dacă sunt în subarbori diferiți, root este LCA
 * 
 * Exemplu:
 * Input: Tree și două noduri
 * Output: LCA al nodurilor
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția lowestCommonAncestor
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Serialize și Deserialize Tree
 * ============================================
 * 
 * Scrie funcții care serializează un tree într-un string
 * și îl deserializează înapoi.
 * 
 * HINT: Folosește preorder traversal pentru serializare
 * HINT: Folosește marker pentru NULL (ex: "#")
 * 
 * Exemplu:
 * Input: Tree
 * Output: String serializat și tree reconstruit
 */
    public static void exercitiu3() {
        // TODO: Scrie funcțiile serialize și deserialize
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 4: Flatten Binary Tree to Linked List
 * ============================================
 * 
 * Scrie o funcție care aplatizează un binary tree într-o linked list
 * (toate nodurile în right, left = NULL).
 * 
 * HINT: Folosește preorder traversal
 * HINT: Reconstruiește tree-ul ca linked list
 * 
 * Exemplu:
 * Input: Tree:    1
 *                / \
 *               2   5
 *              / \   \
 *             3   4   6
 * Output: 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> NULL
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția flatten
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Construct Tree from Preorder și Inorder
 * ============================================
 * 
 * Scrie o funcție care construiește un binary tree din preorder și inorder.
 * 
 * HINT: Primul element din preorder este root
 * HINT: Găsește root în inorder și împarte array-urile
 * HINT: Construiește recursiv left și right
 * 
 * Exemplu:
 * Input: preorder = [3,9,20,15,7], inorder = [9,3,15,20,7]
 * Output: Tree construit
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția buildTree
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 90 - Binary Tree: Probleme Complexe ===\n\n");
    
    System.out.println("Exercițiu 1: Binary Tree Maximum Path Sum\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Lowest Common Ancestor (LCA)\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Serialize și Deserialize Tree\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Flatten Binary Tree to Linked List\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Construct Tree from Preorder și Inorder\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
