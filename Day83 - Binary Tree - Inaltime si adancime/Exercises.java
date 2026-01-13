public class Exercises {

/*
 * Day 83 - Binary Tree: Înălțime și Adâncime
  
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
 * EXERCIȚIU 1: Calculare Înălțime Tree
 * ============================================
 * 
 * Scrie o funcție care calculează înălțimea unui binary tree.
 * 
 * HINT: Înălțimea = numărul de muchii de la root la frunza cea mai îndepărtată
 * HINT: Recursiv: height = 1 + max(height(left), height(right))
 * HINT: Base case: dacă root == NULL, returnează -1 sau 0
 * 
 * Exemplu:
 * Input: Tree cu 3 nivele
 * Output: 2 (înălțimea)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția height
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Calculare Adâncime Nod
 * ============================================
 * 
 * Scrie o funcție care calculează adâncimea unui nod dat (distanța de la root).
 * 
 * HINT: Adâncimea = numărul de muchii de la root la nod
 * HINT: Parcurge tree-ul și numără pașii
 * 
 * Exemplu:
 * Input: Tree și nod dat
 * Output: Adâncimea nodului
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția depth
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Găsire Noduri la Adâncime Specifică
 * ============================================
 * 
 * Scrie o funcție care găsește toate nodurile de la o adâncime specifică.
 * 
 * HINT: Parcurge tree-ul și verifică adâncimea fiecărui nod
 * 
 * Exemplu:
 * Input: Tree și depth = 2
 * Output: Toate nodurile de la adâncimea 2
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția nodesAtDepth
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Verificare Tree Complet
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un tree este complet
 * (toate nivelele sunt pline, exceptând poate ultimul).
 * 
 * HINT: Verifică dacă toate nodurile au 0 sau 2 copii
 * HINT: Verifică dacă frunzele sunt la același nivel sau două nivele consecutive
 * 
 * Exemplu:
 * Input: Tree
 * Output: 1 (complet) sau 0 (nu este complet)
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția isComplete
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Verificare Tree Perfect
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un tree este perfect
 * (toate nivelele sunt pline).
 * 
 * HINT: Perfect tree = toate nodurile au 0 sau 2 copii
 * HINT: Toate frunzele sunt la același nivel
 * HINT: Numărul de noduri = 2^(height+1) - 1
 * 
 * Exemplu:
 * Input: Tree
 * Output: 1 (perfect) sau 0 (nu este perfect)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția isPerfect
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 83 - Binary Tree: Înălțime și Adâncime ===\n\n");
    
    System.out.println("Exercițiu 1: Calculare Înălțime Tree\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Calculare Adâncime Nod\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Găsire Noduri la Adâncime Specifică\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Verificare Tree Complet\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Verificare Tree Perfect\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
