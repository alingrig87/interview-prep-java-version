public class Exercises {

/*
 * Day 82 - Binary Tree: DFS vs BFS
  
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
 * EXERCIȚIU 1: Comparare DFS vs BFS - Ordine
 * ============================================
 * 
 * Scrie funcții care parcurg același tree cu DFS și BFS
 * și compară ordinea de parcurgere.
 * 
 * HINT: Implementează ambele metode
 * HINT: Afișează ordinea pentru comparație
 * 
 * Exemplu:
 * Input: Tree
 * Output: Ordinea DFS vs BFS
 */
    public static void exercitiu1() {
        // TODO: Implementează și compară DFS vs BFS
        // TODO: Testează și afișează rezultatele
}

/* ============================================
 * EXERCIȚIU 2: Căutare Element - DFS vs BFS
 * ============================================
 * 
 * Scrie funcții care caută un element folosind DFS și BFS
 * și compară performanța.
 * 
 * HINT: Implementează căutare cu ambele metode
 * HINT: Compară numărul de noduri vizitate
 * 
 * Exemplu:
 * Input: Tree și element de căutat
 * Output: Rezultat și comparație performanță
 */
    public static void exercitiu2() {
        // TODO: Implementează căutare DFS vs BFS
        // TODO: Compară performanța
}

/* ============================================
 * EXERCIȚIU 3: Găsire Cale - DFS vs BFS
 * ============================================
 * 
 * Scrie funcții care găsesc calea de la root la un nod
 * folosind DFS și BFS.
 * 
 * HINT: DFS poate găsi calea direct, BFS găsește cel mai scurt drum
 * 
 * Exemplu:
 * Input: Tree și nod țintă
 * Output: Calea găsită cu ambele metode
 */
    public static void exercitiu3() {
        // TODO: Implementează găsire cale DFS vs BFS
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 4: Numărare Noduri pe Nivel - BFS
 * ============================================
 * 
 * Scrie o funcție care numără nodurile de la fiecare nivel folosind BFS.
 * 
 * HINT: BFS este ideal pentru probleme pe nivele
 * 
 * Exemplu:
 * Input: Tree
 * Output: Numărul de noduri pe fiecare nivel
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția countNodesPerLevel
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Găsire Adâncime - DFS vs BFS
 * ============================================
 * 
 * Scrie funcții care calculează adâncimea tree-ului folosind DFS și BFS.
 * 
 * HINT: DFS poate calcula direct, BFS numără nivelele
 * 
 * Exemplu:
 * Input: Tree
 * Output: Adâncimea calculată cu ambele metode
 */
    public static void exercitiu5() {
        // TODO: Implementează calcul adâncime DFS vs BFS
        // TODO: Testează funcțiile
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 82 - Binary Tree: DFS vs BFS ===\n\n");
    
    System.out.println("Exercițiu 1: Comparare DFS vs BFS - Ordine\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Căutare Element - DFS vs BFS\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Găsire Cale - DFS vs BFS\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Numărare Noduri pe Nivel - BFS\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Găsire Adâncime - DFS vs BFS\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
