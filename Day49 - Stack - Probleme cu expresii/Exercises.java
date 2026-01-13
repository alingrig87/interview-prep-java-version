import java.util.Stack;

public class Exercises {

/*
 * Day 49 - Stack: Probleme cu Expresii
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */


    int top;
};

/* ============================================
 * EXERCIȚIU 1: Basic Calculator
 * ============================================
 * 
 * Scrie o funcție care evaluează o expresie aritmetică simplă
 * cu +, -, paranteze și spații.
 * 
 * HINT: Folosește două stack-uri: unul pentru numere, altul pentru semne
 * HINT: Gestionează precedența și parantezele
 * 
 * Exemplu:
 * Input: "1 + 1"
 * Output: 2
 * 
 * Input: "(1+(4+5+2)-3)+(6+8)"
 * Output: 23
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția calculate
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Basic Calculator II
 * ============================================
 * 
 * Scrie o funcție care evaluează o expresie cu +, -, *, / (fără paranteze).
 * 
 * HINT: Folosește stack pentru a gestiona precedența operatorilor
 * HINT: * și / au precedență mai mare decât + și -
 * 
 * Exemplu:
 * Input: "3+2*2"
 * Output: 7
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția calculateII
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Decode String
 * ============================================
 * 
 * Scrie o funcție care decodifică un string: k[encoded_string] înseamnă
 * encoded_string repetat de k ori.
 * 
 * HINT: Folosește două stack-uri: unul pentru numere, altul pentru string-uri
 * HINT: Când întâlnești '[', push numărul și string-ul curent
 * HINT: Când întâlnești ']', pop și repetă string-ul
 * 
 * Exemplu:
 * Input: "3[a]2[bc]"
 * Output: "aaabcbc"
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția decodeString
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Simplify Path
 * ============================================
 * 
 * Scrie o funcție care simplifică un path Unix absolut.
 * 
 * HINT: Folosește stack pentru a gestiona directoarele
 * HINT: Ignoră ".", elimină ".." (dacă există)
 * 
 * Exemplu:
 * Input: "/home//foo/"
 * Output: "/home/foo"
 * 
 * Input: "/a/./b/../../c/"
 * Output: "/c"
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția simplifyPath
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Evaluate Reverse Polish Notation
 * ============================================
 * 
 * Scrie o funcție care evaluează o expresie în notație postfix.
 * 
 * HINT: Folosește stack pentru operanzi
 * HINT: Când întâlnești operator, pop două operanzi, calculează, push rezultat
 * 
 * Exemplu:
 * Input: ["2", "1", "+", "3", "*"]
 * Output: 9 ((2+1)*3)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția evalRPN
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 49 - Stack: Probleme cu Expresii ===\n\n");
    
    System.out.println("Exercițiu 1: Basic Calculator\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Basic Calculator II\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Decode String\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Simplify Path\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Evaluate Reverse Polish Notation\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
