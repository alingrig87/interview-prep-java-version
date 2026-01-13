import java.util.Stack;

public class Exercises {

/*
 * Day 47 - Stack: Monotonic Stack
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */


    int top;
};

/* ============================================
 * EXERCIȚIU 1: Monotonic Stack Crescător
 * ============================================
 * 
 * Scrie o funcție care menține un stack monoton crescător
 * (elementele sunt în ordine crescătoare de jos în sus).
 * 
 * HINT: La push, elimină elementele mai mari sau egale
 * HINT: Apoi push noul element
 * 
 * Exemplu:
 * Input: push(3), push(1), push(4), push(2)
 * Output: Stack: [1, 2] (crescător)
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția monotonicIncreasingStack
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Monotonic Stack Descrescător
 * ============================================
 * 
 * Scrie o funcție care menține un stack monoton descrescător
 * (elementele sunt în ordine descrescătoare de jos în sus).
 * 
 * HINT: Similar cu crescător, dar elimină elementele mai mici sau egale
 * 
 * Exemplu:
 * Input: push(3), push(1), push(4), push(2)
 * Output: Stack: [4, 2] (descrescător)
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția monotonicDecreasingStack
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Largest Rectangle in Histogram
 * ============================================
 * 
 * Scrie o funcție care găsește cea mai mare suprafață de dreptunghi
 * într-un histogram folosind monotonic stack.
 * 
 * HINT: Folosește stack monoton crescător
 * HINT: Calculează suprafața pentru fiecare bară când este eliminată
 * 
 * Exemplu:
 * Input: heights = [2, 1, 5, 6, 2, 3]
 * Output: 10
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția largestRectangleArea
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Trapping Rain Water cu Monotonic Stack
 * ============================================
 * 
 * Scrie o funcție care calculează apă capturată folosind monotonic stack.
 * 
 * HINT: Folosește stack monoton descrescător
 * HINT: Calculează apă când găsești o bară mai mare
 * 
 * Exemplu:
 * Input: height = [0,1,0,2,1,0,1,3,2,1,2,1]
 * Output: 6
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția trapWater
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Sum of Subarray Minimums
 * ============================================
 * 
 * Scrie o funcție care calculează suma minimelor tuturor subarray-urilor.
 * 
 * HINT: Folosește monotonic stack pentru a găsi range-ul unde fiecare
 *       element este minim
 * 
 * Exemplu:
 * Input: arr = [3, 1, 2, 4]
 * Output: 17
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția sumSubarrayMins
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 47 - Stack: Monotonic Stack ===\n\n");
    
    System.out.println("Exercițiu 1: Monotonic Stack Crescător\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Monotonic Stack Descrescător\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Largest Rectangle in Histogram\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Trapping Rain Water cu Monotonic Stack\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Sum of Subarray Minimums\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
