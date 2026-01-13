import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 28 - Arrays: Probleme cu frecvențe
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Numărare Frecvențe Elemente
 * ============================================
 * 
 * Scrie o funcție care numără frecvența fiecărui element dintr-un array
 * și le afișează.
 * 
 * HINT: Folosește hash table sau array de frecvență
 * HINT: Parcurge array-ul și incrementează contorul pentru fiecare element
 * 
 * Exemplu:
 * Input: arr = [1, 2, 2, 3, 1, 2], n = 6
 * Output: 1: 2, 2: 3, 3: 1
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care numără frecvențele
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Găsire Element cu Frecvență Maximă
 * ============================================
 * 
 * Scrie o funcție care găsește elementul cu cea mai mare frecvență.
 * 
 * HINT: Numără frecvențele și găsește maximul
 * 
 * Exemplu:
 * Input: arr = [1, 2, 2, 3, 1, 2], n = 6
 * Output: 2 (apare de 3 ori)
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care găsește elementul cu frecvență maximă
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Găsire K Elemente Cele Mai Frecvente
 * ============================================
 * 
 * Scrie o funcție care găsește k elemente cu cele mai mari frecvențe.
 * 
 * HINT: Numără frecvențele
 * HINT: Sortează după frecvență sau folosește heap
 * HINT: Returnează primele k
 * 
 * Exemplu:
 * Input: arr = [1, 1, 1, 2, 2, 3], n = 6, k = 2
 * Output: [1, 2] (sau [2, 1])
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care găsește k elemente frecvente
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Găsire Elemente cu Frecvență Specifică
 * ============================================
 * 
 * Scrie o funcție care găsește toate elementele care apar de exact k ori.
 * 
 * HINT: Numără frecvențele
 * HINT: Filtrează elementele cu frecvență == k
 * 
 * Exemplu:
 * Input: arr = [1, 2, 2, 3, 1, 2], n = 6, k = 2
 * Output: [1] (apare de exact 2 ori)
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care găsește elementele cu frecvență k
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Sortare după Frecvență
 * ============================================
 * 
 * Scrie o funcție care sortează elementele unui array după frecvența lor
 * (elementele cu frecvență mai mare apar primul).
 * 
 * HINT: Numără frecvențele
 * HINT: Sortează array-ul folosind frecvențele ca criteriu
 * HINT: Dacă frecvențele sunt egale, păstrează ordinea originală
 * 
 * Exemplu:
 * Input: arr = [2, 3, 1, 3, 2], n = 5
 * Output: [2, 2, 3, 3, 1] sau [3, 3, 2, 2, 1]
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția de sortare după frecvență
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 28 - Arrays: Probleme cu frecvențe ===\n\n");
    
    System.out.println("Exercițiu 1: Numărare Frecvențe Elemente\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Găsire Element cu Frecvență Maximă\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Găsire K Elemente Cele Mai Frecvente\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Găsire Elemente cu Frecvență Specifică\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Sortare după Frecvență\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
