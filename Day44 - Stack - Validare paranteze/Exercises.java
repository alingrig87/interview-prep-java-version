import java.util.Stack;

public class Exercises {

/*
 * Day 44 - Stack: Validare Paranteze
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class Stack {
    char data[MAX_SIZE];
    int top;
};

/* ============================================
 * EXERCIȚIU 1: Validare Paranteze Simple
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un string de paranteze este valid.
 * Parantezele trebuie să fie închise corect.
 * 
 * HINT: Folosește stack pentru a urmări parantezele deschise
 * HINT: Când întâlnești '(', push
 * HINT: Când întâlnești ')', pop și verifică dacă există '(' corespunzător
 * 
 * Exemplu:
 * Input: "()()"
 * Output: 1 (valid)
 * 
 * Input: "())"
 * Output: 0 (invalid)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția isValidParentheses
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Validare Paranteze Multiple Tipuri
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un string cu paranteze multiple
 * tipuri ((), [], {}) este valid.
 * 
 * HINT: Similar cu exercițiul anterior, dar verifică tipul parantezei
 * HINT: ')' trebuie să corespundă cu '(', ']' cu '[', '}' cu '{'
 * 
 * Exemplu:
 * Input: "()[]{}"
 * Output: 1 (valid)
 * 
 * Input: "([)]"
 * Output: 0 (invalid)
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția isValidMultiple
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Găsire Poziție Paranteză Nevalidă
 * ============================================
 * 
 * Scrie o funcție care găsește poziția primei paranteze nevalide.
 * 
 * HINT: Modifică algoritmul de validare pentru a ține minte pozițiile
 * 
 * Exemplu:
 * Input: "()())"
 * Output: 4 (poziția primei paranteze nevalide)
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția findInvalidPosition
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Eliminare Paranteze Invalide
 * ============================================
 * 
 * Scrie o funcție care elimină parantezele invalide dintr-un string.
 * 
 * HINT: Identifică parantezele invalide și elimină-le
 * 
 * Exemplu:
 * Input: "()())"
 * Output: "()()"
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția removeInvalid
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Generare Toate Combinațiile Valide
 * ============================================
 * 
 * Scrie o funcție care generează toate combinațiile valide de n perechi
 * de paranteze.
 * 
 * HINT: Folosește backtracking
 * HINT: Adaugă '(' dacă count_open < n
 * HINT: Adaugă ')' dacă count_close < count_open
 * 
 * Exemplu:
 * Input: n = 3
 * Output: ["((()))", "(()())", "(())()", "()(())", "()()()"]
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția generateParentheses
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 44 - Stack: Validare Paranteze ===\n\n");
    
    System.out.println("Exercițiu 1: Validare Paranteze Simple\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Validare Paranteze Multiple Tipuri\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Găsire Poziție Paranteză Nevalidă\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Eliminare Paranteze Invalide\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Generare Toate Combinațiile Valide\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
