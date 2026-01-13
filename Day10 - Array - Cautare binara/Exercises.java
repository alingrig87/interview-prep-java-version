import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 10 - Arrays: Căutare Binară
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Binary Search - Implementare Iterativă
 * ============================================
 * 
 * Scrie o funcție care caută un element într-un array sortat
 * folosind căutarea binară (iterativ).
 * 
 * HINT: Array-ul trebuie să fie sortat
 * HINT: Compară elementul țintă cu elementul din mijloc
 * HINT: Dacă este mai mic, caută în jumătatea stângă
 * HINT: Dacă este mai mare, caută în jumătatea dreaptă
 * HINT: Continuă până găsești sau până când intervalul devine gol
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5, 6, 7, 8, 9], n = 9, target = 5
 * Output: 4 (indexul elementului 5)
 */
    public static void exercitiu1() {
        // TODO: Declară un array sortat de test
        // TODO: Scrie funcția Binary Search iterativă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Binary Search - Implementare Recursivă
 * ============================================
 * 
 * Scrie o funcție care caută un element într-un array sortat
 * folosind căutarea binară (recursiv).
 * 
 * HINT: Funcția primește array, low, high și target
 * HINT: Calculează mid = (low + high) / 2
 * HINT: Dacă arr[mid] == target, returnează mid
 * HINT: Altfel, apelează recursiv pe jumătatea corespunzătoare
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5, 6, 7, 8, 9], n = 9, target = 5
 * Output: 4 (indexul elementului 5)
 */
    public static void exercitiu2() {
        // TODO: Declară un array sortat de test
        // TODO: Scrie funcția Binary Search recursivă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Găsire Prima Apariție
 * ============================================
 * 
 * Scrie o funcție care găsește prima apariție a unui element
 * într-un array sortat care poate conține duplicate.
 * 
 * HINT: Când găsești elementul, verifică dacă elementul din stânga
 *       este diferit sau dacă ești la începutul array-ului
 * HINT: Dacă da, ai găsit prima apariție
 * HINT: Altfel, continuă căutarea în jumătatea stângă
 * 
 * Exemplu:
 * Input: arr = [1, 2, 2, 2, 3, 4, 5], n = 7, target = 2
 * Output: 1 (prima apariție a lui 2)
 */
    public static void exercitiu3() {
        // TODO: Declară un array sortat cu duplicate de test
        // TODO: Scrie funcția care găsește prima apariție
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Găsire Ultima Apariție
 * ============================================
 * 
 * Scrie o funcție care găsește ultima apariție a unui element
 * într-un array sortat care poate conține duplicate.
 * 
 * HINT: Similar cu exercițiul anterior, dar verifică elementul din dreapta
 * 
 * Exemplu:
 * Input: arr = [1, 2, 2, 2, 3, 4, 5], n = 7, target = 2
 * Output: 3 (ultima apariție a lui 2)
 */
    public static void exercitiu4() {
        // TODO: Declară un array sortat cu duplicate de test
        // TODO: Scrie funcția care găsește ultima apariție
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Numărare Apariții
 * ============================================
 * 
 * Scrie o funcție care numără de câte ori apare un element
 * într-un array sortat folosind căutare binară.
 * 
 * HINT: Găsește prima și ultima apariție folosind căutare binară
 * HINT: Numărul de apariții = ultima_apariție - prima_apariție + 1
 * 
 * Exemplu:
 * Input: arr = [1, 2, 2, 2, 3, 4, 5], n = 7, target = 2
 * Output: 3 (elementul 2 apare de 3 ori)
 */
    public static void exercitiu5() {
        // TODO: Declară un array sortat cu duplicate de test
        // TODO: Scrie funcția care numără aparițiile
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 10 - Arrays: Căutare Binară ===\n\n");
    
    System.out.println("Exercițiu 1: Binary Search - Implementare Iterativă\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Binary Search - Implementare Recursivă\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Găsire Prima Apariție\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Găsire Ultima Apariție\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Numărare Apariții\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
