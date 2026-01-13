public class Exercises {

/*
 * Day 159 - DP: 1D DP Probleme Complexe
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Maximum Product Subarray
 * ============================================
 * 
 * Găsește produsul maxim al unui subarray.
 * 
 * HINT: Păstrează atât max cât și min (pentru numere negative)
 * HINT: maxProd(i) = max(nums[i], maxProd(i-1) * nums[i], minProd(i-1) * nums[i])
 * 
 * Exemplu:
 * Input: nums = [2, 3, -2, 4]
 * Output: 6 ([2, 3])
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția maxProduct
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Best Time to Buy and Sell Stock
 * ============================================
 * 
 * Găsește profitul maxim dintr-o tranzacție (cumpărare și vânzare).
 * 
 * HINT: Păstrează prețul minim văzut până acum
 * HINT: maxProfit = max(maxProfit, prices[i] - minPrice)
 * 
 * Exemplu:
 * Input: prices = [7, 1, 5, 3, 6, 4]
 * Output: 5 (cumpără la 1, vinde la 6)
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția maxProfit
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Jump Game
 * ============================================
 * 
 * Verifică dacă poți ajunge la ultimul index.
 * 
 * HINT: Păstrează distanța maximă la care poți ajunge
 * HINT: maxReach = max(maxReach, i + nums[i])
 * HINT: Dacă maxReach < i, return false
 * 
 * Exemplu:
 * Input: nums = [2, 3, 1, 1, 4]
 * Output: true
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția canJump
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Jump Game II
 * ============================================
 * 
 * Găsește numărul minim de salturi pentru a ajunge la ultimul index.
 * 
 * HINT: Păstrează numărul de salturi și distanța maximă
 * HINT: Dacă i == maxReach, increment jumps și actualizează maxReach
 * 
 * Exemplu:
 * Input: nums = [2, 3, 1, 1, 4]
 * Output: 2
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția jump
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Longest Valid Parentheses
 * ============================================
 * 
 * Găsește lungimea celei mai lungi secvențe valide de paranteze.
 * 
 * HINT: dp[i] = lungimea celei mai lungi secvențe valide care se termină la i
 * HINT: Dacă s[i] == ')', verifică s[i-1]
 * 
 * Exemplu:
 * Input: "(()"
 * Output: 2
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția longestValidParentheses
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 159 - DP: 1D DP Probleme Complexe ===\n\n");
    
    System.out.println("Exercițiu 1: Maximum Product Subarray\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Best Time to Buy and Sell Stock\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Jump Game\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Jump Game II\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Longest Valid Parentheses\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
