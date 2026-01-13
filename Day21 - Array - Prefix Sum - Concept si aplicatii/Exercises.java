import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 21 - Arrays: Prefix Sum - Concept și Aplicații
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Construire Prefix Sum Array
 * ============================================
 * 
 * Scrie o funcție care construiește un array de prefix sum
 * dintr-un array dat.
 * 
 * HINT: prefix[i] = suma elementelor de la index 0 la i
 * HINT: prefix[0] = arr[0]
 * HINT: prefix[i] = prefix[i-1] + arr[i] pentru i > 0
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5
 * Output: prefix = [1, 3, 6, 10, 15]
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care construiește prefix sum
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Sumă Subarray folosind Prefix Sum
 * ============================================
 * 
 * Scrie o funcție care calculează suma unui subarray [i, j]
 * folosind prefix sum în timp O(1).
 * 
 * HINT: Suma subarray [i, j] = prefix[j] - prefix[i-1]
 * HINT: Dacă i == 0, suma = prefix[j]
 * 
 * Exemplu:
 * Input: prefix = [1, 3, 6, 10, 15], i = 1, j = 3
 * Output: 9 (suma elementelor de la index 1 la 3)
 */
    public static void exercitiu2() {
        // TODO: Declară un prefix sum array de test
        // TODO: Scrie funcția care calculează suma subarray
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Sumă Subarray pentru Multiple Query-uri
 * ============================================
 * 
 * Scrie o funcție care răspunde la multiple query-uri despre
 * suma subarray-urilor folosind prefix sum.
 * 
 * HINT: Construiește prefix sum o dată
 * HINT: Pentru fiecare query [i, j], calculează suma în O(1)
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], queries = [(0,2), (1,3), (2,4)]
 * Output: [6, 9, 12]
 */
    public static void exercitiu3() {
        // TODO: Declară un array și query-uri de test
        // TODO: Scrie funcția care răspunde la query-uri
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Prefix Sum 2D - Sumă Submatrix
 * ============================================
 * 
 * Scrie o funcție care construiește prefix sum 2D pentru o matrice
 * și calculează suma unei submatrice în timp O(1).
 * 
 * HINT: prefix[i][j] = suma elementelor din submatricea [0,0] la [i,j]
 * HINT: Suma submatrice [r1,c1] la [r2,c2] = prefix[r2][c2] - prefix[r1-1][c2] 
 *       - prefix[r2][c1-1] + prefix[r1-1][c1-1]
 * 
 * Exemplu:
 * Input: matrix = [[1,2,3],[4,5,6],[7,8,9]], submatrix = (1,1) to (2,2)
 * Output: 28 (suma [5,6,8,9])
 */
    public static void exercitiu4() {
        // TODO: Declară o matrice de test
        // TODO: Scrie funcția pentru prefix sum 2D
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Range Sum Query - Immutable
 * ============================================
 * 
 * Scrie o structură de date care permite query-uri despre suma
 * subarray-urilor într-un array immutable (care nu se schimbă).
 * 
 * HINT: Construiește prefix sum în constructor
 * HINT: Implementează o funcție sumRange(i, j) care folosește prefix sum
 * 
 * Exemplu:
 * Input: arr = [-2, 0, 3, -5, 2, -1]
 * Query: sumRange(0, 2) -> 1
 * Query: sumRange(2, 5) -> -1
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Implementează structura de date
        // TODO: Testează query-urile
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 21 - Arrays: Prefix Sum - Concept și Aplicații ===\n\n");
    
    System.out.println("Exercițiu 1: Construire Prefix Sum Array\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Sumă Subarray folosind Prefix Sum\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Sumă Subarray pentru Multiple Query-uri\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Prefix Sum 2D - Sumă Submatrix\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Range Sum Query - Immutable\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
