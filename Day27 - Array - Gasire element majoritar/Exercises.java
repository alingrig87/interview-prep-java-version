import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 27 - Arrays: Găsire element majoritar
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Element Majoritar - Boyer-Moore Algorithm
 * ============================================
 * 
 * Scrie o funcție care găsește elementul majoritar (apare de > n/2 ori)
 * folosind algoritmul Boyer-Moore.
 * 
 * HINT: Algoritmul Boyer-Moore: candidați și contor
 * HINT: Dacă element == candidat, incrementează contor
 * HINT: Altfel, decrementează contor; dacă contor == 0, schimbă candidatul
 * HINT: Verifică la final dacă candidatul este într-adevăr majoritar
 * 
 * Exemplu:
 * Input: arr = [3, 2, 3], n = 3
 * Output: 3
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Boyer-Moore
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Element Majoritar - Metodă Hash Table
 * ============================================
 * 
 * Scrie o funcție care găsește elementul majoritar folosind hash table
 * pentru a număra frecvențele.
 * 
 * HINT: Parcurge array-ul și numără frecvențele
 * HINT: Găsește elementul cu frecvență > n/2
 * 
 * Exemplu:
 * Input: arr = [3, 2, 3], n = 3
 * Output: 3
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția cu hash table
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Găsire Toate Elementele Majoritare
 * ============================================
 * 
 * Scrie o funcție care găsește toate elementele care apar de > n/3 ori.
 * 
 * HINT: Extinde Boyer-Moore pentru doi candidați
 * HINT: Verifică ambele candidați la final
 * 
 * Exemplu:
 * Input: arr = [3, 2, 3], n = 3
 * Output: [3]
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția pentru elemente majoritare
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Verificare Element Majoritar
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un element dat este majoritar
 * (apare de > n/2 ori) într-un array.
 * 
 * HINT: Numără aparițiile elementului
 * HINT: Verifică dacă count > n/2
 * 
 * Exemplu:
 * Input: arr = [3, 2, 3], n = 3, element = 3
 * Output: 1 (este majoritar)
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția de verificare
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Element Majoritar - Versiune Recursivă
 * ============================================
 * 
 * Scrie o versiune recursivă a algoritmului Boyer-Moore folosind
 * divide and conquer.
 * 
 * HINT: Împarte array-ul în două jumătăți
 * HINT: Găsește elementul majoritar în fiecare jumătate
 * HINT: Combină rezultatele (dacă ambele jumătăți au același majoritar,
 *       verifică dacă este majoritar în întregul array)
 * 
 * Exemplu:
 * Input: arr = [3, 2, 3], n = 3
 * Output: 3
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția recursivă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 27 - Arrays: Găsire element majoritar ===\n\n");
    
    System.out.println("Exercițiu 1: Element Majoritar - Boyer-Moore Algorithm\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Element Majoritar - Metodă Hash Table\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Găsire Toate Elementele Majoritare\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Verificare Element Majoritar\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Element Majoritar - Versiune Recursivă\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
