/**
 * Implementare de la zero a unei Linked List simple
 * 
 * Această clasă implementează o listă simplă legată de la zero,
 * fără a folosi Java Collections Framework.
 * 
 * Explicație implementare:
 * - Head: referință către primul nod din listă
 * - Size: numărul de noduri din listă (opțional, pentru eficiență)
 * - Fiecare nod conține date și o referință către următorul nod
 * - Ultimul nod are next = null
 */
public class LinkedList {
    private Node head;  // Referință către primul nod
    private int size;   // Numărul de noduri (pentru eficiență)
    
    /**
     * Constructor - creează o listă goală
     */
    public LinkedList() {
        this.head = null;
        this.size = 0;
    }
    
    /**
     * Verifică dacă lista este goală
     * 
     * @return true dacă lista este goală, false altfel
     */
    public boolean isEmpty() {
        return head == null;
    }
    
    /**
     * Returnează numărul de noduri din listă
     * 
     * @return dimensiunea listei
     */
    public int size() {
        return size;
    }
    
    /**
     * Adaugă un nod la începutul listei
     * Complexitate: O(1)
     * 
     * @param data Valoarea de adăugat
     */
    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;  // Noul nod pointează către vechiul head
        head = newNode;       // Head devine noul nod
        size++;
    }
    
    /**
     * Adaugă un nod la sfârșitul listei
     * Complexitate: O(n) - trebuie să parcurgem până la sfârșit
     * 
     * @param data Valoarea de adăugat
     */
    public void addLast(int data) {
        Node newNode = new Node(data);
        
        if (head == null) {
            // Lista este goală, noul nod devine head
            head = newNode;
        } else {
            // Parcurgem până la ultimul nod
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            // Legăm noul nod la ultimul
            current.next = newNode;
        }
        size++;
    }
    
    /**
     * Afișează toate elementele listei
     * Complexitate: O(n)
     */
    public void print() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
    
    /**
     * Numără nodurile din listă (parcurgere manuală)
     * Complexitate: O(n)
     * 
     * @return numărul de noduri
     */
    public int countNodes() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }
    
    /**
     * Șterge toate nodurile din listă
     * În Java, garbage collector-ul va elibera automat memoria
     * când nu mai există referințe către noduri
     */
    public void clear() {
        head = null;
        size = 0;
        // Garbage collector va elibera automat nodurile
    }
    
    /**
     * Returnează head-ul listei (pentru exerciții)
     */
    public Node getHead() {
        return head;
    }
    
    /**
     * Setează head-ul listei (pentru exerciții)
     */
    public void setHead(Node head) {
        this.head = head;
    }
}

