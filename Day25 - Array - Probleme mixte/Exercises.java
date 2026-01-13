import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 25 - Arrays: Probleme mixte
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Rotire Array la Stânga
 * ============================================
 * 
 * Scrie o funcție care rotește un array la stânga cu k poziții.
 * 
 * HINT: Folosește reverse: reverse primele k, reverse restul, reverse tot
 * HINT: Sau folosește un array auxiliar
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5, k = 2
 * Output: arr = [3, 4, 5, 1, 2]
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția de rotire
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Găsire Element Majoritar
 * ============================================
 * 
 * Scrie o funcție care găsește elementul majoritar (apare de > n/2 ori)
 * folosind algoritmul Boyer-Moore.
 * 
 * HINT: Algoritmul Boyer-Moore: candidați și contor
 * HINT: Dacă element == candidat, incrementează contor
 * HINT: Altfel, decrementează contor; dacă contor == 0, schimbă candidatul
 * 
 * Exemplu:
 * Input: arr = [3, 2, 3], n = 3
 * Output: 3
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția Boyer-Moore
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
 * EXERCIȚIU 4: Găsire Element Lipsă
 * ============================================
 * 
 * Scrie o funcție care găsește elementul lipsă dintr-un array
 * care conține numere de la 1 la n (cu un element lipsă).
 * 
 * HINT: Suma așteptată = n*(n+1)/2
 * HINT: Suma actuală = suma elementelor
 * HINT: Element lipsă = suma așteptată - suma actuală
 * 
 * Exemplu:
 * Input: arr = [1, 2, 4, 5], n = 5
 * Output: 3
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care găsește elementul lipsă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Găsire Duplicate
 * ============================================
 * 
 * Scrie o funcție care găsește toate duplicatele dintr-un array
 * care conține numere de la 1 la n-1 (cu unul sau mai multe duplicate).
 * 
 * HINT: Folosește hash table sau array de frecvență
 * HINT: Sau folosește Floyd's cycle detection dacă array-ul poate fi modificat
 * 
 * Exemplu:
 * Input: arr = [1, 3, 4, 2, 2], n = 5
 * Output: [2]
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care găsește duplicatele
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 25 - Arrays: Probleme mixte ===\n\n");
    
    System.out.println("Exercițiu 1: Rotire Array la Stânga\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Găsire Element Majoritar\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Găsire Toate Elementele Majoritare\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Găsire Element Lipsă\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Găsire Duplicate\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
