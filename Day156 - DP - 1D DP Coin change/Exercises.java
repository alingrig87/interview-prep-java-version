public class Exercises {

/*
 * Day 156 - DP: 1D DP Coin Change
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Coin Change
 * ============================================
 * 
 * Găsește numărul minim de monede pentru a forma suma.
 * 
 * HINT: minCoins(amount) = min(minCoins(amount - coin[i]) + 1)
 * HINT: Base case: amount == 0 return 0
 * HINT: amount < 0 return -1
 * 
 * Exemplu:
 * Input: coins = [1, 3, 4], amount = 6
 * Output: 2 (3 + 3)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția coinChange
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Coin Change 2 (Număr de moduri)
 * ============================================
 * 
 * Găsește numărul de moduri de a forma suma (nu numărul minim).
 * 
 * HINT: ways(amount) = sum(ways(amount - coin[i])) pentru toate monedele
 * HINT: Base case: ways(0) = 1
 * 
 * Exemplu:
 * Input: coins = [1, 2, 5], amount = 5
 * Output: 4
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția coinChange2
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Coin Change Bottom-up
 * ============================================
 * 
 * Implementează Coin Change folosind bottom-up.
 * 
 * HINT: Construiește de la 0 la amount
 * HINT: dp[i] = min(dp[i], dp[i - coin[j]] + 1)
 * 
 * Exemplu:
 * Input: coins = [1, 3, 4], amount = 6
 * Output: 2
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția coinChangeBottomUp
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Coin Change cu Restricții
 * ============================================
 * 
 * Fiecare monedă poate fi folosită doar o dată.
 * 
 * HINT: Modifică recurența pentru a evita reutilizarea
 * HINT: Folosește o dimensiune suplimentară pentru monede
 * 
 * Exemplu:
 * Input: coins = [1, 3, 4], amount = 6
 * Output: -1 (imposibil cu o monedă de fiecare)
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția coinChangeRestricted
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Coin Change - Reconstruire Soluție
 * ============================================
 * 
 * Găsește nu doar numărul minim, ci și monedele folosite.
 * 
 * HINT: Păstrează un array parent pentru a reconstrui soluția
 * HINT: parent[i] = moneda folosită pentru a ajunge la i
 * 
 * Exemplu:
 * Input: coins = [1, 3, 4], amount = 6
 * Output: [3, 3] (monedele folosite)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția coinChangeWithPath
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 156 - DP: 1D DP Coin Change ===\n\n");
    
    System.out.println("Exercițiu 1: Coin Change\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Coin Change 2\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Coin Change Bottom-up\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Coin Change cu Restricții\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Coin Change - Reconstruire Soluție\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
