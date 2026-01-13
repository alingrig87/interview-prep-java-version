# Day 127 - Heap: K Smallest Elements

## 📚 Teorie

### Găsire K Smallest Elements

Găsește cele K elemente cele mai mici dintr-un array folosind heap.

### Analogie din Viața Reală

Imaginează-ți că **găsești top K cele mai mici prețuri**:
- Vrei cele mai mici K prețuri
- Folosești un heap pentru a ține doar top K
- Rezultatul: top K elemente eficient

### Algoritm cu Max Heap

```java
int* k_smallest_elements(int* array, int n, int k, int* returnSize) {
    MaxHeap heap = creare_max_heap(k);
    
    for (int i = 0; i < n; i++) {
        if (heap.size < k) {
            insert_max_heap(heap, array[i]);
        } else if (array[i] < heap.array[0]) {
            extract_max(heap);
            insert_max_heap(heap, array[i]);
        }
    }
    
    int* result = (int*)new Node());
    *returnSize = k;
    
    // Extrage elementele (sunt în ordine inversă)
    for (int i = k - 1; i >= 0; i--) {
        result[i] = extract_max(heap);
    }
    
    return result;
}
```

### Algoritm cu Min Heap

```java
int* k_smallest_elements_min_heap(int* array, int n, int k, int* returnSize) {
    MinHeap heap = creare_min_heap(n);
    build_min_heap(heap, array, n);
    
    int* result = (int*)new Node());
    *returnSize = k;
    
    for (int i = 0; i < k; i++) {
        result[i] = extract_min(heap);
    }
    
    return result;
}
```

### Complexitate

- **Max Heap**: O(n log k) - mai eficient pentru k mic
- **Min Heap**: O(n + k log n) - mai eficient pentru k mare
- **Spațiu**: O(k) pentru max heap, O(n) pentru min heap

### Exemple din Viața Reală

1. **Top K prețuri**: Găsește cele mai mici K prețuri
2. **Top K distanțe**: Găsește cele mai mici K distanțe
3. **Top K rezultate**: Găsește top K rezultate

## 🎯 Concepte Cheie

1. **Max heap**: Pentru k mic
2. **Min heap**: Pentru k mare
3. **O(n log k)**: Eficient pentru k mic
4. **Top K**: Găsește top K elemente

## 📝 Exemple Practice

```java
// Găsește K smallest cu index-uri
public static void k_smallest_cu_index(int* array, int n, int k, int* result, int* indices) {
    MaxHeap heap = creare_max_heap(k);
    
    for (int i = 0; i < n; i++) {
        if (heap.size < k) {
            insert_max_heap(heap, array[i]);
        } else if (array[i] < heap.array[0]) {
            extract_max(heap);
            insert_max_heap(heap, array[i]);
        }
    }
    
    // Extrage și salvează index-uri
    for (int i = 0; i < k; i++) {
        result[i] = extract_max(heap);
        // Găsește index-ul (simplificat)
    }
}
```

## 🔗 Legături

- Concepte anterioare: Heap - K Largest Elements (Day 126)
- Concepte următoare: Heap - Merge K Sorted Arrays (Day 128)

## 💻 Probleme LeetCode

- [Kth Smallest Element in a Sorted Matrix](https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/)
- [Find K Pairs with Smallest Sums](https://leetcode.com/problems/find-k-pairs-with-smallest-sums/)
