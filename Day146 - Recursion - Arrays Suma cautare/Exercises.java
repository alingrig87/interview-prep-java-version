import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 146 - Recursion: Arrays - Sumă, Căutare
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Sumă Array Recursiv
 * ============================================
 * 
 * Scrie o funcție recursivă care calculează suma elementelor unui array.
 * 
 * HINT: sum(arr, n) = arr[0] + sum(arr+1, n-1)
 * HINT: Base case: n == 0 return 0
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5
 * Output: 15
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția sumArray
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Căutare Element în Array
 * ============================================
 * 
 * Scrie o funcție recursivă care caută un element într-un array.
 * 
 * HINT: search(arr, n, val) = (arr[0] == val) || search(arr+1, n-1, val)
 * HINT: Base case: n == 0 return 0
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5, val = 3
 * Output: 1 (găsit)
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția searchArray
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Maxim în Array
 * ============================================
 * 
 * Scrie o funcție recursivă care găsește elementul maxim dintr-un array.
 * 
 * HINT: max(arr, n) = max(arr[0], max(arr+1, n-1))
 * HINT: Base case: n == 1 return arr[0]
 * 
 * Exemplu:
 * Input: arr = [3, 1, 4, 2, 5], n = 5
 * Output: 5
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția maxArray
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Verificare Array Sortat
 * ============================================
 * 
 * Scrie o funcție recursivă care verifică dacă un array este sortat.
 * 
 * HINT: isSorted(arr, n) = (arr[0] <= arr[1]) && isSorted(arr+1, n-1)
 * HINT: Base case: n <= 1 return 1
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5
 * Output: 1 (sortat)
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția isSorted
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Inversare Array Recursiv
 * ============================================
 * 
 * Scrie o funcție recursivă care inversează un array.
 * 
 * HINT: swap(arr[0], arr[n-1]), apoi reverse(arr+1, n-2)
 * HINT: Base case: n <= 1 return
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5
 * Output: [5, 4, 3, 2, 1]
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția reverseArray
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 146 - Recursion: Arrays - Sumă, Căutare ===\n\n");
    
    System.out.println("Exercițiu 1: Sumă Array Recursiv\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Căutare Element în Array\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Maxim în Array\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Verificare Array Sortat\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Inversare Array Recursiv\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
