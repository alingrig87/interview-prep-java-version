public class Exercises {

/*
 * Day 155 - DP: 1D DP House Robber
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: House Robber
 * ============================================
 * 
 * Găsește suma maximă pe care o poți fura fără să jefuiești case consecutive.
 * 
 * HINT: rob(i) = max(rob(i-1), rob(i-2) + nums[i])
 * HINT: Base cases: rob(-1)=0, rob(0)=nums[0]
 * 
 * Exemplu:
 * Input: nums = [2, 7, 9, 3, 1]
 * Output: 12 (2 + 9 + 1)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția rob
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: House Robber II (Circular)
 * ============================================
 * 
 * Similar cu House Robber, dar casele sunt aranjate în cerc.
 * 
 * HINT: Prima și ultima casă sunt adiacente
 * HINT: Rezolvă pentru [0..n-2] și [1..n-1]
 * HINT: Returnează maximul
 * 
 * Exemplu:
 * Input: nums = [2, 3, 2]
 * Output: 3
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția robCircular
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: House Robber III (Tree)
 * ============================================
 * 
 * Casele sunt aranjate într-un binary tree.
 * 
 * HINT: Pentru fiecare nod, decide să-l jefuiești sau nu
 * HINT: Dacă jefuiești nodul, nu poți jefui copiii
 * HINT: Dacă nu jefuiești, poți jefui copiii
 * 
 * Exemplu:
 * Input: Tree cu valori
 * Output: Suma maximă
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția robTree
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: House Robber Optimizat
 * ============================================
 * 
 * Implementează House Robber folosind doar 2 variabile.
 * 
 * HINT: Nu ai nevoie de tot array-ul
 * HINT: Doar ultimele 2 valori
 * 
 * Exemplu:
 * Input: nums = [2, 7, 9, 3, 1]
 * Output: 12
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția robOptimized
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: House Robber cu K Case
 * ============================================
 * 
 * Nu poți jefui mai mult de k case consecutive.
 * 
 * HINT: Modifică recurența pentru a ține cont de k
 * HINT: rob(i, k) = max(rob(i-1, k), rob(i-2, k-1) + nums[i])
 * 
 * Exemplu:
 * Input: nums = [2, 7, 9, 3, 1], k = 2
 * Output: 16
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția robK
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 155 - DP: 1D DP House Robber ===\n\n");
    
    System.out.println("Exercițiu 1: House Robber\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: House Robber II (Circular)\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: House Robber III (Tree)\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: House Robber Optimizat\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: House Robber cu K Case\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
