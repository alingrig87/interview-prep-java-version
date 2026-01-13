# Day 51 - Queue: Introducere Concept FIFO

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


### Ce este o Queue?

O **Queue** (coadă) este o structură de date liniară care urmează principiul **FIFO** (First In, First Out) - primul element introdus este primul eliminat.

### Analogie din Viața Reală

Imaginează-ți o **coadă la magazin**:
- Primul client care vine este primul servit
- Noii clienți se alătură la sfârșitul cozii
- Clienții sunt serviți de la începutul cozii
- Rezultatul: servire corectă în ordinea sosirii

### Operații Principale

1. **Enqueue**: Adaugă un element la sfârșitul cozii (rear)
2. **Dequeue**: Elimină și returnează elementul de la începutul cozii (front)
3. **Front/Peek**: Returnează elementul de la început fără să-l elimine
4. **isEmpty**: Verifică dacă coada este goală
5. **Size**: Returnează numărul de elemente

### Caracteristici

- **FIFO**: First In, First Out
- **Două capete**: Front (ieșire) și Rear (intrare)
- **Operații O(1)**: Enqueue și dequeue sunt constante
- **Dimensiune**: Poate fi fixă sau dinamică

### Exemple din Viața Reală

1. **Coadă la magazin**: Primul venit, primul servit
2. **Print queue**: Documentele sunt printate în ordinea trimiterii
3. **Task queue**: Task-urile sunt procesate în ordinea adăugării
4. **BFS**: Parcurgere în lățime folosește queue
5. **Message queue**: Mesajele sunt procesate în ordine

### Avantaje

- ✅ Operații rapide O(1)
- ✅ Simplu de implementat
- ✅ Natural pentru procesare în ordine
- ✅ Eficient pentru BFS

### Dezavantaje

- ❌ Acces limitat (doar front și rear)
- ❌ Nu poți accesa elemente din mijloc
- ❌ Dimensiune limitată (dacă e fixă)

### Când să Folosești Queue

✅ **Folosește când**:
- Ai nevoie de FIFO
- Procesare în ordine
- BFS
- Task scheduling
- Message processing

## 🎯 Concepte Cheie

1. **FIFO**: Primul introdus, primul eliminat
2. **Front & Rear**: Două capete pentru operații
3. **Enqueue/Dequeue**: Operații principale
4. **O(1)**: Operațiile sunt constante

## 📝 Exemple Practice

```java
// Exemplu simplu de utilizare
// Enqueue: Adaugă element la sfârșit
// Dequeue: Elimină element de la început
// Front: Vezi elementul de la început
```

## 🔗 Legături

- Concepte anterioare: Stack - Probleme Complexe (Day 50)
- Concepte următoare: Queue - Implementare cu Array Circular (Day 52)

## 💻 Probleme LeetCode

- [Implement Queue using Stacks](https://leetcode.com/problems/implement-queue-using-stacks/)
- [Design Circular Queue](https://leetcode.com/problems/design-circular-queue/)
