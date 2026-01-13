import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 12 - Arrays: Two Pointers - Sumă Țintă
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Two Sum - Găsire Pereche cu Sumă Țintă
 * ============================================
 * 
 * Scrie o funcție care găsește doi indici într-un array sortat
 * astfel încât suma elementelor la acești indici să fie egală cu ținta.
 * 
 * HINT: Array-ul trebuie să fie sortat
 * HINT: Folosește doi pointeri: left = 0, right = n-1
 * HINT: Dacă arr[left] + arr[right] == target, ai găsit perechea
 * HINT: Dacă suma < target, incrementează left
 * HINT: Dacă suma > target, decrementează right
 * 
 * Exemplu:
 * Input: arr = [2, 7, 11, 15], n = 4, target = 9
 * Output: (0, 1) sau indicii 0 și 1
 */
    public static void exercitiu1() {
        // TODO: Declară un array sortat de test
        // TODO: Scrie funcția Two Sum
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Three Sum - Găsire Triplet cu Sumă Țintă
 * ============================================
 * 
 * Scrie o funcție care găsește toate tripletele unice într-un array
 * astfel încât suma lor să fie egală cu ținta.
 * 
 * HINT: Sortează array-ul mai întâi
 * HINT: Pentru fiecare element i, folosește two pointers pentru restul
 * HINT: Evită duplicatele sărind peste elemente identice
 * 
 * Exemplu:
 * Input: arr = [-1, 0, 1, 2, -1, -4], n = 6, target = 0
 * Output: Tripletele: (-1, -1, 2), (-1, 0, 1)
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Three Sum
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Găsire Pereche Cea Mai Apropiată de Țintă
 * ============================================
 * 
 * Scrie o funcție care găsește perechea de elemente a căror sumă
 * este cea mai apropiată de țintă (fără să o depășească).
 * 
 * HINT: Folosește two pointers
 * HINT: Ține minte cea mai bună sumă găsită până acum
 * HINT: Actualizează când găsești o sumă mai bună
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5, target = 6
 * Output: Perechea (2, 4) cu suma 6
 */
    public static void exercitiu3() {
        // TODO: Declară un array sortat de test
        // TODO: Scrie funcția care găsește perechea cea mai apropiată
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Numărare Triplete cu Sumă Mai Mică Decât Țintă
 * ============================================
 * 
 * Scrie o funcție care numără câte triplete au suma mai mică decât ținta.
 * 
 * HINT: Sortează array-ul
 * HINT: Pentru fiecare element i, folosește two pointers
 * HINT: Când găsești o sumă validă, toate combinațiile cu right pointer-ul
 *       sunt valide (pentru că array-ul este sortat)
 * 
 * Exemplu:
 * Input: arr = [-2, 0, 1, 3], n = 4, target = 2
 * Output: 2 (tripletele: (-2, 0, 1), (-2, 0, 3))
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care numără tripletele
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Container cu Cea Mai Multă Apă
 * ============================================
 * 
 * Scrie o funcție care găsește două linii verticale astfel încât
 * containerul format să conțină cea mai multă apă.
 * Fiecare element din array reprezintă înălțimea unei linii.
 * 
 * HINT: Folosește two pointers: left și right
 * HINT: Calcularea apei = min(arr[left], arr[right]) * (right - left)
 * HINT: Mută pointer-ul cu înălțimea mai mică
 * HINT: Ține minte maximul găsit
 * 
 * Exemplu:
 * Input: arr = [1, 8, 6, 2, 5, 4, 8, 3, 7], n = 9
 * Output: 49 (liniile la index 1 și 8)
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care găsește containerul cu cea mai multă apă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 12 - Arrays: Two Pointers - Sumă Țintă ===\n\n");
    
    System.out.println("Exercițiu 1: Two Sum - Găsire Pereche cu Sumă Țintă\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Three Sum - Găsire Triplet cu Sumă Țintă\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Găsire Pereche Cea Mai Apropiată de Țintă\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Numărare Triplete cu Sumă Mai Mică Decât Țintă\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Container cu Cea Mai Multă Apă\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
