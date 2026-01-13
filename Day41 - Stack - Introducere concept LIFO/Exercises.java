/*
 * Day 41 - Stack: Introducere Concept LIFO
 * 
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în metodele corespunzătoare
 * - Poți folosi fie implementarea de la zero (Stack.java), fie java.util.Stack
 * - Testează codul cu input-uri diferite
 */

import java.util.Stack as JavaStack;

public class Exercises {

    /* ============================================
     * EXERCIȚIU 1: Inițializare Stack
     * ============================================
     * 
     * Scrie cod care inițializează un stack gol.
     * 
     * HINT: Creează un obiect Stack nou
     * HINT: Sau folosește java.util.Stack
     * 
     * Exemplu:
     * Input: -
     * Output: stack inițializat gol
     */
    public static void exercitiu1() {
        // TODO: Creează un stack gol (folosind Stack.java sau java.util.Stack)
        // TODO: Verifică că stack-ul este gol
    }

    /* ============================================
     * EXERCIȚIU 2: Verificare Stack Gol
     * ============================================
     * 
     * Scrie cod care verifică dacă un stack este gol.
     * 
     * HINT: Folosește metoda isEmpty()
     * 
     * Exemplu:
     * Input: stack gol
     * Output: true
     */
    public static void exercitiu2() {
        // TODO: Creează un stack gol
        // TODO: Verifică dacă este gol
        // TODO: Adaugă un element și verifică din nou
    }

    /* ============================================
     * EXERCIȚIU 3: Verificare Stack Plin
     * ============================================
     * 
     * Scrie cod care verifică dacă un stack este plin.
     * 
     * HINT: Folosește metoda isFull() (pentru implementarea de la zero)
     * HINT: Sau verifică size() == capacitate
     * 
     * Exemplu:
     * Input: stack plin
     * Output: true
     */
    public static void exercitiu3() {
        // TODO: Creează un stack și umple-l
        // TODO: Verifică dacă este plin
    }

    /* ============================================
     * EXERCIȚIU 4: Push (Adăugare Element)
     * ============================================
     * 
     * Scrie cod care adaugă elemente în stack (push).
     * 
     * HINT: Folosește metoda push(element)
     * 
     * Exemplu:
     * Input: push(5), push(10), push(15)
     * Output: stack cu [15, 10, 5] (15 este în vârf)
     */
    public static void exercitiu4() {
        // TODO: Creează un stack
        // TODO: Adaugă câteva elemente
        // TODO: Afișează stack-ul
    }

    /* ============================================
     * EXERCIȚIU 5: Pop (Eliminare Element)
     * ============================================
     * 
     * Scrie cod care elimină și returnează elementul din vârful stack-ului (pop).
     * 
     * HINT: Folosește metoda pop()
     * HINT: Verifică că stack-ul nu este gol înainte
     * 
     * Exemplu:
     * Input: stack cu [1, 2, 3]
     * Output: 3 (elementul eliminat), stack devine [1, 2]
     */
    public static void exercitiu5() {
        // TODO: Creează un stack cu elemente
        // TODO: Elimină elemente cu pop()
        // TODO: Afișează elementele eliminate
    }

    /* ============================================
     * MAIN - Testează toate exercițiile
     * ============================================
     */
    public static void main(String[] args) {
        System.out.println("=== Day 41 - Stack: Introducere Concept LIFO ===\n");
        
        System.out.println("Exercițiu 1: Inițializare Stack");
        exercitiu1();
        System.out.println();
        
        System.out.println("Exercițiu 2: Verificare Stack Gol");
        exercitiu2();
        System.out.println();
        
        System.out.println("Exercițiu 3: Verificare Stack Plin");
        exercitiu3();
        System.out.println();
        
        System.out.println("Exercițiu 4: Push (Adăugare Element)");
        exercitiu4();
        System.out.println();
        
        System.out.println("Exercițiu 5: Pop (Eliminare Element)");
        exercitiu5();
        System.out.println();
    }
}
