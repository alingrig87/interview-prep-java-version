import java.util.ArrayList;
import java.util.Arrays;

# Day 54 - Queue: Deque Introducere

## 📚 Teorie

### Ce este un Deque?

Un **Deque** (Double-Ended Queue) este o coadă care permite adăugarea și eliminarea elementelor de la ambele capete (front și rear).

### Analogie din Viața Reală

Imaginează-ți o **coadă la ambele capete**:
- Poți adăuga oameni la început sau la sfârșit
- Poți elimina oameni de la început sau de la sfârșit
- Flexibilitate maximă în gestionarea cozii
- Rezultatul: structură versatilă pentru multe aplicații

### Operații Principale

1. **addFront**: Adaugă element la început
2. **addRear**: Adaugă element la sfârșit
3. **removeFront**: Elimină element de la început
4. **removeRear**: Elimină element de la sfârșit
5. **getFront**: Returnează elementul de la început
6. **getRear**: Returnează elementul de la sfârșit

### Structură cu Doubly Linked List

```java
class DequeNode {
    int data;
    DequeNode next;
    DequeNode prev;
};

class Deque {
    DequeNode front;
    DequeNode rear;
    int size;
};
```

### Inițializare

```java
public static void init_deque(Deque dq) {
    dq.front = null;
    dq.rear = null;
    dq.size = 0;
}
```

### Add Front

```java
public static void add_front(Deque dq, int data) {
    DequeNode nod_nou = (DequeNode)new Node());
    nod_nou.data = data;
    nod_nou.prev = null;
    nod_nou.next = dq.front;
    
    if (dq.front == null) {
        // Deque gol
        dq.rear = nod_nou;
    } else {
        dq.front->prev = nod_nou;
    }
    
    dq.front = nod_nou;
    dq.size++;
}
```

### Add Rear

```java
public static void add_rear(Deque dq, int data) {
    DequeNode nod_nou = (DequeNode)new Node());
    nod_nou.data = data;
    nod_nou.next = null;
    nod_nou.prev = dq.rear;
    
    if (dq.rear == null) {
        // Deque gol
        dq.front = nod_nou;
    } else {
        dq.rear->next = nod_nou;
    }
    
    dq.rear = nod_nou;
    dq.size++;
}
```

### Remove Front

```java
public static int remove_front(Deque dq) {
    if (dq.front == null) {
        System.out.println("Deque este gol!\n");
        return -1;
    }
    
    DequeNode temp = dq.front;
    int data = temp.data;
    
    dq.front = dq.front->next;
    
    if (dq.front == null) {
        dq.rear = null;
    } else {
        dq.front->prev = null;
    }
    
    // Garbage collector eliberează automat;
    dq.size--;
    
    return data;
}
```

### Remove Rear

```java
public static int remove_rear(Deque dq) {
    if (dq.rear == null) {
        System.out.println("Deque este gol!\n");
        return -1;
    }
    
    DequeNode temp = dq.rear;
    int data = temp.data;
    
    dq.rear = dq.rear->prev;
    
    if (dq.rear == null) {
        dq.front = null;
    } else {
        dq.rear->next = null;
    }
    
    // Garbage collector eliberează automat;
    dq.size--;
    
    return data;
}
```

### Complexitate

- **Toate operațiile**: O(1)
- **Spațiu**: O(n) - un nod per element

### Exemple din Viața Reală

1. **Undo/Redo**: Adaugi și elimini de la ambele capete
2. **Browser history**: Navighezi înainte și înapoi
3. **Sliding window**: Gestionezi fereastra de la ambele capete
4. **Palindrome checker**: Verifici palindroame eficient

### Aplicații

#### Palindrome Checker

```java
public static int este_palindrom_deque(char* s) {
    struct Deque dq;
    init_deque(&dq);
    
    // Adaugă toate caracterele
    int n = strlen(s);
    for (int i = 0; i < n; i++) {
        add_rear(&dq, s[i]);
    }
    
    // Compară de la ambele capete
    while (dq.size > 1) {
        if (remove_front(&dq) != remove_rear(&dq)) {
            return 0;  // Nu este palindrom
        }
    }
    
    return 1;  // Este palindrom
}
```

#### Sliding Window Maximum

```java
public static void sliding_window_maximum(int[] arr, int n, int k, int[] rezultat) {
    struct Deque dq;
    init_deque(&dq);
    
    // Procesează primele k elemente
    for (int i = 0; i < k; i++) {
        // Elimină elementele mai mici
        while (dq.rear != null && arr[dq.rear.data] <= arr[i]) {
            remove_rear(&dq);
        }
        add_rear(&dq, i);
    }
    
    rezultat[0] = arr[dq.front.data];
    
    // Procesează restul
    for (int i = k; i < n; i++) {
        // Elimină elementele care ies din fereastră
        while (dq.front != null && dq.front.data <= i - k) {
            remove_front(&dq);
        }
        
        // Elimină elementele mai mici
        while (dq.rear != null && arr[dq.rear.data] <= arr[i]) {
            remove_rear(&dq);
        }
        
        add_rear(&dq, i);
        rezultat[i - k + 1] = arr[dq.front.data];
    }
}
```

## 🎯 Concepte Cheie

1. **Doubly linked list**: Necesar pentru acces la ambele capete
2. **Front & Rear**: Două capete pentru operații
3. **O(1) operații**: Toate operațiile sunt constante
4. **Versatilitate**: Flexibil pentru multe aplicații

## 📝 Exemple Practice

```java
// Verifică dacă deque este gol
public static int is_empty_deque(Deque dq) {
    return dq.front == null;
}

// Găsește elementul de la front
public static int get_front(Deque dq) {
    if (dq.front == null) {
        return -1;
    }
    return dq.front->data;
}

// Găsește elementul de la rear
public static int get_rear(Deque dq) {
    if (dq.rear == null) {
        return -1;
    }
    return dq.rear->data;
}
```

## 🔗 Legături

- Concepte anterioare: Queue - Implementare cu Linked List (Day 53)
- Concepte următoare: Queue - BFS Introducere (Day 55)

## 💻 Probleme LeetCode

- [Design Circular Deque](https://leetcode.com/problems/design-circular-deque/)
- [Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/)
