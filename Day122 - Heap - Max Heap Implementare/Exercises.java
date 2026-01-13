public class Exercises {

/*
 * Day 122 - Heap: Max Heap Implementare
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class MaxHeap {
    int* array;
    int size;
    int capacity;
};

/* ============================================
 * EXERCIȚIU 1: Creare Max Heap
 * ============================================
 * 
 * Scrie o funcție care creează un max heap gol.
 * 
 * HINT: Alocă memorie pentru array
 * HINT: Inițializează size = 0, capacity = max_size
 * 
 * Exemplu:
 * Input: capacity = 10
 * Output: Max heap creat
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția createMaxHeap
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Heapify Up (Max Heap)
 * ============================================
 * 
 * Scrie o funcție care ajustează heap-ul în sus pentru a menține
 * proprietatea max heap.
 * 
 * HINT: Compară nodul cu părintele
 * HINT: Dacă nodul > părinte, schimbă-le și continuă
 * 
 * Exemplu:
 * Input: Heap și index
 * Output: Heap ajustat
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția heapifyUp
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Heapify Down (Max Heap)
 * ============================================
 * 
 * Scrie o funcție care ajustează heap-ul în jos pentru a menține
 * proprietatea max heap.
 * 
 * HINT: Compară nodul cu copiii
 * HINT: Schimbă cu cel mai mare copil și continuă
 * 
 * Exemplu:
 * Input: Heap și index
 * Output: Heap ajustat
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția heapifyDown
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Insert în Max Heap
 * ============================================
 * 
 * Scrie o funcție care inserează un element în max heap.
 * 
 * HINT: Adaugă elementul la sfârșit
 * HINT: Apelează heapifyUp pentru a ajusta
 * 
 * Exemplu:
 * Input: Heap și val = 10
 * Output: Element inserat
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția insertMaxHeap
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Extract Max
 * ============================================
 * 
 * Scrie o funcție care extrage și returnează elementul maxim din heap.
 * 
 * HINT: Salvează root, înlocuiește cu ultimul element
 * HINT: Apelează heapifyDown pentru a ajusta
 * 
 * Exemplu:
 * Input: Max heap
 * Output: Elementul maxim extras
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția extractMax
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 122 - Heap: Max Heap Implementare ===\n\n");
    
    System.out.println("Exercițiu 1: Creare Max Heap\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Heapify Up (Max Heap)\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Heapify Down (Max Heap)\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Insert în Max Heap\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Extract Max\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
