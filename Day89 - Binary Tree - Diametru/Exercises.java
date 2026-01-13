public class Exercises {

/*
 * Day 89 - Binary Tree: Diametru
  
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
 * EXERCIȚIU 1: Calculare Diametru Tree
 * ============================================
 * 
 * Scrie o funcție care calculează diametrul unui binary tree
 * (cel mai lung drum între oricare două noduri).
 * 
 * HINT: Diametrul poate trece prin root sau nu
 * HINT: Pentru fiecare nod: diametru = height(left) + height(right) + 1
 * HINT: Returnează maximul dintre toate diametrele
 * 
 * Exemplu:
 * Input: Tree
 * Output: Diametrul (numărul de noduri pe cel mai lung drum)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția diameter
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Diametru Optimizat
 * ============================================
 * 
 * Scrie o versiune optimizată care calculează diametrul într-o singură parcurgere.
 * 
 * HINT: Calculează înălțimea și diametrul simultan
 * HINT: Returnează ambele valori dintr-o funcție
 * 
 * Exemplu:
 * Input: Tree
 * Output: Diametrul calculat eficient
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția diameterOptimized
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Găsire Cale cu Diametru Maxim
 * ============================================
 * 
 * Scrie o funcție care găsește calea (nodurile) care formează diametrul.
 * 
 * HINT: Găsește cele mai îndepărtate două noduri
 * HINT: Construiește calea între ele
 * 
 * Exemplu:
 * Input: Tree
 * Output: Calea cu diametru maxim
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția findDiameterPath
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Diametru fără Root
 * ============================================
 * 
 * Scrie o funcție care calculează diametrul fără a include root-ul
 * (drumul între două frunze).
 * 
 * HINT: Similar cu diametru, dar fără root
 * HINT: Diametru = height(left) + height(right) (fără +1)
 * 
 * Exemplu:
 * Input: Tree
 * Output: Diametrul fără root
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția diameterWithoutRoot
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Longest Path Sum
 * ============================================
 * 
 * Scrie o funcție care găsește suma maximă a unui drum în tree
 * (nu neapărat diametrul, ci drumul cu suma maximă).
 * 
 * HINT: Similar cu diametru, dar calculează sume în loc de lungimi
 * 
 * Exemplu:
 * Input: Tree cu valori
 * Output: Suma maximă a unui drum
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția longestPathSum
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 89 - Binary Tree: Diametru ===\n\n");
    
    System.out.println("Exercițiu 1: Calculare Diametru Tree\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Diametru Optimizat\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Găsire Cale cu Diametru Maxim\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Diametru fără Root\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Longest Path Sum\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
