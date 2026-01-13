public class Exercises {

/*
 * Day 145 - Recursion: Probleme Simple
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Sumă Numere de la 1 la n
 * ============================================
 * 
 * Scrie o funcție recursivă care calculează suma numerelor de la 1 la n.
 * 
 * HINT: sum(n) = n + sum(n-1)
 * HINT: Base case: sum(0) = 0
 * 
 * Exemplu:
 * Input: n = 5
 * Output: 15
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția sum
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Putere a^n
 * ============================================
 * 
 * Scrie o funcție recursivă care calculează a la puterea n.
 * 
 * HINT: pow(a, n) = a * pow(a, n-1)
 * HINT: Base case: pow(a, 0) = 1
 * 
 * Exemplu:
 * Input: a = 2, n = 5
 * Output: 32
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția power
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Numărare Cifre
 * ============================================
 * 
 * Scrie o funcție recursivă care numără cifrele unui număr.
 * 
 * HINT: countDigits(n) = 1 + countDigits(n/10)
 * HINT: Base case: n < 10 return 1
 * 
 * Exemplu:
 * Input: n = 12345
 * Output: 5
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția countDigits
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Sumă Cifre
 * ============================================
 * 
 * Scrie o funcție recursivă care calculează suma cifrelor unui număr.
 * 
 * HINT: sumDigits(n) = n%10 + sumDigits(n/10)
 * HINT: Base case: n == 0 return 0
 * 
 * Exemplu:
 * Input: n = 123
 * Output: 6
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția sumDigits
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Inversare Număr
 * ============================================
 * 
 * Scrie o funcție recursivă care inversează un număr.
 * 
 * HINT: reverse(n) = (n%10) * pow(10, digits-1) + reverse(n/10)
 * 
 * Exemplu:
 * Input: n = 123
 * Output: 321
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția reverse
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 145 - Recursion: Probleme Simple ===\n\n");
    
    System.out.println("Exercițiu 1: Sumă Numere de la 1 la n\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Putere a^n\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Numărare Cifre\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Sumă Cifre\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Inversare Număr\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
