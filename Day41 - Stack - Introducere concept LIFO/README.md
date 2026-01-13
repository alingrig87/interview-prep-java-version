# Day 41 - Stack: Introducere Concept LIFO

## 📚 Teorie

### Ce este un Stack?

Un **Stack** (stivă) este o structură de date liniară care urmează principiul **LIFO** (Last In, First Out) - ultimul element introdus este primul eliminat.

### Analogie din Viața Reală

Imaginează-ți o **stivă de farfurii**:
- Pui farfuriile una peste alta
- Ultima farfurie pusă este prima pe care o iei
- Nu poți lua o farfurie din mijloc fără să muți cele de deasupra
- Rezultatul: acces doar la elementul de sus

### Operații Principale

1. **Push**: Adaugă un element în vârful stivei
2. **Pop**: Elimină și returnează elementul din vârful stivei
3. **Peek/Top**: Returnează elementul din vârful stivei fără să-l elimine
4. **isEmpty**: Verifică dacă stiva este goală
5. **Size**: Returnează numărul de elemente

### Caracteristici

- **LIFO**: Last In, First Out
- **Acces limitat**: Doar la elementul de sus
- **Operații O(1)**: Push, pop, peek sunt constante
- **Dimensiune**: Poate fi fixă sau dinamică

### Exemple din Viața Reală

1. **Stivă de farfurii**: Ultima pusă, prima luată
2. **Undo/Redo**: Ultima acțiune este prima anulată
3. **Call stack**: Funcțiile sunt apelate și returnate în ordine LIFO
4. **Paranteze**: Validarea parantezelor folosește stack
5. **Browser history**: Butonul "Back" folosește un stack

### Avantaje

- ✅ Operații rapide O(1)
- ✅ Simplu de implementat
- ✅ Eficient pentru multe probleme
- ✅ Natural pentru backtracking

### Dezavantaje

- ❌ Acces limitat (doar top)
- ❌ Nu poți accesa elemente din mijloc
- ❌ Dimensiune limitată (dacă e fixă)

### Când să Folosești Stack

✅ **Folosește când**:
- Ai nevoie de LIFO
- Validare paranteze
- Evaluare expresii
- Backtracking
- Undo/Redo

## 🎯 Concepte Cheie

1. **LIFO**: Ultimul introdus, primul eliminat
2. **Top**: Elementul accesibil
3. **Push/Pop**: Operații principale
4. **O(1)**: Operațiile sunt constante

## 📝 Exemple Practice

### Implementare de la Zero

```java
// Folosind implementarea noastră de la zero
Stack stack = new Stack();

// Push - adaugă elemente
stack.push(10);
stack.push(20);
stack.push(30);

// Peek - vezi elementul din vârf
System.out.println("Top: " + stack.peek());  // 30

// Pop - elimină element
int element = stack.pop();  // 30
System.out.println("Popped: " + element);

// Verificări
System.out.println("Is empty? " + stack.isEmpty());  // false
System.out.println("Size: " + stack.size());  // 2
```

### Cu Java Collections Framework

Java oferă `java.util.Stack` care extinde `Vector`:

```java
import java.util.Stack;

Stack<Integer> stack = new Stack<>();

// Push
stack.push(10);
stack.push(20);
stack.push(30);

// Peek
System.out.println("Top: " + stack.peek());  // 30

// Pop
int element = stack.pop();  // 30

// Verificări
System.out.println("Is empty? " + stack.isEmpty());  // false
System.out.println("Size: " + stack.size());  // 2

// Search - returnează poziția (1-based) sau -1 dacă nu există
int pos = stack.search(10);  // 2 (al doilea element de sus)
```

### Comparație: Implementare de la Zero vs java.util.Stack

| Aspect | Implementare de la Zero | java.util.Stack |
|--------|-------------------------|-----------------|
| **Tip** | Array-based | Extinde Vector (sincronizat) |
| **Performanță** | Optimizat pentru nevoile tale | Mai lent (sincronizat) |
| **Control** | Control complet | API standardizat |
| **Recomandare** | Pentru învățare | Pentru producție, preferă ArrayDeque |

**Notă**: `java.util.Stack` este considerat legacy. Pentru producție, se recomandă `ArrayDeque`:

```java
import java.util.ArrayDeque;

ArrayDeque<Integer> stack = new ArrayDeque<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```

### Complexitate Temporală

| Operație | Complexitate |
|----------|--------------|
| `push()` | O(1) |
| `pop()` | O(1) |
| `peek()` | O(1) |
| `isEmpty()` | O(1) |
| `size()` | O(1) |

## 🔗 Legături

- Concepte anterioare: Linked List - Probleme Complexe (Day 40)
- Concepte următoare: Stack - Implementare cu Array (Day 42)

## 💻 Probleme LeetCode

- [Valid Parentheses](https://leetcode.com/problems/valid-parentheses/)
- [Min Stack](https://leetcode.com/problems/min-stack/)
- [Implement Stack using Queues](https://leetcode.com/problems/implement-stack-using-queues/)
