import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/*
 * Day 33 - Linked List: Ștergere și Căutare
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class Node {
    int data;
    Node next;
};

/* ============================================
 * EXERCIȚIU 1: Ștergere Nod de la Început
 * ============================================
 * 
 * Scrie o funcție care șterge primul nod din listă.
 * 
 * HINT: Dacă lista este goală, returnează NULL
 * HINT: Salvează head->next într-un pointer temporar
 * HINT: Eliberează head
 * HINT: Returnează pointer-ul temporar ca noul head
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 3 -> NULL
 * Output: Listă: 2 -> 3 -> NULL
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția deleteFromBeginning
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Ștergere Nod de la Sfârșit
 * ============================================
 * 
 * Scrie o funcție care șterge ultimul nod din listă.
 * 
 * HINT: Dacă lista are un singur nod, eliberează-l și returnează NULL
 * HINT: Parcurge până la penultimul nod
 * HINT: Eliberează ultimul nod și setează next al penultimului la NULL
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 3 -> NULL
 * Output: Listă: 1 -> 2 -> NULL
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția deleteFromEnd
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Ștergere Nod cu Valoare Specifică
 * ============================================
 * 
 * Scrie o funcție care șterge primul nod cu o valoare dată.
 * 
 * HINT: Dacă head are valoarea, șterge head
 * HINT: Altfel, parcurge lista și caută nodul
 * HINT: Când găsești, conectează nodul anterior la next
 * HINT: Eliberează nodul găsit
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 3 -> NULL, val = 2
 * Output: Listă: 1 -> 3 -> NULL
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția deleteByValue
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Căutare Element
 * ============================================
 * 
 * Scrie o funcție care caută un element în listă și returnează
 * pointer-ul la nod dacă există, altfel NULL.
 * 
 * HINT: Parcurge lista de la head
 * HINT: Compară data fiecărui nod cu valoarea căutată
 * HINT: Dacă găsești, returnează pointer-ul la nod
 * HINT: Dacă ajungi la NULL, returnează NULL
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 3 -> NULL, val = 2
 * Output: Pointer la nod cu data = 2
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția search
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Ștergere Nod la Poziție Specifică
 * ============================================
 * 
 * Scrie o funcție care șterge nodul de la o poziție specifică (index).
 * 
 * HINT: Dacă poziția este 0, șterge head
 * HINT: Altfel, parcurge până la poziția-1
 * HINT: Conectează nodul anterior la next al nodului de șters
 * HINT: Eliberează nodul
 * 
 * Exemplu:
 * Input: Listă: 1 -> 2 -> 3 -> NULL, pos = 1
 * Output: Listă: 1 -> 3 -> NULL
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția deleteAtPosition
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 33 - Linked List: Ștergere și Căutare ===\n\n");
    
    System.out.println("Exercițiu 1: Ștergere Nod de la Început\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Ștergere Nod de la Sfârșit\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Ștergere Nod cu Valoare Specifică\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Căutare Element\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Ștergere Nod la Poziție Specifică\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
