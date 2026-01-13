import java.util.Stack;

public class Exercises {

/*
 * Day 50 - Stack: Probleme Complexe
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */


    int top;
};

/* ============================================
 * EXERCIȚIU 1: Maximal Rectangle
 * ============================================
 * 
 * Scrie o funcție care găsește cea mai mare suprafață de dreptunghi
 * într-o matrice binară folosind stack.
 * 
 * HINT: Folosește Largest Rectangle in Histogram pentru fiecare rând
 * HINT: Construiește histograma pentru fiecare rând
 * 
 * Exemplu:
 * Input: matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]
 * Output: 6
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția maximalRectangle
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Daily Temperatures
 * ============================================
 * 
 * Scrie o funcție care pentru fiecare zi găsește numărul de zile până
 * la o temperatură mai caldă.
 * 
 * HINT: Folosește monotonic stack descrescător
 * HINT: Stochează indicii în stack
 * 
 * Exemplu:
 * Input: temperatures = [73,74,75,71,69,72,76,73]
 * Output: [1,1,4,2,1,1,0,0]
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția dailyTemperatures
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Remove K Digits
 * ============================================
 * 
 * Scrie o funcție care elimină k cifre dintr-un număr pentru a obține
 * cel mai mic număr posibil.
 * 
 * HINT: Folosește stack pentru a menține cifrele în ordine crescătoare
 * HINT: Elimină cifre mai mari când este posibil
 * 
 * Exemplu:
 * Input: num = "1432219", k = 3
 * Output: "1219"
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția removeKdigits
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Asteroid Collision
 * ============================================
 * 
 * Scrie o funcție care simulează coliziunea asteroizilor (numere pozitive
 * merg la dreapta, negative la stânga).
 * 
 * HINT: Folosește stack pentru a simula coliziunile
 * HINT: Când asteroid negativ întâlnește pozitiv, compară mărimile
 * 
 * Exemplu:
 * Input: asteroids = [5,10,-5]
 * Output: [5,10]
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția asteroidCollision
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Online Stock Span
 * ============================================
 * 
 * Scrie o structură de date care calculează stock span online
 * (când primești un preț nou, returnează span-ul imediat).
 * 
 * HINT: Menține un stack de perechi (preț, span)
 * HINT: Când adaugi un preț nou, elimină prețuri mai mici și adună span-urile
 * 
 * Exemplu:
 * Input: next(100) -> 1, next(80) -> 1, next(60) -> 1, next(70) -> 2
 * Output: Span-uri calculate online
 */
    public static void exercitiu5() {
        // TODO: Implementează structura de date
        // TODO: Testează funcționalitatea
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 50 - Stack: Probleme Complexe ===\n\n");
    
    System.out.println("Exercițiu 1: Maximal Rectangle\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Daily Temperatures\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Remove K Digits\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Asteroid Collision\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Online Stock Span\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
