/**
 * Implementare de la zero a unui Stack (LIFO - Last In First Out)
 * 
 * Stack este o structură de date liniară în care:
 * - Elementele sunt adăugate și eliminate doar de la un singur capăt (top)
 * - Ultimul element adăugat este primul eliminat (LIFO)
 * 
 * Operații principale:
 * - push(element): Adaugă un element în stack O(1)
 * - pop(): Elimină și returnează elementul din vârf O(1)
 * - peek(): Returnează elementul din vârf fără să-l elimine O(1)
 * - isEmpty(): Verifică dacă stack-ul este gol O(1)
 * - size(): Returnează numărul de elemente O(1)
 */
public class Stack {
    private static final int MAX_SIZE = 100;
    private int[] data;
    private int top;
    private int size;
    
    /**
     * Constructor - creează un stack gol
     */
    public Stack() {
        this.data = new int[MAX_SIZE];
        this.top = -1;  // -1 indică stack gol
        this.size = 0;
    }
    
    /**
     * Constructor cu dimensiune custom
     */
    public Stack(int capacity) {
        this.data = new int[capacity];
        this.top = -1;
        this.size = 0;
    }
    
    /**
     * Verifică dacă stack-ul este gol
     * Complexitate: O(1)
     */
    public boolean isEmpty() {
        return top == -1;
    }
    
    /**
     * Verifică dacă stack-ul este plin
     * Complexitate: O(1)
     */
    public boolean isFull() {
        return top == data.length - 1;
    }
    
    /**
     * Adaugă un element în stack (push)
     * Complexitate: O(1)
     * 
     * @param element Elementul de adăugat
     * @throws StackOverflowError dacă stack-ul este plin
     */
    public void push(int element) {
        if (isFull()) {
            throw new StackOverflowError("Stack is full!");
        }
        top++;
        data[top] = element;
        size++;
    }
    
    /**
     * Elimină și returnează elementul din vârf (pop)
     * Complexitate: O(1)
     * 
     * @return Elementul eliminat
     * @throws RuntimeException dacă stack-ul este gol
     */
    public int pop() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty!");
        }
        int element = data[top];
        top--;
        size--;
        return element;
    }
    
    /**
     * Returnează elementul din vârf fără să-l elimine (peek)
     * Complexitate: O(1)
     * 
     * @return Elementul din vârf
     * @throws RuntimeException dacă stack-ul este gol
     */
    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Stack is empty!");
        }
        return data[top];
    }
    
    /**
     * Returnează numărul de elemente din stack
     * Complexitate: O(1)
     */
    public int size() {
        return size;
    }
    
    /**
     * Afișează conținutul stack-ului (pentru debugging)
     */
    public void print() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Stack (top to bottom): ");
        for (int i = top; i >= 0; i--) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }
}

