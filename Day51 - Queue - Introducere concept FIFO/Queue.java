/**
 * Implementare de la zero a unui Queue (FIFO - First In First Out)
 * 
 * Queue este o structură de date liniară în care:
 * - Elementele sunt adăugate la un capăt (rear) și eliminate de la celălalt (front)
 * - Primul element adăugat este primul eliminat (FIFO)
 * 
 * Operații principale:
 * - enqueue(element): Adaugă un element în queue O(1)
 * - dequeue(): Elimină și returnează primul element O(1)
 * - front(): Returnează primul element fără să-l elimine O(1)
 * - isEmpty(): Verifică dacă queue-ul este gol O(1)
 * - size(): Returnează numărul de elemente O(1)
 */
public class Queue {
    private static final int MAX_SIZE = 100;
    private int[] data;
    private int front;  // Indexul primului element
    private int rear;   // Indexul ultimului element
    private int size;
    
    /**
     * Constructor - creează un queue gol
     */
    public Queue() {
        this.data = new int[MAX_SIZE];
        this.front = -1;  // -1 indică queue gol
        this.rear = -1;
        this.size = 0;
    }
    
    /**
     * Constructor cu dimensiune custom
     */
    public Queue(int capacity) {
        this.data = new int[capacity];
        this.front = -1;
        this.rear = -1;
        this.size = 0;
    }
    
    /**
     * Verifică dacă queue-ul este gol
     * Complexitate: O(1)
     */
    public boolean isEmpty() {
        return front == -1 || front > rear;
    }
    
    /**
     * Verifică dacă queue-ul este plin
     * Complexitate: O(1)
     */
    public boolean isFull() {
        return rear == data.length - 1;
    }
    
    /**
     * Adaugă un element în queue (enqueue)
     * Complexitate: O(1)
     * 
     * @param element Elementul de adăugat
     * @throws RuntimeException dacă queue-ul este plin
     */
    public void enqueue(int element) {
        if (isFull()) {
            throw new RuntimeException("Queue is full!");
        }
        
        if (isEmpty()) {
            front = 0;
        }
        rear++;
        data[rear] = element;
        size++;
    }
    
    /**
     * Elimină și returnează primul element (dequeue)
     * Complexitate: O(1)
     * 
     * @return Elementul eliminat
     * @throws RuntimeException dacă queue-ul este gol
     */
    public int dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty!");
        }
        
        int element = data[front];
        front++;
        
        // Dacă queue-ul devine gol după dequeue
        if (front > rear) {
            front = -1;
            rear = -1;
        }
        
        size--;
        return element;
    }
    
    /**
     * Returnează primul element fără să-l elimine (front)
     * Complexitate: O(1)
     * 
     * @return Primul element
     * @throws RuntimeException dacă queue-ul este gol
     */
    public int front() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty!");
        }
        return data[front];
    }
    
    /**
     * Returnează numărul de elemente din queue
     * Complexitate: O(1)
     */
    public int size() {
        return size;
    }
    
    /**
     * Afișează conținutul queue-ului (pentru debugging)
     */
    public void print() {
        if (isEmpty()) {
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue (front to rear): ");
        for (int i = front; i <= rear; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }
}

