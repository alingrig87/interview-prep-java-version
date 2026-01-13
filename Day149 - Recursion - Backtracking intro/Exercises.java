public class Exercises {

/*
 * Day 149 - Recursion: Backtracking Intro
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Generate Parentheses
 * ============================================
 * 
 * Generează toate combinațiile valide de n perechi de paranteze.
 * 
 * HINT: Folosește backtracking
 * HINT: Adaugă '(' dacă open < n
 * HINT: Adaugă ')' dacă close < open
 * 
 * Exemplu:
 * Input: n = 3
 * Output: ["((()))", "(()())", "(())()", "()(())", "()()()"]
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția generateParentheses
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Letter Combinations of Phone Number
 * ============================================
 * 
 * Generează toate combinațiile de litere pentru un număr de telefon.
 * 
 * HINT: Folosește backtracking
 * HINT: Pentru fiecare cifră, explorează toate literele posibile
 * 
 * Exemplu:
 * Input: "23"
 * Output: ["ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"]
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția letterCombinations
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Subset Generation
 * ============================================
 * 
 * Generează toate subset-urile unui array folosind backtracking.
 * 
 * HINT: Pentru fiecare element, alege să-l incluzi sau nu
 * HINT: Explorează ambele opțiuni
 * 
 * Exemplu:
 * Input: [1, 2, 3]
 * Output: [[], [1], [2], [3], [1,2], [1,3], [2,3], [1,2,3]]
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția generateSubsets
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Path Finding
 * ============================================
 * 
 * Găsește toate căile într-un grid de la (0,0) la (m-1, n-1).
 * 
 * HINT: Folosește backtracking
 * HINT: Poți merge doar dreapta sau jos
 * HINT: Marchează celulele vizitate
 * 
 * Exemplu:
 * Input: grid 2x2
 * Output: 2 căi
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția findAllPaths
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: N-Queens (Simplificat)
 * ============================================
 * 
 * Plasează n regine pe o tablă n×n astfel încât să nu se atace.
 * 
 * HINT: Folosește backtracking
 * HINT: Verifică coliziuni la fiecare plasare
 * HINT: Base case: toate reginele plasate
 * 
 * Exemplu:
 * Input: n = 4
 * Output: 2 soluții
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția solveNQueens
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 149 - Recursion: Backtracking Intro ===\n\n");
    
    System.out.println("Exercițiu 1: Generate Parentheses\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Letter Combinations\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Subset Generation\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Path Finding\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: N-Queens (Simplificat)\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
