# Day 31 - Linked List: Introducere și Structură Nod - Implementare de la Zero

## 📚 Teorie

### Ce este o Linked List?

O **Linked List** (Listă Legată) este o structură de date liniară în care elementele (noduri) sunt stocate în locații non-contigue în memorie și sunt legate prin pointeri.

### Analogie din Viața Reală

Imaginează-ți un **tren cu vagoane**:
- Fiecare vagon este un nod
- Fiecare vagon știe unde este următorul vagon (pointer)
- Vagoanele nu trebuie să fie unul lângă altul
- Poți adăuga sau elimina vagoane oriunde
- Rezultatul: structură flexibilă și dinamică

### Structură Nod - Implementare de la Zero - Implementare de la Zero

În Java, implementăm nodul ca o clasă:

```java
public class Node {
    public int data;        // Datele stocate în nod
    public Node next;       // Referință către următorul nod
    
    public Node(int data) {
        this.data = data;
        this.next = null;   // Inițial, nu are următorul nod
    }
}
```

**Diferențe față de C:**
- în Java folosim `struct` și pointeri (`*`)
- În Java folosim `class` și referințe (obiecte)
- În Java nu trebuie să eliberăm manual memoria (Garbage Collector)
- În Java `null` în loc de `null`

### Diferențe față de Array

| Caracteristică | Array | Linked List |
|---------------|-------|-------------|
| **Memorie** | Contiguă | Non-contiguă |
| **Dimensiune** | Fixă | Dinamică |
| **Acces** | O(1) - direct | O(n) - secvențial |
| **Inserare** | O(n) | O(1) - dacă ai pointer |
| **Ștergere** | O(n) | O(1) - dacă ai pointer |

### Tipuri de Linked Lists

#### 1. Singly Linked List (Listă Simplă) - Implementare de la Zero

```java
public class Node {
    public int data;
    public Node next;  // Doar o referință către următorul
}

public class LinkedList {
    private Node head;  // Referință către primul nod
    
    public public static void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }
}
```

#### 2. Doubly Linked List (Listă Dublă) - Implementare de la Zero

```java
public class DoublyNode {
    public int data;
    public DoublyNode next;   // Referință către următorul
    public DoublyNode prev;   // Referință către anterior
    
    public DoublyNode(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}
```

#### 3. Circular Linked List (Listă Circulară)

```java
// Ultimul nod pointează către primul (head)
// Poate fi simplă sau dublă
// last.next = head;
```

### Java Collections Framework - LinkedList

Java oferă implementarea `java.util.LinkedList` care este o **doubly linked list**.

#### Declarare și Utilizare

```java
import java.util.LinkedList;

LinkedList<Integer> list = new LinkedList<>();

// Adăugare elemente
list.add(10);              // Adaugă la sfârșit O(1)
list.addFirst(5);           // Adaugă la început O(1)
list.addLast(20);           // Adaugă la sfârșit O(1)
list.add(1, 15);            // Adaugă la index 1 O(n)

// Accesare
int first = list.getFirst();    // O(1)
int last = list.getLast();      // O(1)
int element = list.get(2);      // O(n) - trebuie să parcurgă

// Ștergere
list.removeFirst();        // O(1)
list.removeLast();         // O(1)
list.remove(1);            // O(n)
list.remove(Integer.valueOf(10));  // O(n)

// Parcurgere
for (Integer num : list) {
    System.out.println(num);
}
```

#### Complexitate Temporală - LinkedList (Java Collections)

| Operație | Complexitate |
|----------|--------------|
| `addFirst()` / `addLast()` | O(1) |
| `removeFirst()` / `removeLast()` | O(1) |
| `get(index)` | O(n) |
| `add(index, element)` | O(n) |
| `remove(index)` | O(n) |
| `contains(element)` | O(n) |

#### Implementare Internă (Simplificat)

LinkedList din Java Collections folosește noduri duble:

```java
// Intern (simplificat)
class LinkedList<E> {
    private static class Node<E> {
        E item;
        Node<E> next;
        Node<E> prev;
    }
    
    private Node<E> first;  // Primul nod
    private Node<E> last;   // Ultimul nod
    private int size;
    
    public public static void addFirst(E element) {
        Node<E> newNode = new Node<>(element);
        if (first == null) {
            first = last = newNode;
        } else {
            newNode.next = first;
            first.prev = newNode;
            first = newNode;
        }
        size++;
    }
}
```

### Comparație: Implementare de la Zero vs Java Collections

| Aspect | Implementare de la Zero | java.util.LinkedList |
|--------|-------------------------|---------------------|
| **Tip** | Singly Linked List | Doubly Linked List |
| **Control** | Control complet | API standardizat |
| **Învățare** | Excelent pentru înțelegere | Util pentru producție |
| **Operații** | Implementezi tu | Gata implementate |
| **Performanță** | Depinde de implementare | Optimizată |

### Avantaje

- ✅ Dimensiune dinamică (poate crește/scădea)
- ✅ Inserare/ștergere eficientă O(1)
- ✅ Nu necesită memorie contiguă
- ✅ Flexibilă și adaptabilă

### Dezavantaje

- ❌ Acces secvențial O(n) - nu poți accesa direct
- ❌ Memorie suplimentară pentru pointeri
- ❌ Nu este cache-friendly
- ❌ Mai complexă de implementat

### Exemple din Viața Reală

1. **Playlist de muzică**: Fiecare melodie știe următoarea
2. **Istoric browser**: Fiecare pagină știe următoarea și anterioara
3. **Undo/Redo**: Fiecare acțiune știe următoarea și anterioara
4. **Gestionare memorie**: Alocare dinamică de blocuri

### Când să Folosești Linked List

✅ **Folosește când**:
- Dimensiunea nu este cunoscută la început
- Inserări/ștergeri frecvente
- Nu ai nevoie de acces direct
- Memoria este fragmentată

❌ **Evită când**:
- Ai nevoie de acces direct la elemente
- Dimensiunea este cunoscută și fixă
- Performanța este critică (cache misses)

## 🎯 Concepte Cheie

1. **Nod**: Unitatea de bază cu date și pointer
2. **Pointer**: Legătură între noduri
3. **Head**: Pointer către primul nod
4. **Null**: Marker pentru sfârșitul listei

## 📝 Exemple Practice

### Implementare de la Zero

```java
// Creare nod nou
Node createNode(int data) {
    return new Node(data);
}

// Creare listă simplă
LinkedList list = new LinkedList();
list.addFirst(1);
list.addFirst(2);
list.addFirst(3);
list.print();  // 3 -> 2 -> 1 -> null

// Parcurgere manuală
Node current = list.getHead();
while (current != null) {
    System.out.println(current.data);
    current = current.next;
}

// Numărare noduri
int count = 0;
current = list.getHead();
while (current != null) {
    count++;
    current = current.next;
}
System.out.println("Număr noduri: " + count);
```

### Cu Java Collections Framework

```java
import java.util.LinkedList;

// Creare listă
LinkedList<Integer> list = new LinkedList<>();
list.add(1);
list.add(2);
list.add(3);

// Parcurgere
for (Integer num : list) {
    System.out.println(num);
}

// Sau cu iterator
Iterator<Integer> it = list.iterator();
while (it.hasNext()) {
    System.out.println(it.next());
}

// Operații comune
list.addFirst(0);        // Adaugă la început
list.addLast(4);         // Adaugă la sfârșit
int first = list.getFirst();  // Primul element
int last = list.getLast();    // Ultimul element
```

### Exemplu Complet - Implementare de la Zero

```java
public class LinkedListExample {
    public static public static void main(String[] args) {
        // Creare listă goală
        LinkedList list = new LinkedList();
        
        // Adăugare elemente
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);
        
        // Afișare
        list.print();  // 10 -> 20 -> 30 -> null
        
        // Numărare
        System.out.println("Dimensiune: " + list.size());
        
        // Verificare dacă este goală
        System.out.println("Este goală? " + list.isEmpty());
        
        // Ștergere
        list.clear();
        System.out.println("După ștergere, este goală? " + list.isEmpty());
    }
}
```

## 🔗 Legături

- Concepte anterioare: Array - Probleme Complexe Mixte (Day 30)
- Concepte următoare: Linked List - Creare și Inserare (Day 32)

## 💻 Probleme LeetCode

- [Linked List Tag](https://leetcode.com/tag/linked-list/)
- [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/)
- [Merge Two Sorted Lists](https://leetcode.com/problems/merge-two-sorted-lists/)
