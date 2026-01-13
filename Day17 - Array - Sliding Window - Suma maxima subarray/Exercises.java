import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 17 - Arrays: Sliding Window - Sumă maximă subarray
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Sumă Maximă Subarray - Kadane's Algorithm
 * ============================================
 * 
 * Scrie o funcție care găsește suma maximă a unui subarray continuu
 * folosind algoritmul lui Kadane.
 * 
 * HINT: Menține suma curentă și suma maximă
 * HINT: Dacă suma curentă devine negativă, reseteaz-o la 0
 * HINT: Actualizează suma maximă la fiecare iterație
 * 
 * Exemplu:
 * Input: arr = [-2, 1, -3, 4, -1, 2, 1, -5, 4], n = 9
 * Output: 6 (subarray [4, -1, 2, 1])
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Kadane's algorithm
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Găsire Indicii Subarray-ului cu Sumă Maximă
 * ============================================
 * 
 * Scrie o funcție care găsește nu doar suma maximă, ci și indicii
 * subarray-ului care produce această sumă.
 * 
 * HINT: Modifică Kadane's algorithm pentru a ține minte indicii
 * HINT: Când resetezi suma, actualizează start index
 * HINT: Când actualizezi maximul, actualizează end index
 * 
 * Exemplu:
 * Input: arr = [-2, 1, -3, 4, -1, 2, 1, -5, 4], n = 9
 * Output: suma = 6, indicii (3, 6)
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care găsește și indicii
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Sumă Maximă Subarray Circular
 * ============================================
 * 
 * Scrie o funcție care găsește suma maximă a unui subarray
 * într-un array circular (ultimul element este urmat de primul).
 * 
 * HINT: Cazul 1: Subarray-ul nu se înfășoară (folosește Kadane normal)
 * HINT: Cazul 2: Subarray-ul se înfășoară (suma_totală - suma_minimă)
 * HINT: Returnează maximul dintre cele două cazuri
 * 
 * Exemplu:
 * Input: arr = [5, -3, 5], n = 3
 * Output: 10 (subarray [5, -3, 5] se înfășoară)
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția pentru array circular
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Sumă Maximă Subarray cu Lungime Minimă
 * ============================================
 * 
 * Scrie o funcție care găsește subarray-ul cu suma maximă,
 * dar care are cel puțin k elemente.
 * 
 * HINT: Folosește sliding window de lungime minimă k
 * HINT: Calculează prefix sum pentru eficiență
 * HINT: Pentru fiecare poziție, verifică toate subarray-urile care încep înainte
 * 
 * Exemplu:
 * Input: arr = [2, 1, 3, 4, 5], n = 5, k = 2
 * Output: 9 (subarray [4, 5] sau [3, 4, 5])
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția cu lungime minimă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Sumă Maximă Subarray cu Restricții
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
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția cu restricții
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 17 - Arrays: Sliding Window - Sumă maximă subarray ===\n\n");
    
    System.out.println("Exercițiu 1: Sumă Maximă Subarray - Kadane's Algorithm\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Găsire Indicii Subarray-ului cu Sumă Maximă\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Sumă Maximă Subarray Circular\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Sumă Maximă Subarray cu Lungime Minimă\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Sumă Maximă Subarray cu Restricții\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
