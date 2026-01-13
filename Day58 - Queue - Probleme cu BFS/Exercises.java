import java.util.ArrayList;
import java.util.Arrays;
import java.util.Queue;
import java.util.LinkedList;

public class Exercises {

/*
 * Day 58 - Queue: Probleme cu BFS
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class Queue {
    int row;
    int col;
    int data[MAX_SIZE];
    int front;
    int rear;
};

/* ============================================
 * EXERCIȚIU 1: Number of Islands
 * ============================================
 * 
 * Scrie o funcție care numără insulele într-o matrice 2D
 * folosind BFS (1 = pământ, 0 = apă).
 * 
 * HINT: Parcurge matricea și când găsești 1, faci BFS pentru a marca toată insula
 * HINT: Incrementează contorul pentru fiecare insulă nouă
 * 
 * Exemplu:
 * Input: grid = [["1","1","0"],["0","1","0"],["0","0","1"]]
 * Output: 2 (două insule)
 */
    public static void exercitiu1() {
        // TODO: Implementează number of islands
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Rotting Oranges
 * ============================================
 * 
 * Scrie o funcție care calculează timpul necesar pentru ca toate portocalele
 * să putrezească (2 = putred, 1 = proaspăt, 0 = gol).
 * 
 * HINT: Folosește BFS multi-source (pornește de la toate portocalele putrede)
 * HINT: Calculează timpul necesar pentru a infecta toate
 * 
 * Exemplu:
 * Input: grid = [[2,1,1],[1,1,0],[0,1,1]]
 * Output: 4 (minute)
 */
    public static void exercitiu2() {
        // TODO: Implementează rotting oranges
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Shortest Path in Binary Matrix
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai scurt drum într-o matrice binară
 * de la (0,0) la (n-1, n-1) folosind BFS.
 * 
 * HINT: BFS găsește automat cel mai scurt drum
 * HINT: Poți merge în 8 direcții (inclusiv diagonal)
 * 
 * Exemplu:
 * Input: grid = [[0,1],[1,0]]
 * Output: 2 (lungimea drumului)
 */
    public static void exercitiu3() {
        // TODO: Implementează shortest path
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Word Ladder
 * ============================================
 * 
 * Scrie o funcție care găsește lungimea celei mai scurte secvențe de transformări
 * de la un cuvânt la altul (schimbă o literă la fiecare pas).
 * 
 * HINT: Folosește BFS pentru a găsi cel mai scurt drum
 * HINT: Construiește graful de cuvinte
 * 
 * Exemplu:
 * Input: beginWord = "hit", endWord = "cog", wordList = ["hot","dot","dog","lot","log","cog"]
 * Output: 5 (hit -> hot -> dot -> dog -> cog)
 */
    public static void exercitiu4() {
        // TODO: Implementează word ladder
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Perfect Squares
 * ============================================
 * 
 * Scrie o funcție care găsește numărul minim de pătrate perfecte
 * care sumă la n folosind BFS.
 * 
 * HINT: Construiește un graf unde fiecare nod este o sumă
 * HINT: Edge-urile reprezintă adăugarea unui pătrat perfect
 * HINT: BFS găsește numărul minim de pași
 * 
 * Exemplu:
 * Input: n = 12
 * Output: 3 (4 + 4 + 4)
 */
    public static void exercitiu5() {
        // TODO: Implementează perfect squares
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 58 - Queue: Probleme cu BFS ===\n\n");
    
    System.out.println("Exercițiu 1: Number of Islands\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Rotting Oranges\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Shortest Path in Binary Matrix\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Word Ladder\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Perfect Squares\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
