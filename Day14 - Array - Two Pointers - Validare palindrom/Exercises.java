import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 14 - Arrays: Two Pointers - Validare Palindrom
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Validare Palindrom - Array de Numere
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un array de numere este palindrom.
 * 
 * HINT: Folosește doi pointeri: left = 0, right = n-1
 * HINT: Compară arr[left] cu arr[right]
 * HINT: Dacă sunt diferite, nu este palindrom
 * HINT: Continuă până când left >= right
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 2, 1], n = 5
 * Output: 1 (este palindrom)
 */
    public static void exercitiu1() {
        // TODO: Declară array-uri de test
        // TODO: Scrie funcția de validare palindrom
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Validare Palindrom - String
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un string este palindrom,
 * ignorând diferențele de majuscule/minuscule și caracterele non-alfanumerice.
 * 
 * HINT: Folosește two pointers
 * HINT: Folosește isalnum() pentru a verifica dacă e caracter alfanumeric
 * HINT: Folosește tolower() pentru a normaliza caracterele
 * HINT: Sari peste caracterele non-alfanumerice
 * 
 * Exemplu:
 * Input: "A man, a plan, a canal: Panama"
 * Output: 1 (este palindrom)
 */
    public static void exercitiu2() {
        // TODO: Declară string-uri de test
        // TODO: Scrie funcția de validare palindrom string
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Găsire Cel Mai Lung Palindrom Substring
 * ============================================
 * 
 * Scrie o funcție care găsește cel mai lung substring palindrom
 * dintr-un string folosind two pointers.
 * 
 * HINT: Pentru fiecare poziție, expandează în ambele direcții
 * HINT: Verifică atât palindroame de lungime pară cât și impară
 * HINT: Ține minte cel mai lung palindrom găsit
 * 
 * Exemplu:
 * Input: "babad"
 * Output: "bab" sau "aba" (lungime 3)
 */
    public static void exercitiu3() {
        // TODO: Declară string-uri de test
        // TODO: Scrie funcția care găsește cel mai lung palindrom
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Validare Palindrom după Ștergere Caracter
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un string poate deveni palindrom
 * prin ștergerea a maximum unui caracter.
 * 
 * HINT: Folosește two pointers
 * HINT: Când găsești o nepotrivire, încearcă să ștergi fie caracterul de la left,
 *       fie cel de la right
 * HINT: Verifică dacă string-ul rămas este palindrom
 * 
 * Exemplu:
 * Input: "abca"
 * Output: 1 (poate deveni palindrom ștergând 'c' sau 'b')
 */
    public static void exercitiu4() {
        // TODO: Declară string-uri de test
        // TODO: Scrie funcția de validare
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Numărare Palindroame Substring
 * ============================================
 * 
 * Scrie o funcție care numără câte substring-uri palindrom sunt
 * într-un string dat.
 * 
 * HINT: Pentru fiecare poziție, expandează în ambele direcții
 * HINT: Numără atât palindroame de lungime pară cât și impară
 * HINT: Incrementează contorul pentru fiecare palindrom găsit
 * 
 * Exemplu:
 * Input: "abc"
 * Output: 3 ("a", "b", "c")
 * 
 * Input: "aaa"
 * Output: 6 ("a", "a", "a", "aa", "aa", "aaa")
 */
    public static void exercitiu5() {
        // TODO: Declară string-uri de test
        // TODO: Scrie funcția care numără palindroamele
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 14 - Arrays: Two Pointers - Validare Palindrom ===\n\n");
    
    System.out.println("Exercițiu 1: Validare Palindrom - Array de Numere\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Validare Palindrom - String\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Găsire Cel Mai Lung Palindrom Substring\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Validare Palindrom după Ștergere Caracter\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Numărare Palindroame Substring\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
