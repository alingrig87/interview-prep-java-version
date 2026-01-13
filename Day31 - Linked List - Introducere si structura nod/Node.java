/**
 * Implementare de la zero a unui nod pentru Linked List
 * 
 * Această clasă reprezintă un nod într-o listă simplă legată.
 * Fiecare nod conține date și o referință către următorul nod.
 */
public class Node {
    public int data;        // Datele stocate în nod
    public Node next;       // Referință către următorul nod
    
    /**
     * Constructor pentru crearea unui nod nou
     * 
     * @param data Valoarea care va fi stocată în nod
     */
    public Node(int data) {
        this.data = data;
        this.next = null;  // Inițial, nu are următorul nod
    }
    
    /**
     * Constructor pentru crearea unui nod cu referință către următorul
     * 
     * @param data Valoarea care va fi stocată în nod
     * @param next Referința către următorul nod
     */
    public Node(int data, Node next) {
        this.data = data;
        this.next = next;
    }
    
    /**
     * Returnează reprezentarea string a nodului
     */
    @Override
    public String toString() {
        return String.valueOf(data);
    }
}

