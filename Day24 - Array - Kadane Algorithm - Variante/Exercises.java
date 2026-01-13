import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 24 - Arrays: Kadane's Algorithm - Variante
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Sumă Minimă Subarray
 * ============================================
 * 
 * Scrie o funcție care găsește suma minimă a unui subarray continuu
 * folosind o variantă a algoritmului lui Kadane.
 * 
 * HINT: Similar cu Kadane, dar cauți minimul
 * HINT: Actualizează suma curentă = min(arr[i], suma_curentă + arr[i])
 * 
 * Exemplu:
 * Input: arr = [3, -4, 2, -3, -1, 7, -5], n = 7
 * Output: -6 (subarray [-4, 2, -3, -1])
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția pentru suma minimă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Sumă Maximă Subarray cu Lungime Minimă
 * ============================================
 * 
 * Scrie o funcție care găsește subarray-ul cu suma maximă,
 * dar care are cel puțin k elemente.
 * 
 * HINT: Folosește prefix sum și sliding window
 * HINT: Pentru fiecare poziție, găsește minimul prefix sum anterior
 *       care este la distanță cel puțin k
 * 
 * Exemplu:
 * Input: arr = [2, 1, 3, 4, 5], n = 5, k = 2
 * Output: 9 (subarray [4, 5] sau [3, 4, 5])
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția cu lungime minimă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Sumă Maximă Subarray cu Restricții
 * ============================================
 * 
 * Scrie o funcție care găsește suma maximă a unui subarray,
 * dar nu poate conține elemente adiacente negative consecutive.
 * 
 * HINT: Modifică Kadane's algorithm
 * HINT: Când întâlnești un număr negativ, verifică dacă următorul este și el negativ
 * HINT: Dacă da, resetează suma curentă
 * 
 * Exemplu:
 * Input: arr = [1, -2, -3, 4, 5, -1, 2], n = 7
 * Output: 9 (subarray [4, 5])
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția cu restricții
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Sumă Maximă Subarray cu K Elemente
 * ============================================
 * 
 * Scrie o funcție care găsește suma maximă a unui subarray
 * de exact k elemente.
 * 
 * HINT: Folosește sliding window de lungime fixă k
 * HINT: Calculează suma pentru fiecare window
 * HINT: Returnează maximul
 * 
 * Exemplu:
 * Input: arr = [2, 1, 5, 1, 3, 2], n = 6, k = 3
 * Output: 9 (subarray [5, 1, 3])
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția pentru k elemente
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Sumă Maximă Subarray 2D
 * ============================================
 * 
 * Scrie o funcție care găsește suma maximă a unei submatrice
 * folosind o variantă 2D a algoritmului lui Kadane.
 * 
 * HINT: Pentru fiecare pereche de coloane, calculează suma pe rânduri
 * HINT: Aplică Kadane pe array-ul de sume
 * 
 * Exemplu:
 * Input: matrix = [[1,2,-1],[-2,0,1],[3,1,2]]
 * Output: 6 (submatrice [[3,1,2]])
 */
    public static void exercitiu5() {
        // TODO: Declară o matrice de test
        // TODO: Scrie funcția pentru matrice 2D
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 24 - Arrays: Kadane's Algorithm - Variante ===\n\n");
    
    System.out.println("Exercițiu 1: Sumă Minimă Subarray\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Sumă Maximă Subarray cu Lungime Minimă\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Sumă Maximă Subarray cu Restricții\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Sumă Maximă Subarray cu K Elemente\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Sumă Maximă Subarray 2D\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
