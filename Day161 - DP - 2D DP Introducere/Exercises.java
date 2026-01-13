public class Exercises {

/*
 * Day 161 - DP: 2D DP Introducere
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Unique Paths
 * ============================================
 * 
 * Găsește numărul de căi unice de la (0,0) la (m-1, n-1).
 * 
 * HINT: dp[i][j] = dp[i-1][j] + dp[i][j-1]
 * HINT: Base cases: dp[0][j] = 1, dp[i][0] = 1
 * 
 * Exemplu:
 * Input: m = 3, n = 7
 * Output: 28
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția uniquePaths
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Minimum Path Sum
 * ============================================
 * 
 * Găsește suma minimă a unei căi de la (0,0) la (m-1, n-1).
 * 
 * HINT: dp[i][j] = grid[i][j] + min(dp[i-1][j], dp[i][j-1])
 * HINT: Base cases: dp[0][0] = grid[0][0]
 * 
 * Exemplu:
 * Input: grid = [[1,3,1],[1,5,1],[4,2,1]]
 * Output: 7
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția minPathSum
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: 2D DP - Sumă Submatrix
 * ============================================
 * 
 * Calculează suma unui submatrix folosind 2D DP.
 * 
 * HINT: Construiește un prefix sum 2D
 * HINT: sum[i][j] = sum[i-1][j] + sum[i][j-1] - sum[i-1][j-1] + grid[i][j]
 * 
 * Exemplu:
 * Input: grid și coordonate submatrix
 * Output: Suma submatrix
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția submatrixSum
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: 2D DP - Maxim în Grid
 * ============================================
 * 
 * Găsește valoarea maximă într-un grid folosind 2D DP.
 * 
 * HINT: dp[i][j] = max(dp[i-1][j], dp[i][j-1], grid[i][j])
 * 
 * Exemplu:
 * Input: grid cu valori
 * Output: Valoarea maximă
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția maxInGrid
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: 2D DP - Număr Căi cu Obstacole
 * ============================================
 * 
 * Găsește numărul de căi într-un grid cu obstacole.
 * 
 * HINT: Dacă grid[i][j] == 1, dp[i][j] = 0
 * HINT: Altfel, dp[i][j] = dp[i-1][j] + dp[i][j-1]
 * 
 * Exemplu:
 * Input: grid cu obstacole (1)
 * Output: Numărul de căi
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția uniquePathsWithObstacles
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 161 - DP: 2D DP Introducere ===\n\n");
    
    System.out.println("Exercițiu 1: Unique Paths\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Minimum Path Sum\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: 2D DP - Sumă Submatrix\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: 2D DP - Maxim în Grid\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: 2D DP - Număr Căi cu Obstacole\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
