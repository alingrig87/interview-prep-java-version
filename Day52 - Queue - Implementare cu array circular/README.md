import java.util.ArrayList;
import java.util.Arrays;

# Day 52 - Queue: Implementare cu Array Circular

## 📚 Teorie

### Implementare Queue cu Array Circular

Implementează o coadă folosind un array circular pentru eficiență maximă.

### Analogie din Viața Reală

Imaginează-ți un **carusel la parcul de distracții**:
- Caruselul are un număr fix de locuri
- Când ajungi la sfârșit, revii la început
- Poți adăuga și elimina persoane continuu
- Rezultatul: utilizare eficientă a spațiului

### Structură

```java
private static final int MAX_SIZE = 100;

class CircularQueue {
    int[] arr;
    int front;   // Index-ul elementului de la început
    int rear;    // Index-ul unde se adaugă următorul element
    int size;    // Numărul de elemente
};
```

### Inițializare

```java
public static void init_queue(CircularQueue q) {
    q.front = 0;
    q.rear = -1;
    q.size = 0;
}
```

### Enqueue (Adaugă Element)

```java
public static int enqueue(CircularQueue q, int data) {
    // Verifică dacă coada este plină
    if (q.size >= MAX_SIZE) {
        System.out.println("Coada este plină!\n");
        return 0;  // Eșec
    }
    
    // Adaugă element la rear
    q.rear = (q.rear + 1) % MAX_SIZE;  // Circular
    q.arr[q.rear] = data;
    q.size++;
    
    return 1;  // Succes
}
```

### Dequeue (Elimină Element)

```java
public static int dequeue(CircularQueue q) {
    // Verifică dacă coada este goală
    if (q.size == 0) {
        System.out.println("Coada este goală!\n");
        return -1;  // Eroare
    }
    
    // Elimină element de la front
    int data = q.arr[q.front];
    q.front = (q.front + 1) % MAX_SIZE;  // Circular
    q.size--;
    
    return data;
}
```

### Front (Vezi Elementul de la Început)

```java
public static int front(CircularQueue q) {
    if (q.size == 0) {
        System.out.println("Coada este goală!\n");
        return -1;
    }
    
    return q.arr[q.front];
}
```

### Rear (Vezi Elementul de la Sfârșit)

```java
public static int rear(CircularQueue q) {
    if (q.size == 0) {
        System.out.println("Coada este goală!\n");
        return -1;
    }
    
    return q.arr[q.rear];
}
```

### isEmpty (Verifică dacă este Goală)

```java
public static int is_empty(CircularQueue q) {
    return q.size == 0;
}
```

### isFull (Verifică dacă este Plină)

```java
public static int is_full(CircularQueue q) {
    return q.size >= MAX_SIZE;
}
```

### Complexitate

- **Enqueue**: O(1)
- **Dequeue**: O(1)
- **Front**: O(1)
- **Spațiu**: O(n) - unde n este dimensiunea maximă

### Avantaje

- ✅ Utilizare eficientă a spațiului
- ✅ Operații O(1)
- ✅ Nu necesită mutarea elementelor
- ✅ Cache-friendly

### Dezavantaje

- ❌ Dimensiune fixă
- ❌ Trebuie să ții evidența size-ului

### De Ce Circular?

**Fără circular**: Când rear ajunge la sfârșit, trebuie să muți toate elementele sau să resetezi indicii (ineficient).

**Cu circular**: Când rear ajunge la sfârșit, revine la început (eficient).

### Exemplu

```
MAX_SIZE = 5

Enqueue(1): front=0, rear=0, [1, _, _, _, _]
Enqueue(2): front=0, rear=1, [1, 2, _, _, _]
Enqueue(3): front=0, rear=2, [1, 2, 3, _, _]
Dequeue():   front=1, rear=2, [_, 2, 3, _, _]
Enqueue(4): front=1, rear=3, [_, 2, 3, 4, _]
Enqueue(5): front=1, rear=4, [_, 2, 3, 4, 5]
Enqueue(6): front=1, rear=0, [6, 2, 3, 4, 5] ← Circular!
```

## 🎯 Concepte Cheie

1. **Modulo pentru circular**: `(index + 1) % MAX_SIZE`
2. **Front & Rear**: Două indici pentru capete
3. **Size tracking**: Menține numărul de elemente
4. **O(1) operații**: Toate operațiile sunt constante

## 📝 Exemple Practice

```java
// Afișează toate elementele cozii (fără să le elimine)
public static void afisare_queue(CircularQueue q) {
    if (is_empty(q)) {
        System.out.println("Coada este goală\n");
        return;
    }
    
    System.out.println("Coada (de la front la rear): ");
    int index = q.front;
    for (int i = 0; i < q.size; i++) {
        System.out.println("%d " + q.arr[index]);
        index = (index + 1) % MAX_SIZE;
    }
    System.out.println("\n");
}
```

## 🔗 Legături

- Concepte anterioare: Queue - Introducere Concept FIFO (Day 51)
- Concepte următoare: Queue - Implementare cu Linked List (Day 53)

## 💻 Probleme LeetCode

- [Design Circular Queue](https://leetcode.com/problems/design-circular-queue/)
- [Design Circular Deque](https://leetcode.com/problems/design-circular-deque/)
