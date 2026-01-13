import java.util.ArrayList;
import java.util.Arrays;

# Day 53 - Queue: Implementare cu Linked List

## 📚 Teorie

### Implementare Queue cu Linked List

Implementează o coadă folosind linked list pentru stocare dinamică.

### Analogie din Viața Reală

Imaginează-ți un **lanț de persoane în coadă**:
- Fiecare persoană știe următoarea
- Prima persoană este servită primul
- Noii oameni se alătură la sfârșit
- Rezultatul: coadă flexibilă și dinamică

### Structură

```java
class QueueNode {
    int data;
    QueueNode next;
};

class Queue {
    QueueNode front;  // Pointer către primul element
    QueueNode rear;   // Pointer către ultimul element
    int size;
};
```

### Inițializare

```java
public static void init_queue(Queue q) {
    q.front = null;
    q.rear = null;
    q.size = 0;
}
```

### Enqueue (Adaugă Element)

```java
public static void enqueue(Queue q, int data) {
    // Creează nod nou
    QueueNode nod_nou = (QueueNode)new Node());
    nod_nou.data = data;
    nod_nou.next = null;
    
    // Dacă coada este goală
    if (q.rear == null) {
        q.front = nod_nou;
        q.rear = nod_nou;
    } else {
        // Adaugă la sfârșit
        q.rear->next = nod_nou;
        q.rear = nod_nou;
    }
    
    q.size++;
}
```

### Dequeue (Elimină Element)

```java
public static int dequeue(Queue q) {
    // Verifică dacă coada este goală
    if (q.front == null) {
        System.out.println("Coada este goală!\n");
        return -1;  // Eroare
    }
    
    // Elimină element de la front
    QueueNode temp = q.front;
    int data = temp.data;
    
    q.front = q.front->next;
    
    // Dacă coada devine goală
    if (q.front == null) {
        q.rear = null;
    }
    
    // Garbage collector eliberează automat;
    q.size--;
    
    return data;
}
```

### Front (Vezi Elementul de la Început)

```java
public static int front(Queue q) {
    if (q.front == null) {
        System.out.println("Coada este goală!\n");
        return -1;
    }
    
    return q.front->data;
}
```

### Rear (Vezi Elementul de la Sfârșit)

```java
public static int rear(Queue q) {
    if (q.rear == null) {
        System.out.println("Coada este goală!\n");
        return -1;
    }
    
    return q.rear->data;
}
```

### isEmpty (Verifică dacă este Goală)

```java
public static int is_empty(Queue q) {
    return q.front == null;
}
```

### Size (Numără Elementele)

```java
public static int size(Queue q) {
    return q.size;
}
```

### Complexitate

- **Enqueue**: O(1)
- **Dequeue**: O(1)
- **Front**: O(1)
- **Rear**: O(1)
- **Spațiu**: O(n) - un nod per element

### Avantaje

- ✅ Dimensiune dinamică (fără limită)
- ✅ Nu rămâne cu spațiu nefolosit
- ✅ Operații rapide O(1)
- ✅ Flexibil

### Dezavantaje

- ❌ Memorie suplimentară pentru pointeri
- ❌ Nu este cache-friendly
- ❌ Overhead de alocare memorie

### Comparație cu Array Circular

| Caracteristică | Array Circular | Linked List |
|---------------|----------------|-------------|
| **Dimensiune** | Fixă | Dinamică |
| **Enqueue** | O(1) | O(1) |
| **Dequeue** | O(1) | O(1) |
| **Memorie** | Contiguă | Non-contiguă |
| **Cache** | Friendly | Not friendly |
| **Overhead** | Mic | Pointer per nod |

### Variante

#### Queue cu Doubly Linked List (pentru Dequeue de la Rear)

```java
class DoublyQueueNode {
    int data;
    DoublyQueueNode next;
    DoublyQueueNode prev;
};

// Permite enqueue și dequeue de la ambele capete
```

## 🎯 Concepte Cheie

1. **Front & Rear pointers**: Menține pointeri la ambele capete
2. **null pentru goală**: Convenție pentru coadă goală
3. **Alocare dinamică**: Malloc pentru fiecare nod
4. **Free memorie**: Nu uita să eliberezi memoria

## 📝 Exemple Practice

```java
// Șterge toate elementele
public static void clear_queue(Queue q) {
    while (!is_empty(q)) {
        dequeue(q);
    }
}

// Copiază o coadă
Queue copy_queue(Queue original) {
    Queue copy = (Queue)new Node());
    init_queue(copy);
    
    QueueNode current = original.front;
    while (current != null) {
        enqueue(copy, current.data);
        current = current.next;
    }
    
    return copy;
}
```

## 🔗 Legături

- Concepte anterioare: Queue - Implementare cu Array Circular (Day 52)
- Concepte următoare: Queue - Deque Introducere (Day 54)

## 💻 Probleme LeetCode

- [Implement Queue using Linked List](https://leetcode.com/problems/implement-queue-using-stacks/)
- [Design Linked List](https://leetcode.com/problems/design-linked-list/)
