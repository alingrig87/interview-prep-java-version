/*
 * Day 31 - Linked List: Introducere și Structură Nod
 * 
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în metodele corespunzătoare
 * - Folosește implementarea de la zero (Node și LinkedList)
 * - Testează codul cu input-uri diferite
 */

/**
 * EXERCIȚIU 1: Creare Nod
 * ============================================
 * 
 * Scrie o metodă care creează un nou nod cu o valoare dată.
 * 
 * HINT: Folosește constructorul clasei Node
 * HINT: Node newNode = new Node(valoare);
 * 
 * Exemplu:
 * Input: val = 5
 * Output: Un nod cu data = 5, next = null
 */
public class Exercises {
    
    public static void exercitiu1() {
        // TODO: Creează un nod cu valoarea 5
        // TODO: Verifică că nodul a fost creat corect
        // TODO: Afișează datele nodului
    }

    /* ============================================
     * EXERCIȚIU 2: Creare Listă Simplă
     * ============================================
     * 
     * Scrie cod care creează o listă simplă cu 3 noduri.
     * 
     * HINT: Creează 3 noduri
     * HINT: Leagă-le împreună: nod1.next = nod2, nod2.next = nod3
     * HINT: Sau folosește LinkedList.addLast() sau addFirst()
     * 
     * Exemplu:
     * Input: valori = [1, 2, 3]
     * Output: Listă: 1 -> 2 -> 3 -> null
     */
    public static void exercitiu2() {
        // TODO: Creează o listă simplă cu 3 noduri
        // TODO: Leagă nodurile împreună
        // TODO: Afișează lista
    }

    /* ============================================
     * EXERCIȚIU 3: Afișare Listă
     * ============================================
     * 
     * Scrie o metodă care afișează toate elementele unei liste.
     * 
     * HINT: Parcurge lista de la head
     * HINT: Afișează data fiecărui nod
     * HINT: Continuă până când next == null
     * HINT: Sau folosește metoda print() din LinkedList
     * 
     * Exemplu:
     * Input: Listă: 1 -> 2 -> 3 -> null
     * Output: 1 2 3
     */
    public static void exercitiu3() {
        // TODO: Creează o listă de test
        // TODO: Scrie metoda de afișare (sau folosește print())
        // TODO: Testează metoda
    }

    /* ============================================
     * EXERCIȚIU 4: Numărare Noduri
     * ============================================
     * 
     * Scrie o metodă care numără câte noduri sunt într-o listă.
     * 
     * HINT: Parcurge lista și incrementează un contor
     * HINT: Sau folosește metoda size() sau countNodes() din LinkedList
     * 
     * Exemplu:
     * Input: Listă: 1 -> 2 -> 3 -> null
     * Output: 3
     */
    public static void exercitiu4() {
        // TODO: Creează o listă de test
        // TODO: Scrie metoda care numără nodurile (sau folosește size())
        // TODO: Testează metoda
    }

    /* ============================================
     * EXERCIȚIU 5: Eliberare Memorie
     * ============================================
     * 
     * În Java, nu trebuie să eliberăm manual memoria ca în C.
     * Garbage Collector face asta automat când nu mai există referințe.
     * 
     * Scrie cod care "șterge" o listă setând head = null.
     * 
     * HINT: Setează head = null
     * HINT: Sau folosește metoda clear() din LinkedList
     * 
     * Exemplu:
     * Input: Listă: 1 -> 2 -> 3 -> null
     * Output: Lista este ștearsă (head = null)
     */
    public static void exercitiu5() {
        // TODO: Creează o listă de test
        // TODO: Șterge lista (setează head = null sau folosește clear())
        // TODO: Verifică că lista este goală
    }

    /* ============================================
     * MAIN - Testează toate exercițiile
     * ============================================
     */
    public static void main(String[] args) {
        System.out.println("=== Day 31 - Linked List: Introducere și Structură Nod ===\n");
        
        System.out.println("Exercițiu 1: Creare Nod");
        exercitiu1();
        System.out.println();
        
        System.out.println("Exercițiu 2: Creare Listă Simplă");
        exercitiu2();
        System.out.println();
        
        System.out.println("Exercițiu 3: Afișare Listă");
        exercitiu3();
        System.out.println();
        
        System.out.println("Exercițiu 4: Numărare Noduri");
        exercitiu4();
        System.out.println();
        
        System.out.println("Exercițiu 5: Eliberare Memorie");
        exercitiu5();
        System.out.println();
    }
}

