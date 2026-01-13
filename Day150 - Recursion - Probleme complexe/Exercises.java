public class Exercises {

/*
 * Day 150 - Recursion: Probleme Complexe
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Word Search
 * ============================================
 * 
 * Caută un cuvânt într-un grid 2D folosind backtracking.
 * 
 * HINT: Folosește DFS cu backtracking
 * HINT: Marchează celulele vizitate
 * HINT: Explorează toate direcțiile (4 direcții)
 * 
 * Exemplu:
 * Input: grid = [["A","B","C"],["D","E","F"]], word = "ABE"
 * Output: true
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția wordSearch
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Sudoku Solver (Simplificat)
 * ============================================
 * 
 * Rezolvă un puzzle Sudoku folosind backtracking.
 * 
 * HINT: Găsește celula goală
 * HINT: Încearcă numere de la 1 la 9
 * HINT: Verifică validitatea
 * HINT: Continuă recursiv sau backtrack
 * 
 * Exemplu:
 * Input: grid Sudoku parțial
 * Output: grid Sudoku complet
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția solveSudoku
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: N-Queens
 * ============================================
 * 
 * Plasează n regine pe o tablă n×n astfel încât să nu se atace.
 * 
 * HINT: Folosește backtracking
 * HINT: Verifică coliziuni (linie, coloană, diagonală)
 * HINT: Base case: toate reginele plasate
 * 
 * Exemplu:
 * Input: n = 4
 * Output: 2 soluții
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția solveNQueens
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Unique Paths III
 * ============================================
 * 
 * Găsește toate căile unice într-un grid care vizitează toate celulele libere.
 * 
 * HINT: Folosește backtracking
 * HINT: Marchează celulele vizitate
 * HINT: Verifică dacă toate celulele au fost vizitate
 * 
 * Exemplu:
 * Input: grid cu start, end, și obstacole
 * Output: numărul de căi unice
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția uniquePathsIII
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Expression Add Operators
 * ============================================
 * 
 * Adaugă operatori (+, -, *) între cifre pentru a obține o sumă țintă.
 * 
 * HINT: Folosește backtracking
 * HINT: Explorează toate combinațiile de operatori
 * HINT: Evaluează expresia la fiecare pas
 * 
 * Exemplu:
 * Input: "123", target = 6
 * Output: ["1+2+3", "1*2*3"]
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția addOperators
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 150 - Recursion: Probleme Complexe ===\n\n");
    
    System.out.println("Exercițiu 1: Word Search\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Sudoku Solver\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: N-Queens\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Unique Paths III\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Expression Add Operators\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
