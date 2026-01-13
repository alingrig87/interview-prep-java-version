import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 16 - Arrays: Sliding Window - Introducere
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Sumă Subarray de Lungime Fixă
 * ============================================
 * 
 * Scrie o funcție care calculează suma tuturor subarray-urilor
 * de lungime k dintr-un array.
 * 
 * HINT: Folosește sliding window de lungime fixă k
 * HINT: Calculează suma primului window
 * HINT: Pentru fiecare următor window, scade primul element și adaugă noul element
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5, k = 3
 * Output: Sumele: 6, 9, 12 (pentru [1,2,3], [2,3,4], [3,4,5])
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția cu sliding window
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Maximul Sumelor Subarray de Lungime Fixă
 * ============================================
 * 
 * Scrie o funcție care găsește suma maximă a unui subarray de lungime k.
 * 
 * HINT: Similar cu exercițiul anterior, dar ții minte maximul
 * 
 * Exemplu:
 * Input: arr = [2, 1, 5, 1, 3, 2], n = 6, k = 3
 * Output: 9 (subarray [5, 1, 3])
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care găsește suma maximă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Media Subarray-urilor de Lungime Fixă
 * ============================================
 * 
 * Scrie o funcție care calculează media tuturor subarray-urilor
 * de lungime k și returnează array-ul cu mediile.
 * 
 * HINT: Folosește sliding window
 * HINT: Calculează media pentru fiecare window
 * 
 * Exemplu:
 * Input: arr = [1, 3, 2, 6, -1, 4, 1, 8, 2], n = 9, k = 5
 * Output: [2.2, 2.8, 2.4, 3.6, 2.8]
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care calculează mediile
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Subarray cu Sumă Maximă (Kadane's Algorithm)
 * ============================================
 * 
 * Scrie o funcție care găsește subarray-ul cu suma maximă
 * folosind sliding window (variabilă).
 * 
 * HINT: Folosește Kadane's algorithm
 * HINT: Menține suma curentă și suma maximă
 * HINT: Dacă suma curentă devine negativă, reseteaz-o la 0
 * 
 * Exemplu:
 * Input: arr = [-2, 1, -3, 4, -1, 2, 1, -5, 4], n = 9
 * Output: 6 (subarray [4, -1, 2, 1])
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Kadane's algorithm
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Subarray cu Sumă Minimă
 * ============================================
 * 
 * Scrie o funcție care găsește subarray-ul cu suma minimă
 * folosind sliding window.
 * 
 * HINT: Similar cu Kadane, dar cauți minimul
 * HINT: Dacă suma curentă devine pozitivă, reseteaz-o la 0
 * 
 * Exemplu:
 * Input: arr = [3, -4, 2, -3, -1, 7, -5], n = 7
 * Output: -6 (subarray [-4, 2, -3, -1])
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care găsește suma minimă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 16 - Arrays: Sliding Window - Introducere ===\n\n");
    
    System.out.println("Exercițiu 1: Sumă Subarray de Lungime Fixă\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Maximul Sumelor Subarray de Lungime Fixă\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Media Subarray-urilor de Lungime Fixă\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Subarray cu Sumă Maximă (Kadane's Algorithm)\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Subarray cu Sumă Minimă\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
