/*
 * Day 01 - Arrays: Introducere și Bazele
 * 
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în metodele corespunzătoare
 * - Poți folosi fie array-uri Java primitive, fie ArrayList din Collections
 * - Testează codul cu input-uri diferite
 */

import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

    /* ============================================
     * EXERCIȚIU 1: Afișare Array
     * ============================================
     * 
     * Scrie o metodă care primește un array de numere întregi
     * și afișează toate elementele.
     * 
     * HINT: Folosește un loop pentru a parcurge array-ul
     * HINT: Metoda ar putea să se numească ceva de genul "afisare" sau "print"
     * 
     * Exemplu:
     * Input: arr = [1, 2, 3, 4, 5]
     * Output: 1 2 3 4 5
     */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie metoda care afișează array-ul
        // TODO: Apelează metoda cu array-ul de test
    }

    /* ============================================
     * EXERCIȚIU 2: Sumă Elemente
     * ============================================
     * 
     * Scrie o metodă care calculează suma tuturor elementelor
     * dintr-un array de numere întregi.
     * 
     * HINT: Inițializează o variabilă sumă cu 0
     * HINT: Parcurge array-ul și adună fiecare element la sumă
     * HINT: Returnează suma calculată
     * 
     * Exemplu:
     * Input: arr = [1, 2, 3, 4, 5]
     * Output: 15
     */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie metoda care calculează suma
        // TODO: Apelează metoda și afișează rezultatul
    }

    /* ============================================
     * EXERCIȚIU 3: Găsire Element Maxim
     * ============================================
     * 
     * Scrie o metodă care găsește elementul maxim dintr-un array.
     * 
     * HINT: Presupune că primul element este maxim
     * HINT: Parcurge restul elementelor și compară cu maximul curent
     * HINT: Dacă găsești un element mai mare, actualizează maximul
     * 
     * Exemplu:
     * Input: arr = [3, 7, 2, 9, 1]
     * Output: 9
     */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie metoda care găsește maximul
        // TODO: Apelează metoda și afișează rezultatul
    }

    /* ============================================
     * EXERCIȚIU 4: Găsire Element Minim
     * ============================================
     * 
     * Scrie o metodă care găsește elementul minim dintr-un array.
     * 
     * HINT: Similar cu exercițiul anterior, dar caută minimul
     * 
     * Exemplu:
     * Input: arr = [3, 7, 2, 9, 1]
     * Output: 1
     */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie metoda care găsește minimul
        // TODO: Apelează metoda și afișează rezultatul
    }

    /* ============================================
     * EXERCIȚIU 5: Numărare Elemente Pare
     * ============================================
     * 
     * Scrie o metodă care numără câte elemente pare sunt în array.
     * 
     * HINT: Folosește operatorul modulo (%) pentru a verifica dacă un număr este par
     * HINT: Un număr este par dacă număr % 2 == 0
     * 
     * Exemplu:
     * Input: arr = [1, 2, 3, 4, 5, 6]
     * Output: 3 (elementele 2, 4, 6 sunt pare)
     */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie metoda care numără elementele pare
        // TODO: Apelează metoda și afișează rezultatul
    }

    /* ============================================
     * MAIN - Testează toate exercițiile
     * ============================================
     */
    public static void main(String[] args) {
        System.out.println("=== Day 01 - Arrays: Introducere și Bazele ===\n");
        
        System.out.println("Exercițiu 1: Afișare Array");
        exercitiu1();
        System.out.println();
        
        System.out.println("Exercițiu 2: Sumă Elemente");
        exercitiu2();
        System.out.println();
        
        System.out.println("Exercițiu 3: Element Maxim");
        exercitiu3();
        System.out.println();
        
        System.out.println("Exercițiu 4: Element Minim");
        exercitiu4();
        System.out.println();
        
        System.out.println("Exercițiu 5: Numărare Elemente Pare");
        exercitiu5();
        System.out.println();
    }
}

