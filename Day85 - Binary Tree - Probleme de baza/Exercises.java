public class Exercises {

/*
 * Day 85 - Binary Tree: Probleme de Bază
  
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
 * EXERCIȚIU 1: Sumă Toate Elementele
 * ============================================
 * 
 * Scrie o funcție care calculează suma tuturor elementelor din tree.
 * 
 * HINT: Recursiv: sum = root->data + sum(left) + sum(right)
 * 
 * Exemplu:
 * Input: Tree:    1
 *                / \
 *               2   3
 * Output: 6
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția sumTree
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Găsire Maxim și Minim
 * ============================================
 * 
 * Scrie funcții care găsesc elementul maxim și minim din tree.
 * 
 * HINT: Recursiv: max = max(root->data, max(left), max(right))
 * 
 * Exemplu:
 * Input: Tree:    1
 *                / \
 *               2   3
 * Output: max = 3, min = 1
 */
    public static void exercitiu2() {
        // TODO: Scrie funcțiile findMax și findMin
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 3: Numărare Noduri Interne
 * ============================================
 * 
 * Scrie o funcție care numără nodurile interne (non-frunză).
 * 
 * HINT: Nod intern = are cel puțin un copil
 * HINT: Recursiv: count = (are copii? 1 : 0) + count(left) + count(right)
 * 
 * Exemplu:
 * Input: Tree cu 5 noduri, 3 frunze
 * Output: 2 (noduri interne)
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția countInternalNodes
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Găsire Părinte al unui Nod
 * ============================================
 * 
 * Scrie o funcție care găsește părintele unui nod dat.
 * 
 * HINT: Parcurge tree-ul și verifică dacă left sau right este nodul căutat
 * 
 * Exemplu:
 * Input: Tree și nod dat
 * Output: Pointer la părinte sau NULL
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția findParent
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Verificare Tree Identic
 * ============================================
 * 
 * Scrie o funcție care verifică dacă două tree-uri sunt identice.
 * 
 * HINT: Recursiv: verifică root, apoi left și right
 * HINT: Identic = aceeași structură și aceleași valori
 * 
 * Exemplu:
 * Input: Două tree-uri
 * Output: 1 (identice) sau 0 (diferite)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția isIdentical
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 85 - Binary Tree: Probleme de Bază ===\n\n");
    
    System.out.println("Exercițiu 1: Sumă Toate Elementele\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Găsire Maxim și Minim\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Numărare Noduri Interne\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Găsire Părinte al unui Nod\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Verificare Tree Identic\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
