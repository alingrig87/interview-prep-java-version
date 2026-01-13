import java.util.Queue;
import java.util.LinkedList;

public class Exercises {

/*
 * Day 56 - Queue: BFS Level Order Traversal
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class Node {
    int data;
    Node left;
    Node right;
};

class Queue {
    Node data[MAX_SIZE];
    int front;
    int rear;
};

/* ============================================
 * EXERCIȚIU 1: Level Order Traversal Binary Tree
 * ============================================
 * 
 * Scrie o funcție care parcurge un binary tree în level order (BFS).
 * 
 * HINT: Folosește queue pentru a stoca nodurile
 * HINT: Procesează nodurile nivel cu nivel
 * 
 * Exemplu:
 * Input: Tree cu 3 nivele
 * Output: Elemente afișate nivel cu nivel
 */
    public static void exercitiu1() {
        // TODO: Implementează level order traversal
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Level Order cu Separare Nivele
 * ============================================
 * 
 * Scrie o funcție care parcurge tree-ul în level order și separă
 * elementele pe nivele.
 * 
 * HINT: Folosește un marker sau numără elementele pe nivel
 * HINT: Afișează fiecare nivel pe o linie separată
 * 
 * Exemplu:
 * Input: Tree
 * Output: 
 * Level 0: 1
 * Level 1: 2 3
 * Level 2: 4 5 6
 */
    public static void exercitiu2() {
        // TODO: Implementează level order cu separare
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Zigzag Level Order
 * ============================================
 * 
 * Scrie o funcție care parcurge tree-ul în zigzag (alternând direcția).
 * 
 * HINT: Folosește două stack-uri sau inversează direcția la fiecare nivel
 * 
 * Exemplu:
 * Input: Tree
 * Output: 
 * Level 0: 1
 * Level 1: 3 2
 * Level 2: 4 5 6
 */
    public static void exercitiu3() {
        // TODO: Implementează zigzag level order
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
 * Output: [1.0, 2.5, 5.0] (medii pe nivele)
 */
    public static void exercitiu4() {
        // TODO: Implementează average of levels
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Right Side View
 * ============================================
 * 
 * Scrie o funcție care returnează elementele văzute din dreapta
 * (ultimul element de la fiecare nivel).
 * 
 * HINT: Parcurge în level order și ține minte ultimul element de la fiecare nivel
 * 
 * Exemplu:
 * Input: Tree
 * Output: [1, 3, 6] (elementele din dreapta)
 */
    public static void exercitiu5() {
        // TODO: Implementează right side view
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 56 - Queue: BFS Level Order Traversal ===\n\n");
    
    System.out.println("Exercițiu 1: Level Order Traversal Binary Tree\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Level Order cu Separare Nivele\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Zigzag Level Order\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Average of Levels\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Right Side View\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
