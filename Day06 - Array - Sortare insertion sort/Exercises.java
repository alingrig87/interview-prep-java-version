import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 06 - Arrays: Sortare Insertion Sort
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Insertion Sort - Implementare de Bază
 * ============================================
 * 
 * Scrie o funcție care sortează un array folosind algoritmul Insertion Sort.
 * Insertion Sort construiește array-ul sortat un element la un moment dat.
 * 
 * HINT: Pentru fiecare element de la index 1 la n-1
 * HINT: Salvează elementul curent într-o variabilă temporară
 * HINT: Mută elementele mai mari la dreapta
 * HINT: Inserează elementul curent în poziția corectă
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [1, 2, 5, 8, 9]
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Insertion Sort
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Inserare în Poziție Sortată
 * ============================================
 * 
 * Scrie o funcție helper care inserează un element în poziția corectă
 * într-un array deja sortat (porțiunea de la 0 la pos-1 este sortată).
 * 
 * HINT: Funcția primește array, dimensiune și poziția elementului de inserat
 * HINT: Mută elementele mai mari la dreapta
 * HINT: Inserează elementul în poziția corectă
 * 
 * Exemplu:
 * Input: arr = [1, 2, 5, 8, 3], n = 5, pos = 4 (elementul 3 trebuie inserat)
 * Output: arr = [1, 2, 3, 5, 8]
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția helper pentru inserare
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Insertion Sort Descrescător
 * ============================================
 * 
 * Scrie o funcție care sortează un array în ordine descrescătoare
 * folosind Insertion Sort.
 * 
 * HINT: Schimbă condiția de comparare (mută elementele mai mici)
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [9, 8, 5, 2, 1]
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Insertion Sort descrescător
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Numărare Schimbări
 * ============================================
 * 
 * Scrie o funcție care sortează un array cu Insertion Sort și
 * returnează numărul total de schimbări (shifts) făcute.
 * 
 * HINT: Numără de câte ori muti un element la dreapta
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5
 * Output: arr = [1, 2, 5, 8, 9], num_shifts = 5
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care numără schimbările
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Sortare Parțială
 * ============================================
 * 
 * Scrie o funcție care sortează doar primele k elemente ale unui array
 * folosind Insertion Sort.
 * 
 * HINT: Aplică Insertion Sort doar pe primele k elemente
 * 
 * Exemplu:
 * Input: arr = [5, 2, 8, 1, 9], n = 5, k = 3
 * Output: arr = [2, 5, 8, 1, 9] (doar primele 3 sunt sortate)
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care sortează parțial
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 06 - Arrays: Sortare Insertion Sort ===\n\n");
    
    System.out.println("Exercițiu 1: Insertion Sort - Implementare de Bază\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Inserare în Poziție Sortată\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Insertion Sort Descrescător\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Numărare Schimbări\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Sortare Parțială\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
