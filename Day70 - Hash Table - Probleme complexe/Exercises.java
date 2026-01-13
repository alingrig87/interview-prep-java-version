import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class Exercises {

/*
 * Day 70 - Hash Table: Probleme Complexe
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

/* ============================================
 * EXERCIȚIU 1: Longest Consecutive Sequence
 * ============================================
 * 
 * Scrie o funcție care găsește lungimea celei mai lungi secvențe consecutive.
 * 
 * HINT: Folosește hash set pentru a verifica existența rapidă
 * HINT: Pentru fiecare element, verifică dacă este începutul unei secvențe
 * HINT: Extinde secvența cât de mult posibil
 * 
 * Exemplu:
 * Input: arr = [100, 4, 200, 1, 3, 2]
 * Output: 4 (secvența [1, 2, 3, 4])
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția longestConsecutive
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Design LRU Cache
 * ============================================
 * 
 * Scrie o implementare de LRU (Least Recently Used) cache folosind hash table
 * și doubly linked list.
 * 
 * HINT: Hash table pentru acces O(1), linked list pentru ordine
 * HINT: La acces, mută elementul la început
 * HINT: La inserare peste capacitate, elimină ultimul
 * 
 * Exemplu:
 * Input: Cache cu capacitate 2, put(1,1), put(2,2), get(1), put(3,3)
 * Output: get(2) returnează -1 (a fost eliminat)
 */
    public static void exercitiu2() {
        // TODO: Implementează LRU cache
        // TODO: Testează funcționalitatea
}

/* ============================================
 * EXERCIȚIU 3: Copy List with Random Pointer
 * ============================================
 * 
 * Scrie o funcție care copiază o listă cu pointeri random folosind hash table.
 * 
 * HINT: Folosește hash table pentru a mapa nodurile vechi la cele noi
 * HINT: Parcurge lista de două ori: una pentru creare, alta pentru random pointers
 * 
 * Exemplu:
 * Input: Listă cu random pointers
 * Output: Listă copiată cu random pointers corecți
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția copyRandomList
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: First Missing Positive
 * ============================================
 * 
 * Scrie o funcție care găsește primul număr pozitiv lipsă folosind hash table.
 * 
 * HINT: Folosește hash set pentru a marca numerele prezente
 * HINT: Caută primul număr pozitiv care lipsește
 * 
 * Exemplu:
 * Input: arr = [3, 4, -1, 1]
 * Output: 2
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția firstMissingPositive
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Design HashSet
 * ============================================
 * 
 * Scrie o implementare completă a unui HashSet folosind hash table.
 * 
 * HINT: Implementează add, remove, contains
 * HINT: Folosește chaining sau open addressing
 * 
 * Exemplu:
 * Input: add(1), add(2), contains(1), remove(1)
 * Output: HashSet funcțional
 */
    public static void exercitiu5() {
        // TODO: Implementează HashSet
        // TODO: Testează toate operațiile
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 70 - Hash Table: Probleme Complexe ===\n\n");
    
    System.out.println("Exercițiu 1: Longest Consecutive Sequence\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Design LRU Cache\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Copy List with Random Pointer\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: First Missing Positive\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Design HashSet\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
