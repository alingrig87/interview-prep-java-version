import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 15 - Arrays: Two Pointers - Probleme Complexe
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Trapping Rain Water
 * ============================================
 * 
 * Scrie o funcție care calculează câtă apă poate fi capturată
 * între barele verticale reprezentate de un array de înălțimi.
 * 
 * HINT: Folosește two pointers: left și right
 * HINT: Ține minte înălțimile maxime de la stânga și dreapta
 * HINT: Apelează apă = min(max_left, max_right) - height[i]
 * HINT: Mută pointer-ul cu înălțimea mai mică
 * 
 * Exemplu:
 * Input: arr = [0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1], n = 12
 * Output: 6 (unități de apă)
 */
    public static void exercitiu1() {
        // TODO: Declară un array de înălțimi de test
        // TODO: Scrie funcția Trapping Rain Water
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Sortare Array cu 0, 1, 2 (Dutch National Flag)
 * ============================================
 * 
 * Scrie o funcție care sortează un array care conține doar 0, 1 și 2
 * într-o singură parcurgere folosind three pointers.
 * 
 * HINT: Folosește trei pointeri: low, mid, high
 * HINT: low = 0, mid = 0, high = n-1
 * HINT: Dacă arr[mid] == 0, schimbă cu arr[low] și incrementează ambele
 * HINT: Dacă arr[mid] == 1, incrementează doar mid
 * HINT: Dacă arr[mid] == 2, schimbă cu arr[high] și decrementează high
 * 
 * Exemplu:
 * Input: arr = [2, 0, 2, 1, 1, 0], n = 6
 * Output: arr = [0, 0, 1, 1, 2, 2]
 */
    public static void exercitiu2() {
        // TODO: Declară un array cu 0, 1, 2 de test
        // TODO: Scrie funcția Dutch National Flag
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Găsire Subarray cu Sumă Țintă
 * ============================================
 * 
 * Scrie o funcție care găsește un subarray continuu cu sumă egală cu ținta,
 * folosind two pointers (sliding window).
 * 
 * HINT: Folosește two pointers: left și right
 * HINT: Menține o sumă curentă
 * HINT: Dacă suma > target, decrementează left
 * HINT: Dacă suma < target, incrementează right
 * HINT: Dacă suma == target, ai găsit subarray-ul
 * 
 * Exemplu:
 * Input: arr = [2, 3, 1, 2, 4, 3], n = 6, target = 7
 * Output: [4, 3] sau indicii (4, 5)
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care găsește subarray cu sumă țintă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Merge Două Array-uri Sortate
 * ============================================
 * 
 * Scrie o funcție care combină două array-uri sortate într-unul singur,
 * fără să folosească spațiu suplimentar (modifică primul array).
 * Primul array are suficient spațiu pentru ambele.
 * 
 * HINT: Parcurge de la sfârșit spre început
 * HINT: Compară elementele din ambele array-uri
 * HINT: Plasează elementul mai mare la sfârșit
 * HINT: Folosește three pointers: i (arr1), j (arr2), k (poziție finală)
 * 
 * Exemplu:
 * Input: arr1 = [1, 2, 3, 0, 0, 0], n1 = 3, arr2 = [2, 5, 6], n2 = 3
 * Output: arr1 = [1, 2, 2, 3, 5, 6]
 */
    public static void exercitiu4() {
        // TODO: Declară două array-uri sortate de test
        // TODO: Scrie funcția merge
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Găsire K Elemente Cele Mai Apropiate de Țintă
 * ============================================
 * 
 * Scrie o funcție care găsește k elemente cele mai apropiate de o valoare țintă
 * într-un array sortat, folosind two pointers.
 * 
 * HINT: Folosește binary search pentru a găsi poziția țintei
 * HINT: Folosește two pointers pentru a expanda în ambele direcții
 * HINT: Alege elementul cu diferența mai mică
 * HINT: Continuă până găsești k elemente
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5, k = 4, target = 3
 * Output: [1, 2, 3, 4] (cele mai apropiate 4 de 3)
 */
    public static void exercitiu5() {
        // TODO: Declară un array sortat de test
        // TODO: Scrie funcția care găsește k elemente apropiate
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 15 - Arrays: Two Pointers - Probleme Complexe ===\n\n");
    
    System.out.println("Exercițiu 1: Trapping Rain Water\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Sortare Array cu 0, 1, 2 (Dutch National Flag)\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Găsire Subarray cu Sumă Țintă\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Merge Două Array-uri Sortate\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Găsire K Elemente Cele Mai Apropiate de Țintă\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
