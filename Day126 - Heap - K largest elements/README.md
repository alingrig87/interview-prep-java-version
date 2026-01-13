# Day 126 - Heap: K Largest Elements

## 📚 Teorie

### Găsire K Largest Elements

Găsește cele K elemente cele mai mari dintr-un array folosind heap.

### Analogie din Viața Reală

Imaginează-ți că **găsești top K produse**:
- Vrei cele mai bune K produse
- Folosești un heap pentru a ține doar top K
- Rezultatul: top K elemente eficient

### Algoritm cu Min Heap

```java
int* k_largest_elements(int* array, int n, int k, int* returnSize) {
    MinHeap heap = creare_min_heap(k);
    
    for (int i = 0; i < n; i++) {
        if (heap.size < k) {
            insert_min_heap(heap, array[i]);
        } else if (array[i] > heap.array[0]) {
            extract_min(heap);
            insert_min_heap(heap, array[i]);
        }
    }
    
    int* result = (int*)new Node());
    *returnSize = k;
    
    // Extrage elementele (sunt în ordine inversă)
    for (int i = k - 1; i >= 0; i--) {
        result[i] = extract_min(heap);
    }
    
    return result;
}
```

### Algoritm cu Max Heap

```java
int* k_largest_elements_max_heap(int* array, int n, int k, int* returnSize) {
    MaxHeap heap = creare_max_heap(n);
    build_max_heap(heap, array, n);
    
    int* result = (int*)new Node());
    *returnSize = k;
    
    for (int i = 0; i < k; i++) {
        result[i] = extract_max(heap);
    }
    
    return result;
}
```

### Complexitate

- **Min Heap**: O(n log k) - mai eficient pentru k mic
- **Max Heap**: O(n + k log n) - mai eficient pentru k mare
- **Spațiu**: O(k) pentru min heap, O(n) pentru max heap

### Exemple din Viața Reală

1. **Top K produse**: Găsește cele mai bune K
2. **Top K utilizatori**: Găsește top K utilizatori
3. **Top K rezultate**: Găsește top K rezultate

## 🎯 Concepte Cheie

1. **Min heap**: Pentru k mic
2. **Max heap**: Pentru k mare
3. **O(n log k)**: Eficient pentru k mic
4. **Top K**: Găsește top K elemente

## 📝 Exemple Practice

```java
// Găsește K largest cu index-uri
public static void k_largest_cu_index(int* array, int n, int k, int* result, int* indices) {
    MinHeap heap = creare_min_heap(k);
    
    for (int i = 0; i < n; i++) {
        if (heap.size < k) {
            insert_min_heap(heap, array[i]);
        } else if (array[i] > heap.array[0]) {
            extract_min(heap);
            insert_min_heap(heap, array[i]);
        }
    }
    
    // Extrage și salvează index-uri
    for (int i = 0; i < k; i++) {
        result[i] = extract_min(heap);
        // Găsește index-ul (simplificat)
    }
}
```

## 🔗 Legături

- Concepte anterioare: Heap - Probleme de Bază (Day 125)
- Concepte următoare: Heap - K Smallest Elements (Day 127)

## 💻 Probleme LeetCode

- [Kth Largest Element in an Array](https://leetcode.com/problems/kth-largest-element-in-an-array/)
- [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/)
