import java.util.ArrayList;
import java.util.Arrays;

# Day 60 - Recapitulare Stack și Queue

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


### Recapitulare Completă

Recapitulare a tuturor conceptelor învățate despre Stack și Queue.

### Stack - Rezumat

#### Concepte Cheie
- **LIFO**: Last In, First Out
- **Operații**: Push, Pop, Peek, isEmpty
- **Implementări**: Array, Linked List
- **Aplicații**: Paranteze, expresii, backtracking

#### Probleme Rezolvate
1. Validare paranteze
2. Evaluare expresii (infix, postfix, prefix)
3. Next Greater Element
4. Monotonic Stack
5. Largest Rectangle in Histogram
6. Trapping Rain Water

#### Complexități
- **Push/Pop/Peek**: O(1)
- **Spațiu**: O(n) pentru array, O(n) pentru linked list

### Queue - Rezumat

#### Concepte Cheie
- **FIFO**: First In, First Out
- **Operații**: Enqueue, Dequeue, Front, Rear, isEmpty
- **Implementări**: Array Circular, Linked List
- **Aplicații**: BFS, sliding window, task scheduling

#### Probleme Rezolvate
1. BFS traversal
2. Level order traversal
3. Sliding window maximum/minimum
4. Shortest path problems
5. Word ladder
6. Rotting oranges

#### Complexități
- **Enqueue/Dequeue**: O(1)
- **Spațiu**: O(n) pentru ambele implementări

### Comparație Stack vs Queue

| Caracteristică | Stack | Queue |
|---------------|-------|-------|
| **Ordine** | LIFO | FIFO |
| **Operații** | Push, Pop | Enqueue, Dequeue |
| **Aplicații** | Paranteze, expresii | BFS, scheduling |
| **Implementare** | Array/LL | Array Circular/LL |
| **Complexitate** | O(1) | O(1) |

### Deque - Rezumat

#### Concepte Cheie
- **Double-ended**: Operații de la ambele capete
- **Implementare**: Doubly Linked List
- **Aplicații**: Sliding window, palindrome, undo/redo

### Probleme Mixte

#### 1. Implement Queue using Stacks

```java
typedef struct {
    int[] stack1;
    int top1;
    int[] stack2;
    int top2;
} MyQueue;

public static void myQueuePush(MyQueue* obj, int x) {
    obj.top1++;
    obj.stack1[obj.top1] = x;
}

public static int myQueuePop(MyQueue* obj) {
    if (obj.top2 < 0) {
        // Transferă din stack1 în stack2
        while (obj.top1 >= 0) {
            obj.top2++;
            obj.stack2[obj.top2] = obj.stack1[obj.top1];
            obj.top1--;
        }
    }
    
    int val = obj.stack2[obj.top2];
    obj.top2--;
    return val;
}
```

#### 2. Implement Stack using Queues

```java
typedef struct {
    int[] queue1;
    int front1, rear1;
    int[] queue2;
    int front2, rear2;
} MyStack;

public static void myStackPush(MyStack* obj, int x) {
    obj.rear1++;
    obj.queue1[obj.rear1] = x;
}

public static int myStackPop(MyStack* obj) {
    // Transferă toate elementele în queue2, păstrând ultimul
    while (obj.front1 < obj.rear1) {
        obj.rear2++;
        obj.queue2[obj.rear2] = obj.queue1[obj.front1];
        obj.front1++;
    }
    
    int val = obj.queue1[obj.front1];
    obj.front1 = 0;
    obj.rear1 = -1;
    
    // Schimbă queue-urile
    int* temp_q = obj.queue1;
    obj.queue1 = obj.queue2;
    obj.queue2 = temp_q;
    
    int temp_f = obj.front1;
    obj.front1 = obj.front2;
    obj.front2 = temp_f;
    
    int temp_r = obj.rear1;
    obj.rear1 = obj.rear2;
    obj.rear2 = temp_r;
    
    return val;
}
```

### Strategii Generale

#### Când să Folosești Stack
- ✅ Paranteze și expresii
- ✅ Next/Previous Greater/Smaller
- ✅ Monotonic problems
- ✅ Backtracking
- ✅ Reverse operations

#### Când să Folosești Queue
- ✅ BFS traversal
- ✅ Level order
- ✅ Sliding window
- ✅ Task scheduling
- ✅ FIFO processing

#### Când să Folosești Deque
- ✅ Sliding window optimizat
- ✅ Palindrome checking
- ✅ Operations de la ambele capete

### Exemple din Viața Reală

1. **Stack**: Undo/Redo, call stack, paranteze
2. **Queue**: Print queue, task queue, BFS
3. **Deque**: Browser history, sliding window

### Best Practices

1. **Alege implementarea corectă**: Array pentru dimensiune fixă, LL pentru dinamică
2. **Gestionează memoria**: Free când nu mai ai nevoie
3. **Verifică overflow/underflow**: Întotdeauna verifică limitele
4. **Optimizează**: Folosește deque pentru sliding window

## 🎯 Concepte Cheie

1. **Stack LIFO**: Ultimul introdus, primul eliminat
2. **Queue FIFO**: Primul introdus, primul eliminat
3. **Deque**: Flexibilitate la ambele capete
4. **O(1) operații**: Toate operațiile de bază sunt constante

## 📝 Exemple Practice

```java
// Verifică dacă o secvență de push/pop este validă
public static int validare_secventa_push_pop(int[] push, int[] pop, int n) {
    int[] stack;
    int top = -1;
    int push_index = 0;
    
    for (int i = 0; i < n; i++) {
        // Adaugă elemente până găsești pop[i]
        while (push_index < n && (top < 0 || stack[top] != pop[i])) {
            top++;
            stack[top] = push[push_index];
            push_index++;
        }
        
        // Verifică dacă poți pop
        if (top >= 0 && stack[top] == pop[i]) {
            top--;
        } else {
            return 0;  // Invalid
        }
    }
    
    return 1;  // Valid
}
```

## 🔗 Legături

- Concepte anterioare: Queue - Probleme Complexe (Day 59)
- Concepte următoare: Hash Table - Introducere Concept Hash (Day 61)

## 💻 Probleme LeetCode

- [Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/)
- [Implement Stack using Queues](https://leetcode.com/problems/implement-stack-using-queues/)
- [Design Circular Queue](https://leetcode.com/problems/design-circular-queue/)
