import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 11 - Arrays: Two Pointers - Introducere
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Parcurgere cu Doi Pointeri - Început și Sfârșit
 * ============================================
 * 
 * Scrie o funcție care parcurge un array folosind doi pointeri:
 * unul de la început (left) și unul de la sfârșit (right).
 * 
 * HINT: Inițializează left = 0 și right = n-1
 * HINT: Continuă până când left >= right
 * HINT: La fiecare iterație, incrementează left și decrementează right
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5
 * Output: Parcurgere: 1 5, 2 4, 3
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția cu doi pointeri
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Inversare Array cu Two Pointers
 * ============================================
 * 
 * Scrie o funcție care inversează un array folosind doi pointeri.
 * 
 * HINT: Folosește left și right pointeri
 * HINT: Schimbă arr[left] cu arr[right]
 * HINT: Incrementează left și decrementează right
 * HINT: Continuă până când left >= right
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5
 * Output: arr = [5, 4, 3, 2, 1]
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția de inversare
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Verificare Palindrom Array
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un array este palindrom
 * folosind doi pointeri.
 * 
 * HINT: Compară arr[left] cu arr[right]
 * HINT: Dacă sunt diferite, nu este palindrom
 * HINT: Dacă left >= right, este palindrom
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 2, 1], n = 5
 * Output: 1 (este palindrom)
 * 
 * Input: arr = [1, 2, 3, 4, 5], n = 5
 * Output: 0 (nu este palindrom)
 */
    public static void exercitiu3() {
        // TODO: Declară array-uri de test (palindrom și non-palindrom)
        // TODO: Scrie funcția de verificare palindrom
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Mutare Zerouri la Sfârșit
 * ============================================
 * 
 * Scrie o funcție care mută toate zerourile la sfârșitul array-ului,
 * păstrând ordinea elementelor nenule, folosind doi pointeri.
 * 
 * HINT: Folosește un pointer pentru poziția curentă (write)
 * HINT: Folosește un pointer pentru parcurgere (read)
 * HINT: Când găsești element nenul, pune-l la poziția write
 * HINT: După parcurgere, umple restul cu zerouri
 * 
 * Exemplu:
 * Input: arr = [0, 1, 0, 3, 12], n = 5
 * Output: arr = [1, 3, 12, 0, 0]
 */
    public static void exercitiu4() {
        // TODO: Declară un array cu zerouri de test
        // TODO: Scrie funcția care mută zerourile
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Separare Par/Impar
 * ============================================
 * 
 * Scrie o funcție care separă elementele pare de cele impare
 * folosind doi pointeri: pare la început, impare la sfârșit.
 * 
 * HINT: Folosește left și right pointeri
 * HINT: Dacă arr[left] este par, incrementează left
 * HINT: Dacă arr[right] este impar, decrementează right
 * HINT: Dacă arr[left] este impar și arr[right] este par, schimbă-le
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5, 6], n = 6
 * Output: arr = [2, 4, 6, 1, 3, 5] (sau altă permutare validă)
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția de separare
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 11 - Arrays: Two Pointers - Introducere ===\n\n");
    
    System.out.println("Exercițiu 1: Parcurgere cu Doi Pointeri\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Inversare Array cu Two Pointers\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Verificare Palindrom Array\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Mutare Zerouri la Sfârșit\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Separare Par/Impar\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
