import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 30 - Arrays: Probleme complexe mixte
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Next Permutation
 * ============================================
 * 
 * Scrie o funcție care găsește următoarea permutare lexicografică
 * a unui array de numere.
 * 
 * HINT: Găsește cel mai mare index i astfel încât arr[i] < arr[i+1]
 * HINT: Găsește cel mai mare index j > i astfel încât arr[j] > arr[i]
 * HINT: Schimbă arr[i] cu arr[j]
 * HINT: Inversează subarray-ul de la i+1 la sfârșit
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3], n = 3
 * Output: arr = [1, 3, 2]
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Next Permutation
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Trapping Rain Water
 * ============================================
 * 
 * Scrie o funcție care calculează câtă apă poate fi capturată
 * între barele verticale reprezentate de un array de înălțimi.
 * 
 * HINT: Folosește two pointers sau stack
 * HINT: Pentru fiecare poziție, apă = min(max_left, max_right) - height[i]
 * 
 * Exemplu:
 * Input: arr = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1], n = 12
 * Output: 6
 */
    public static void exercitiu2() {
        // TODO: Declară un array de înălțimi de test
        // TODO: Scrie funcția Trapping Rain Water
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Container With Most Water
 * ============================================
 * 
 * Scrie o funcție care găsește două linii verticale astfel încât
 * containerul format să conțină cea mai multă apă.
 * 
 * HINT: Folosește two pointers
 * HINT: Apelează apă = min(arr[left], arr[right]) * (right - left)
 * HINT: Mută pointer-ul cu înălțimea mai mică
 * 
 * Exemplu:
 * Input: arr = [1, 8, 6, 2, 5, 4, 8, 3, 7], n = 9
 * Output: 49
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Container With Most Water
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Product of Array Except Self
 * ============================================
 * 
 * Scrie o funcție care returnează un array unde fiecare element
 * este produsul tuturor elementelor din array-ul original, exceptând
 * elementul de la acel index (fără să folosești împărțire).
 * 
 * HINT: Calculează produsul elementelor din stânga și din dreapta
 * HINT: Rezultat[i] = left_product[i] * right_product[i]
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4], n = 4
 * Output: [24, 12, 8, 6]
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Product of Array Except Self
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Merge Intervals
 * ============================================
 * 
 * Scrie o funcție care combină intervalele suprapuse dintr-un array
 * de perechi [start, end].
 * 
 * HINT: Sortează intervalele după start
 * HINT: Parcurge și combină intervalele suprapuse
 * HINT: Două intervale se suprapun dacă start[i] <= end[j]
 * 
 * Exemplu:
 * Input: intervals = [[1,3],[2,6],[8,10],[15,18]]
 * Output: [[1,6],[8,10],[15,18]]
 */
    public static void exercitiu5() {
        // TODO: Declară un array de intervale de test
        // TODO: Scrie funcția Merge Intervals
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 30 - Arrays: Probleme complexe mixte ===\n\n");
    
    System.out.println("Exercițiu 1: Next Permutation\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Trapping Rain Water\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Container With Most Water\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Product of Array Except Self\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Merge Intervals\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
