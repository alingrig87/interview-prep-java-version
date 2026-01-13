public class Exercises {

/*
 * Day 87 - Binary Tree: Symmetric Tree
  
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
 * EXERCIȚIU 1: Verificare Tree Simetric
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un tree este simetric
 * (oglindit față de axa verticală).
 * 
 * HINT: Tree simetric = left și right sunt oglindiri
 * HINT: Compară left->left cu right->right și left->right cu right->left
 * 
 * Exemplu:
 * Input: Tree:    1
 *                / \
 *               2   2
 *              / \ / \
 *             3  4 4  3
 * Output: 1 (este simetric)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția isSymmetric
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Inversare Tree (Mirror)
 * ============================================
 * 
 * Scrie o funcție care inversează un tree (face mirror).
 * 
 * HINT: Schimbă left cu right pentru fiecare nod
 * HINT: Recursiv: swap(left, right), apoi inversează subarborii
 * 
 * Exemplu:
 * Input: Tree:    1
 *                / \
 *               2   3
 * Output: Tree:    1
 *                / \
 *               3   2
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția mirrorTree
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Verificare Tree Identic (Oglindit)
 * ============================================
 * 
 * Scrie o funcție care verifică dacă două tree-uri sunt oglindiri unul altuia.
 * 
 * HINT: Compară left al unuia cu right al celuilalt
 * 
 * Exemplu:
 * Input: Două tree-uri
 * Output: 1 (sunt oglindiri) sau 0
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția areMirror
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Găsire Axă de Simetrie
 * ============================================
 * 
 * Scrie o funcție care verifică dacă există o axă de simetrie verticală
 * și returnează poziția acesteia.
 * 
 * HINT: Găsește nodul de la mijloc și verifică simetria
 * 
 * Exemplu:
 * Input: Tree simetric
 * Output: Poziția axei de simetrie
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția findSymmetryAxis
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Construire Tree Simetric
 * ============================================
 * 
 * Scrie o funcție care construiește un tree simetric dintr-un tree dat.
 * 
 * HINT: Creează oglindirea tree-ului original
 * 
 * Exemplu:
 * Input: Tree
 * Output: Tree simetric construit
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția buildSymmetricTree
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 87 - Binary Tree: Symmetric Tree ===\n\n");
    
    System.out.println("Exercițiu 1: Verificare Tree Simetric\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Inversare Tree (Mirror)\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Verificare Tree Identic (Oglindit)\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Găsire Axă de Simetrie\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Construire Tree Simetric\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
