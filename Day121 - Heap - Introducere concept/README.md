# Day 121 - Heap: Introducere Concept

## 📚 Teorie

### Ce este un Heap?

Un **Heap** este un binary tree complet care respectă proprietatea heap: pentru Max Heap, fiecare nod este ≥ copiii săi; pentru Min Heap, fiecare nod este ≤ copiii săi.

### Analogie din Viața Reală

Imaginează-ți o **piramidă de priorități**:
- Elementul de sus este cel mai important
- Poți adăuga și elimina rapid
- Structura se ajustează automat
- Rezultatul: structură eficientă pentru priorități

### Tipuri de Heap

1. **Max Heap**: Root-ul este maximul
2. **Min Heap**: Root-ul este minimul

### Proprietăți

- **Complete Binary Tree**: Toate nivelele pline, exceptând poate ultimul
- **Heap Property**: Fiecare nod respectă proprietatea heap
- **Array Representation**: Poate fi reprezentat ca array

### Reprezentare Array

Pentru un nod la index `i`:
- **Parent**: `(i - 1) / 2`
- **Left child**: `2 * i + 1`
- **Right child**: `2 * i + 2`

### Avantaje

- ✅ O(1) pentru root (max/min)
- ✅ O(log n) pentru insert și extract
- ✅ O(n) pentru build heap
- ✅ Eficient pentru priority queue

### Dezavantaje

- ❌ Nu permite căutare arbitrară eficientă
- ❌ Nu este sortat complet
- ❌ Doar root-ul este garantat min/max

### Exemple din Viața Reală

1. **Priority queue**: Task-uri cu priorități
2. **Scheduling**: Planificare task-uri
3. **Top K**: Găsește top K elemente
4. **Heap sort**: Sortare eficientă

## 🎯 Concepte Cheie

1. **Complete binary tree**: Structură completă
2. **Heap property**: Proprietatea de heap
3. **Array representation**: Reprezentare eficientă
4. **O(log n)**: Insert și extract

## 📝 Exemple Practice

```java
// Structură de bază pentru heap
class Heap {
    int* array;
    int size;
    int capacity;
    int is_max_heap;  // 1 pentru max heap, 0 pentru min heap
};
```

## 🔗 Legături

- Concepte anterioare: Recapitulare Graph (Day 120)
- Concepte următoare: Heap - Max Heap Implementare (Day 122)

## 💻 Probleme LeetCode

- [Heap Tag](https://leetcode.com/tag/heap-priority-queue/)
