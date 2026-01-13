import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 23 - Arrays: Kadane's Algorithm - Sumă maximă
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Kadane's Algorithm - Implementare de Bază
 * ============================================
 * 
 * Scrie o funcție care găsește suma maximă a unui subarray continuu
 * folosind algoritmul lui Kadane.
 * 
 * HINT: Menține suma curentă și suma maximă
 * HINT: Pentru fiecare element, actualizează suma curentă = max(arr[i], suma_curentă + arr[i])
 * HINT: Actualizează suma maximă = max(suma_maximă, suma_curentă)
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
 * EXERCIȚIU 2: Kadane's Algorithm - Găsire Indicii
 * ============================================
 * 
 * Scrie o funcție care găsește nu doar suma maximă, ci și indicii
 * subarray-ului care produce această sumă.
 * 
 * HINT: Modifică algoritmul pentru a ține minte start și end indicii
 * HINT: Când resetezi suma curentă, actualizează start index
 * HINT: Când actualizezi maximul, actualizează end index
 * 
 * Exemplu:
 * Input: arr = [-2, 1, -3, 4, -1, 2, 1, -5, 4], n = 9
 * Output: suma = 6, indicii (3, 6)
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția cu indicii
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Kadane's Algorithm - Versiune Recursivă
 * ============================================
 * 
 * Scrie o versiune recursivă a algoritmului lui Kadane folosind
 * divide and conquer.
 * 
 * HINT: Împarte array-ul în două jumătăți
 * HINT: Suma maximă poate fi în stânga, dreapta sau traversând mijlocul
 * HINT: Combină rezultatele
 * 
 * Exemplu:
 * Input: arr = [-2, 1, -3, 4, -1, 2, 1, -5, 4], n = 9
 * Output: 6
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția recursivă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Kadane's Algorithm - Produs Maxim
 * ============================================
 * 
 * Scrie o funcție care găsește produsul maxim al unui subarray continuu.
 * 
 * HINT: Similar cu Kadane, dar trebuie să ții minte și produsul minim
 * HINT: Produsul poate deveni maxim când înmulțești cu un număr negativ
 * HINT: Menține atât max_prod cât și min_prod
 * 
 * Exemplu:
 * Input: arr = [2, 3, -2, 4], n = 4
 * Output: 6 (subarray [2, 3])
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția pentru produs maxim
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Kadane's Algorithm - Sumă Maximă Circular
 * ============================================
 * 
 * Scrie o funcție care găsește suma maximă a unui subarray
 * într-un array circular.
 * 
 * HINT: Cazul 1: Subarray-ul nu se înfășoară (Kadane normal)
 * HINT: Cazul 2: Subarray-ul se înfășoară (suma_totală - suma_minimă)
 * HINT: Returnează maximul dintre cele două cazuri
 * 
 * Exemplu:
 * Input: arr = [5, -3, 5], n = 3
 * Output: 10 (subarray [5, -3, 5] se înfășoară)
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția pentru array circular
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 23 - Arrays: Kadane's Algorithm - Sumă maximă ===\n\n");
    
    System.out.println("Exercițiu 1: Kadane's Algorithm - Implementare de Bază\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Kadane's Algorithm - Găsire Indicii\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Kadane's Algorithm - Versiune Recursivă\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Kadane's Algorithm - Produs Maxim\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Kadane's Algorithm - Sumă Maximă Circular\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
