/**
 * Implementare de la zero a unui Hash Table
 * 
 * Hash Table este o structură de date care stochează perechi cheie-valoare
 * și permite accesare rapidă O(1) în medie folosind funcții hash.
 * 
 * Această implementare folosește chaining (linked lists) pentru rezolvarea coliziunilor.
 */
public class HashTable {
    private static final int DEFAULT_CAPACITY = 16;
    private HashNode[] buckets;
    private int size;
    private int capacity;
    
    /**
     * Nod pentru linked list (chaining)
     */
    private static class HashNode {
        int key;
        int value;
        HashNode next;
        
        HashNode(int key, int value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }
    
    /**
     * Constructor - creează un hash table cu capacitate default
     */
    public HashTable() {
        this(DEFAULT_CAPACITY);
    }
    
    /**
     * Constructor cu capacitate custom
     */
    public HashTable(int capacity) {
        this.capacity = capacity;
        this.buckets = new HashNode[capacity];
        this.size = 0;
    }
    
    /**
     * Funcție hash simplă - modulo
     * Complexitate: O(1)
     * 
     * @param key Cheia de hash-uit
     * @return Indexul în array
     */
    private int hash(int key) {
        return Math.abs(key) % capacity;
    }
    
    /**
     * Funcție hash pentru string-uri (djb2 algorithm)
     * Complexitate: O(k) unde k este lungimea string-ului
     * 
     * @param str String-ul de hash-uit
     * @return Indexul în array
     */
    private int hash(String str) {
        int hash = 5381;
        for (int i = 0; i < str.length(); i++) {
            hash = ((hash << 5) + hash) + str.charAt(i);
        }
        return Math.abs(hash) % capacity;
    }
    
    /**
     * Adaugă sau actualizează o pereche cheie-valoare
     * Complexitate: O(1) în medie, O(n) în cel mai rău caz
     * 
     * @param key Cheia
     * @param value Valoarea
     */
    public void put(int key, int value) {
        int index = hash(key);
        HashNode node = buckets[index];
        
        // Caută dacă cheia există deja
        while (node != null) {
            if (node.key == key) {
                node.value = value; // Actualizează valoarea
                return;
            }
            node = node.next;
        }
        
        // Adaugă nod nou la începutul listei
        HashNode newNode = new HashNode(key, value);
        newNode.next = buckets[index];
        buckets[index] = newNode;
        size++;
    }
    
    /**
     * Returnează valoarea asociată cu o cheie
     * Complexitate: O(1) în medie, O(n) în cel mai rău caz
     * 
     * @param key Cheia căutată
     * @return Valoarea sau -1 dacă nu există
     */
    public int get(int key) {
        int index = hash(key);
        HashNode node = buckets[index];
        
        while (node != null) {
            if (node.key == key) {
                return node.value;
            }
            node = node.next;
        }
        
        return -1; // Nu există
    }
    
    /**
     * Șterge o pereche cheie-valoare
     * Complexitate: O(1) în medie, O(n) în cel mai rău caz
     * 
     * @param key Cheia de șters
     * @return true dacă a fost ștearsă, false dacă nu există
     */
    public boolean remove(int key) {
        int index = hash(key);
        HashNode node = buckets[index];
        
        if (node == null) {
            return false;
        }
        
        // Dacă este primul nod
        if (node.key == key) {
            buckets[index] = node.next;
            size--;
            return true;
        }
        
        // Caută în restul listei
        while (node.next != null) {
            if (node.next.key == key) {
                node.next = node.next.next;
                size--;
                return true;
            }
            node = node.next;
        }
        
        return false;
    }
    
    /**
     * Verifică dacă o cheie există
     * Complexitate: O(1) în medie, O(n) în cel mai rău caz
     */
    public boolean containsKey(int key) {
        return get(key) != -1;
    }
    
    /**
     * Returnează numărul de perechi stocate
     */
    public int size() {
        return size;
    }
    
    /**
     * Verifică dacă hash table-ul este gol
     */
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * Afișează conținutul hash table-ului (pentru debugging)
     */
    public void print() {
        System.out.println("Hash Table:");
        for (int i = 0; i < capacity; i++) {
            HashNode node = buckets[i];
            if (node != null) {
                System.out.print("Bucket " + i + ": ");
                while (node != null) {
                    System.out.print("(" + node.key + ", " + node.value + ") ");
                    node = node.next;
                }
                System.out.println();
            }
        }
    }
}

