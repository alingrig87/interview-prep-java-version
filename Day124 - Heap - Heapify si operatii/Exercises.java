public class Exercises {

/*
 * Day 124 - Heap: Heapify și Operații
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class Heap {
    int* array;
    int size;
    int capacity;
};

/* ============================================
 * EXERCIȚIU 1: Build Heap din Array
 * ============================================
 * 
 * Scrie o funcție care construiește un heap dintr-un array existent.
 * 
 * HINT: Apelează heapifyDown pentru fiecare nod non-frunză
 * HINT: Începe de la ultimul nod non-frunză și mergi în sus
 * 
 * Exemplu:
 * Input: arr = [4, 10, 3, 5, 1]
 * Output: Heap construit
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția buildHeap
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Heap Sort
 * ============================================
 * 
 * Scrie o funcție care sortează un array folosind heap sort.
 * 
 * HINT: Construiește max heap
 * HINT: Extrage maximul și pune-l la sfârșit
 * HINT: Repetă până când heap-ul este gol
 * 
 * Exemplu:
 * Input: arr = [4, 10, 3, 5, 1]
 * Output: [1, 3, 4, 5, 10]
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția heapSort
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Peek (Get Max/Min)
 * ============================================
 * 
 * Scrie o funcție care returnează elementul maxim/minim fără să-l extragă.
 * 
 * HINT: Returnează root-ul (array[0])
 * 
 * Exemplu:
 * Input: Max heap
 * Output: Elementul maxim (fără extragere)
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția peek
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Delete Element
 * ============================================
 * 
 * Scrie o funcție care șterge un element la un index dat din heap.
 * 
 * HINT: Înlocuiește elementul cu ultimul
 * HINT: Apelează heapifyDown sau heapifyUp în funcție de caz
 * 
 * Exemplu:
 * Input: Heap și index
 * Output: Element șters
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția deleteAtIndex
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Update Element
 * ============================================
 * 
 * Scrie o funcție care actualizează valoarea unui element la un index dat.
 * 
 * HINT: Actualizează valoarea
 * HINT: Apelează heapifyUp sau heapifyDown pentru a ajusta
 * 
 * Exemplu:
 * Input: Heap, index, new_value
 * Output: Element actualizat
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția updateAtIndex
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 124 - Heap: Heapify și Operații ===\n\n");
    
    System.out.println("Exercițiu 1: Build Heap din Array\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Heap Sort\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Peek (Get Max/Min)\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Delete Element\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Update Element\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
