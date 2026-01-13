# Day 42 - Stack: Implementare cu Array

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


### Implementare Stack cu Array

Implementează un stack folosind un array pentru stocare.

### Analogie din Viața Reală

Imaginează-ți un **raft cu farfurii**:
- Ai un raft cu un număr fix de locuri
- Pui farfuriile una peste alta
- Ultima pusă este prima luată
- Trebuie să ții evidența câte farfurii ai
- Rezultatul: stivă eficientă cu dimensiune fixă

### Structură - Implementare de la Zero

```java
public class Stack {
    private static final int MAX_SIZE = 100;
    private int[] data;
    private int top;  // Index-ul elementului de sus (-1 pentru stivă goală)
    private int size;
    
    public Stack() {
        this.data = new int[MAX_SIZE];
        this.top = -1;
        this.size = 0;
    }
}
```

**Notă**: Vezi implementarea completă în `Stack.java` din Day 41.

### Push (Adaugă Element) - Implementare de la Zero

```java
public void push(int element) {
    if (isFull()) {
        throw new StackOverflowError("Stack is full!");
    }
    top++;
    data[top] = element;
    size++;
}
```

### Pop (Elimină Element) - Implementare de la Zero

```java
public int pop() {
    if (isEmpty()) {
        throw new RuntimeException("Stack is empty!");
    }
    int element = data[top];
    top--;
    size--;
    return element;
}
```

### Pop (Elimină Element)

```java
public static int pop(Stack s) {
    // Verifică dacă stiva este goală
    if (s.top < 0) {
        System.out.println("Stiva este goală!\n");
        return -1;  // Eroare
    }
    
    // Elimină și returnează elementul
    int data = s.arr[s.top];
    s.top--;
    return data;
}
```

### Peek (Vezi Elementul de Sus)

```java
public static int peek(Stack s) {
    if (s.top < 0) {
        System.out.println("Stiva este goală!\n");
        return -1;
    }
    
    return s.arr[s.top];
}
```

### isEmpty (Verifică dacă este Goală)

```java
public static int is_empty(Stack s) {
    return s.top < 0;
}
```

### isFull (Verifică dacă este Plină)

```java
public static int is_full(Stack s) {
    return s.top >= MAX_SIZE - 1;
}
```

### Size (Numără Elementele)

```java
public static int size(Stack s) {
    return s.top + 1;
}
```

### Complexitate

- **Push**: O(1)
- **Pop**: O(1)
- **Peek**: O(1)
- **isEmpty**: O(1)
- **Spațiu**: O(n) - unde n este dimensiunea maximă

### Avantaje

- ✅ Simplu de implementat
- ✅ Operații foarte rapide
- ✅ Cache-friendly (elementele sunt contigue)
- ✅ Predictibil în memorie

### Dezavantaje

- ❌ Dimensiune fixă
- ❌ Poate rămâne cu spațiu nefolosit
- ❌ Overflow dacă depășește dimensiunea

### Variante

#### Stack Dinamic cu Array

```java
class DynamicStack {
    int* arr;
    int top;
    int capacity;
};

public static void init_dynamic_stack(DynamicStack s, int initial_capacity) {
    s.arr = (int*)new Node());
    s.top = -1;
    s.capacity = initial_capacity;
}

public static int push_dynamic(DynamicStack s, int data) {
    if (s.top >= s.capacity - 1) {
        // Redimensionează
        s.capacity *= 2;
        s.arr = (int*)realloc(s.arr, s.capacity * sizeof(int));
    }
    
    s.top++;
    s.arr[s.top] = data;
    return 1;
}
```

## 🎯 Concepte Cheie

1. **Top index**: Menține index-ul elementului de sus
2. **-1 pentru goală**: Convenție pentru stivă goală
3. **Verificare overflow**: Verifică dacă stiva este plină
4. **Verificare underflow**: Verifică dacă stiva este goală

## 📝 Exemple Practice

```java
// Afișează toate elementele stivei (fără să le elimine)
public static void afisare_stack(Stack s) {
    if (is_empty(s)) {
        System.out.println("Stiva este goală\n");
        return;
    }
    
    System.out.println("Stiva (de sus în jos): ");
    for (int i = s.top; i >= 0; i--) {
        System.out.println("%d " + s.arr[i]);
    }
    System.out.println("\n");
}
```

## 🔗 Legături

- Concepte anterioare: Stack - Introducere Concept LIFO (Day 41)
- Concepte următoare: Stack - Implementare cu Linked List (Day 43)

## 💻 Probleme LeetCode

- [Implement Stack using Array](https://leetcode.com/problems/implement-stack-using-queues/)
- [Design a Stack With Increment Operation](https://leetcode.com/problems/design-a-stack-with-increment-operation/)
