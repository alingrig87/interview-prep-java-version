import java.util.Queue;
import java.util.LinkedList;

public class Exercises {

/*
 * Day 81 - Binary Tree: Level Order BFS
  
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

class Queue {
    TreeNode data[MAX_SIZE];
    int front;
    int rear;
};

/* ============================================
 * EXERCIȚIU 1: Level Order Traversal
 * ============================================
 * 
 * Scrie o funcție care parcurge tree-ul în level order (BFS).
 * 
 * HINT: Folosește queue pentru a stoca nodurile
 * HINT: Procesează nodurile nivel cu nivel
 * 
 * Exemplu:
 * Input: Tree:    1
 *                / \
 *               2   3
 *              / \
 *             4   5
 * Output: 1 2 3 4 5
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția levelOrder
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Level Order cu Separare Nivele
 * ============================================
 * 
 * Scrie o funcție care parcurge tree-ul în level order și separă
 * elementele pe nivele.
 * 
 * HINT: Folosește marker sau numără elementele pe nivel
 * HINT: Afișează fiecare nivel pe o linie separată
 * 
 * Exemplu:
 * Input: Tree
 * Output: 
 * Level 0: 1
 * Level 1: 2 3
 * Level 2: 4 5
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția levelOrderSeparated
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Level Order cu Return Array
 * ============================================
 * 
 * Scrie o funcție care returnează elementele în level order într-un array.
 * 
 * HINT: Alocă array și umple-l în level order
 * 
 * Exemplu:
 * Input: Tree cu elemente
 * Output: Array cu elemente în level order
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția levelOrderToArray
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Average of Levels
 * ============================================
 * 
 * Scrie o funcție care calculează media elementelor de la fiecare nivel.
 * 
 * HINT: Parcurge în level order și calculează media pentru fiecare nivel
 * 
 * Exemplu:
 * Input: Tree
 * Output: [1.0, 2.5, 4.5] (medii pe nivele)
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția averageOfLevels
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Largest Value in Each Level
 * ============================================
 * 
 * Scrie o funcție care găsește valoarea maximă de la fiecare nivel.
 * 
 * HINT: Parcurge în level order și găsește maximul pentru fiecare nivel
 * 
 * Exemplu:
 * Input: Tree
 * Output: [1, 3, 5] (maxime pe nivele)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția largestValues
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 81 - Binary Tree: Level Order BFS ===\n\n");
    
    System.out.println("Exercițiu 1: Level Order Traversal\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Level Order cu Separare Nivele\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Level Order cu Return Array\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Average of Levels\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Largest Value in Each Level\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
