public class Exercises {

/*
 * Day 154 - DP: 1D DP Climbing Stairs
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Climbing Stairs
 * ============================================
 * 
 * Calculează numărul de moduri de a urca n trepte (1 sau 2 trepte odată).
 * 
 * HINT: ways(n) = ways(n-1) + ways(n-2)
 * HINT: Base cases: ways(0)=1, ways(1)=1
 * 
 * Exemplu:
 * Input: n = 5
 * Output: 8
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția climbStairs
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Climbing Stairs cu 3 Trepte
 * ============================================
 * 
 * Calculează numărul de moduri de a urca n trepte (1, 2 sau 3 trepte odată).
 * 
 * HINT: ways(n) = ways(n-1) + ways(n-2) + ways(n-3)
 * HINT: Base cases: ways(0)=1, ways(1)=1, ways(2)=2
 * 
 * Exemplu:
 * Input: n = 5
 * Output: 13
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția climbStairs3
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Min Cost Climbing Stairs
 * ============================================
 * 
 * Găsește costul minim pentru a urca scara (fiecare treaptă are un cost).
 * 
 * HINT: minCost(n) = cost[n] + min(minCost(n-1), minCost(n-2))
 * HINT: Poți începe de la treapta 0 sau 1
 * 
 * Exemplu:
 * Input: cost = [10, 15, 20]
 * Output: 15
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția minCostClimbingStairs
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Climbing Stairs Optimizat
 * ============================================
 * 
 * Implementează Climbing Stairs folosind doar 2 variabile (optimizare spațiu).
 * 
 * HINT: Nu ai nevoie de tot array-ul
 * HINT: Doar ultimele 2 valori
 * 
 * Exemplu:
 * Input: n = 5
 * Output: 8
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția climbStairsOptimized
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Climbing Stairs cu Restricții
 * ============================================
 * 
 * Calculează numărul de moduri cu restricții (nu poți urca 2 trepte consecutive).
 * 
 * HINT: Modifică recurența pentru a evita 2 trepte consecutive
 * HINT: ways(n) = ways(n-1) + ways(n-3) (dacă ai urcat 1, următorul poate fi 1 sau 2)
 * 
 * Exemplu:
 * Input: n = 5
 * Output: 4
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția climbStairsRestricted
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 154 - DP: 1D DP Climbing Stairs ===\n\n");
    
    System.out.println("Exercițiu 1: Climbing Stairs\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Climbing Stairs cu 3 Trepte\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Min Cost Climbing Stairs\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Climbing Stairs Optimizat\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Climbing Stairs cu Restricții\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
