import java.util.ArrayList;
import java.util.Arrays;

# Day 43 - Stack: Implementare cu Linked List

## 📚 Teorie

### Java Collections Framework - Stack

Java oferă `java.util.Stack` care extinde `Vector`:

```java
import java.util.Stack;

Stack<Integer> stack = new Stack<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```

**Notă**: `java.util.Stack` este considerat legacy. Pentru producție, se recomandă `ArrayDeque`:

```java
import java.util.ArrayDeque;

ArrayDeque<Integer> stack = new ArrayDeque<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```


### Implementare Stack cu Linked List

Implementează un stack folosind linked list pentru stocare dinamică.

### Analogie din Viața Reală

Imaginează-ți un **lanț de legături**:
- Fiecare legătură știe următoarea
- Ultima legătură adăugată este prima pe care o iei
- Poți adăuga câte legături vrei (fără limită)
- Rezultatul: stivă flexibilă și dinamică

### Structură

```java
class StackNode {
    int data;
    StackNode next;
};

class Stack {
    StackNode top;  // Pointer către elementul de sus
};
```

### Inițializare

```java
public static void init_stack(Stack s) {
    s.top = null;  // null indică stivă goală
}
```

### Push (Adaugă Element)

```java
public static void push(Stack s, int data) {
    // Creează nod nou
    StackNode nod_nou = (StackNode)new Node());
    nod_nou.data = data;
    nod_nou.next = s.top;  // Legătură la vechiul top
    
    // Actualizează top
    s.top = nod_nou;
}
```

### Pop (Elimină Element)

```java
public static int pop(Stack s) {
    // Verifică dacă stiva este goală
    if (s.top == null) {
        System.out.println("Stiva este goală!\n");
        return -1;  // Eroare
    }
    
    // Salvează datele
    int data = s.top->data;
    
    // Elimină nodul
    StackNode temp = s.top;
    s.top = s.top->next;
    // Garbage collector eliberează automat;
    
    return data;
}
```

### Peek (Vezi Elementul de Sus)

```java
public static int peek(Stack s) {
    if (s.top == null) {
        System.out.println("Stiva este goală!\n");
        return -1;
    }
    
    return s.top->data;
}
```

### isEmpty (Verifică dacă este Goală)

```java
public static int is_empty(Stack s) {
    return s.top == null;
}
```

### Size (Numără Elementele)

```java
public static int size(Stack s) {
    int count = 0;
    StackNode current = s.top;
    
    while (current != null) {
        count++;
        current = current.next;
    }
    
    return count;
}
```

### Complexitate

- **Push**: O(1)
- **Pop**: O(1)
- **Peek**: O(1)
- **isEmpty**: O(1)
- **Size**: O(n) - trebuie să parcurgi lista
- **Spațiu**: O(n) - un nod per element

### Avantaje

- ✅ Dimensiune dinamică (fără limită)
- ✅ Nu rămâne cu spațiu nefolosit
- ✅ Operații rapide O(1)
- ✅ Flexibil

### Dezavantaje

- ❌ Memorie suplimentară pentru pointeri
- ❌ Nu este cache-friendly
- ❌ Size este O(n)

### Comparație cu Array

| Caracteristică | Array | Linked List |
|---------------|-------|-------------|
| **Dimensiune** | Fixă | Dinamică |
| **Push** | O(1) | O(1) |
| **Pop** | O(1) | O(1) |
| **Size** | O(1) | O(n) |
| **Memorie** | Contiguă | Non-contiguă |
| **Cache** | Friendly | Not friendly |

### Variante

#### Stack cu Tail Pointer (pentru Size O(1))

```java
class StackOptimized {
    StackNode top;
    StackNode tail;
    int size;
};

public static void push_optimized(StackOptimized s, int data) {
    StackNode nod_nou = (StackNode)new Node());
    nod_nou.data = data;
    nod_nou.next = s.top;
    
    if (s.top == null) {
        s.tail = nod_nou;
    }
    
    s.top = nod_nou;
    s.size++;
}
```

## 🎯 Concepte Cheie

1. **Top pointer**: Menține pointer către elementul de sus
2. **null pentru goală**: Convenție pentru stivă goală
3. **Alocare dinamică**: Malloc pentru fiecare nod
4. **Free memorie**: Nu uita să eliberezi memoria

## 📝 Exemple Practice

```java
// Șterge toate elementele
public static void clear_stack(Stack s) {
    while (!is_empty(s)) {
        pop(s);
    }
}

// Copiază o stivă
Stack copy_stack(Stack original) {
    Stack copy = (Stack)new Node());
    init_stack(copy);
    
    // Creează un stack temporar pentru inversare
    Stack temp = (Stack)new Node());
    init_stack(temp);
    
    // Copiază în temp (va fi invers)
    StackNode current = original.top;
    while (current != null) {
        push(temp, current.data);
        current = current.next;
    }
    
    // Copiază din temp în copy (corectează ordinea)
    while (!is_empty(temp)) {
        push(copy, pop(temp));
    }
    
    // Garbage collector eliberează automat;
    return copy;
}
```

## 🔗 Legături

- Concepte anterioare: Stack - Implementare cu Array (Day 42)
- Concepte următoare: Stack - Validare Paranteze (Day 44)

## 💻 Probleme LeetCode

- [Implement Stack using Linked List](https://leetcode.com/problems/implement-stack-using-queues/)
- [Next Greater Node In Linked List](https://leetcode.com/problems/next-greater-node-in-linked-list/)
