public class Exercises {

/*
 * Day 147 - Recursion: Strings - Palindrom, Reverse
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Verificare Palindrom Recursiv
 * ============================================
 * 
 * Scrie o funcție recursivă care verifică dacă un string este palindrom.
 * 
 * HINT: Compară caracterele de la capete și continuă recursiv
 * HINT: Base case: left >= right return 1
 * 
 * Exemplu:
 * Input: "racecar"
 * Output: 1 (este palindrom)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția isPalindrome
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Reverse String Recursiv
 * ============================================
 * 
 * Scrie o funcție recursivă care inversează un string.
 * 
 * HINT: Schimbă caracterele de la capete și continuă recursiv
 * HINT: Base case: left >= right return
 * 
 * Exemplu:
 * Input: "hello"
 * Output: "olleh"
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția reverseString
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Comparare String-uri
 * ============================================
 * 
 * Scrie o funcție recursivă care compară două string-uri.
 * 
 * HINT: Compară caracterele unul câte unul
 * HINT: Base case: sfârșitul unuia dintre string-uri
 * 
 * Exemplu:
 * Input: "abc", "abc"
 * Output: 0 (egale)
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția compareStrings
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Numărare Caractere
 * ============================================
 * 
 * Scrie o funcție recursivă care numără aparițiile unui caracter într-un string.
 * 
 * HINT: Verifică primul caracter, apoi continuă recursiv
 * HINT: Base case: string gol
 * 
 * Exemplu:
 * Input: "hello", 'l'
 * Output: 2
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția countChar
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Eliminare Caractere
 * ============================================
 * 
 * Scrie o funcție recursivă care elimină toate aparițiile unui caracter dintr-un string.
 * 
 * HINT: Verifică primul caracter, apoi continuă recursiv
 * HINT: Base case: string gol
 * 
 * Exemplu:
 * Input: "hello", 'l'
 * Output: "heo"
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția removeChar
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 147 - Recursion: Strings - Palindrom, Reverse ===\n\n");
    
    System.out.println("Exercițiu 1: Verificare Palindrom Recursiv\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Reverse String Recursiv\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Comparare String-uri\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Numărare Caractere\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Eliminare Caractere\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
