import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 13 - Arrays: Two Pointers - Eliminare Duplicate
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Eliminare Duplicate - Array Sortat
 * ============================================
 * 
 * Scrie o funcție care elimină duplicatele dintr-un array sortat,
 * păstrând doar o copie a fiecărui element unic.
 * 
 * HINT: Folosește doi pointeri: write (poziția de scriere) și read (parcurgere)
 * HINT: Compară arr[read] cu arr[write]
 * HINT: Dacă sunt diferite, incrementează write și copiază arr[read]
 * HINT: Returnează noua dimensiune (write + 1)
 * 
 * Exemplu:
 * Input: arr = [1, 1, 2, 2, 3, 4, 4, 5], n = 8
 * Output: arr = [1, 2, 3, 4, 5], return 5
 */
    public static void exercitiu1() {
        // TODO: Declară un array sortat cu duplicate de test
        // TODO: Scrie funcția de eliminare duplicate
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Eliminare Duplicate - Permitere 2 Apariții
 * ============================================
 * 
 * Scrie o funcție care elimină duplicatele, dar permite maximum 2 apariții
 * ale fiecărui element într-un array sortat.
 * 
 * HINT: Similar cu exercițiul anterior, dar verifică arr[write-1] în loc de arr[write]
 * HINT: Permite maximum 2 apariții consecutive
 * 
 * Exemplu:
 * Input: arr = [1, 1, 1, 2, 2, 3], n = 6
 * Output: arr = [1, 1, 2, 2, 3], return 5
 */
    public static void exercitiu2() {
        // TODO: Declară un array sortat de test
        // TODO: Scrie funcția care permite maximum 2 apariții
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Eliminare Duplicate - Array Nesortat
 * ============================================
 * 
 * Scrie o funcție care elimină duplicatele dintr-un array nesortat
 * folosind two pointers și o abordare eficientă.
 * 
 * HINT: Sortează array-ul mai întâi, apoi aplică logica de eliminare
 * HINT: Sau folosește un hash table pentru a verifica duplicatele
 * 
 * Exemplu:
 * Input: arr = [4, 2, 2, 1, 4, 3, 1], n = 7
 * Output: arr = [1, 2, 3, 4], return 4
 */
    public static void exercitiu3() {
        // TODO: Declară un array nesortat cu duplicate de test
        // TODO: Scrie funcția de eliminare duplicate
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Eliminare Element Specific
 * ============================================
 * 
 * Scrie o funcție care elimină toate aparițiile unui element specific
 * dintr-un array, mutând elementele rămase la început.
 * 
 * HINT: Folosește doi pointeri: write și read
 * HINT: Când arr[read] != valoare_de_eliminat, copiază la arr[write]
 * HINT: Incrementează write doar când copiezi
 * 
 * Exemplu:
 * Input: arr = [3, 2, 2, 3], n = 4, val = 3
 * Output: arr = [2, 2], return 2
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția de eliminare element specific
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Eliminare Duplicate - Păstrare Ordine Originală
 * ============================================
 * 
 * Scrie o funcție care elimină duplicatele dintr-un array nesortat,
 * păstrând ordinea originală a elementelor (prima apariție rămâne).
 * 
 * HINT: Folosește un hash table sau array de frecvență pentru a verifica duplicatele
 * HINT: Folosește two pointers pentru a construi rezultatul
 * 
 * Exemplu:
 * Input: arr = [4, 2, 2, 1, 4, 3, 1], n = 7
 * Output: arr = [4, 2, 1, 3], return 4 (păstrează ordinea)
 */
    public static void exercitiu5() {
        // TODO: Declară un array nesortat de test
        // TODO: Scrie funcția care păstrează ordinea
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 13 - Arrays: Two Pointers - Eliminare Duplicate ===\n\n");
    
    System.out.println("Exercițiu 1: Eliminare Duplicate - Array Sortat\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Eliminare Duplicate - Permitere 2 Apariții\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Eliminare Duplicate - Array Nesortat\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Eliminare Element Specific\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Eliminare Duplicate - Păstrare Ordine Originală\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
