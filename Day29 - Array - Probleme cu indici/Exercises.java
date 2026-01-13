import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 29 - Arrays: Probleme cu indici
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Two Sum - Găsire Indicii cu Sumă Țintă
 * ============================================
 * 
 * Scrie o funcție care găsește doi indici astfel încât suma elementelor
 * la acești indici să fie egală cu ținta.
 * 
 * HINT: Folosește hash table pentru a stoca elemente și indicii lor
 * HINT: Pentru fiecare element, verifică dacă target - element există
 * 
 * Exemplu:
 * Input: arr = [2, 7, 11, 15], n = 4, target = 9
 * Output: (0, 1) sau indicii 0 și 1
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Two Sum
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Găsire Toate Perechile cu Sumă Țintă
 * ============================================
 * 
 * Scrie o funcție care găsește toate perechile de indici cu suma țintă.
 * 
 * HINT: Similar cu Two Sum, dar colectează toate perechile
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5, target = 6
 * Output: [(0, 4), (1, 3)]
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care găsește toate perechile
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Găsire Indici pentru Produs Țintă
 * ============================================
 * 
 * Scrie o funcție care găsește doi indici astfel încât produsul elementelor
 * la acești indici să fie egal cu ținta.
 * 
 * HINT: Similar cu Two Sum, dar folosește împărțire (target / element)
 * HINT: Atenție la cazurile speciale (zero, numere negative)
 * 
 * Exemplu:
 * Input: arr = [2, 3, 4, 5], n = 4, target = 12
 * Output: (1, 2) sau (2, 1)
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția pentru produs
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Găsire Indici pentru Subarray cu Sumă Țintă
 * ============================================
 * 
 * Scrie o funcție care găsește indicii unui subarray continuu
 * cu suma egală cu ținta.
 * 
 * HINT: Folosește prefix sum și hash table
 * HINT: Pentru fiecare prefix[i], caută dacă prefix[i] - target există
 * 
 * Exemplu:
 * Input: arr = [1, 4, 20, 3, 10, 5], n = 6, target = 33
 * Output: (2, 4) (subarray de la index 2 la 4)
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția pentru subarray
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Găsire Indici pentru Subarray cu Sumă Maximă
 * ============================================
 * 
 * Scrie o funcție care găsește indicii subarray-ului cu suma maximă
 * folosind Kadane's algorithm.
 * 
 * HINT: Modifică Kadane's algorithm pentru a ține minte indicii
 * 
 * Exemplu:
 * Input: arr = [-2, 1, -3, 4, -1, 2, 1, -5, 4], n = 9
 * Output: (3, 6) (subarray [4, -1, 2, 1])
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția cu indicii
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 29 - Arrays: Probleme cu indici ===\n\n");
    
    System.out.println("Exercițiu 1: Two Sum - Găsire Indicii cu Sumă Țintă\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Găsire Toate Perechile cu Sumă Țintă\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Găsire Indici pentru Produs Țintă\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Găsire Indici pentru Subarray cu Sumă Țintă\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Găsire Indici pentru Subarray cu Sumă Maximă\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
