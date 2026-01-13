import java.util.ArrayList;
import java.util.Arrays;

# Day 128 - Heap: Merge K Sorted Arrays

## 📚 Teorie

### Merge K Sorted Arrays

Combină K array-uri sortate într-un singur array sortat folosind heap.

### Analogie din Viața Reală

Imaginează-ți că **combină K liste sortate**:
- Ai K liste de numere sortate
- Vrei să le combini într-o singură listă sortată
- Folosești heap pentru a alege mereu minimul
- Rezultatul: listă sortată eficient

### Algoritm cu Min Heap

```java
typedef struct {
    int value;
    int array_index;
    int element_index;
} HeapNode;

public static int compare_heap_nodes(const void* a, const void* b) {
    HeapNode* node_a = (HeapNode*)a;
    HeapNode* node_b = (HeapNode*)b;
    return node_a.value - node_b.value;
}

int* merge_k_sorted_arrays(int** arrays, int k, int* sizes, int* returnSize) {
    int total_size = 0;
    for (int i = 0; i < k; i++) {
        total_size += sizes[i];
    }
    
    int* result = (int*)new Node());
    *returnSize = total_size;
    
    // Min heap pentru a ține primul element din fiecare array
    HeapNode* heap = (HeapNode*)new Node());
    int heap_size = 0;
    
    // Adaugă primul element din fiecare array
    for (int i = 0; i < k; i++) {
        if (sizes[i] > 0) {
            heap[heap_size].value = arrays[i][0];
            heap[heap_size].array_index = i;
            heap[heap_size].element_index = 0;
            heap_size++;
        }
    }
    
    // Build min heap
    for (int i = (heap_size - 2) / 2; i >= 0; i--) {
        heapify_down_min_heap_nodes(heap, heap_size, i);
    }
    
    int result_index = 0;
    while (heap_size > 0) {
        // Extrage minimul
        HeapNode min = heap[0];
        result[result_index++] = min.value;
        
        // Dacă mai sunt elemente în array-ul respectiv, adaugă următorul
        if (min.element_index + 1 < sizes[min.array_index]) {
            heap[0].value = arrays[min.array_index][min.element_index + 1];
            heap[0].element_index = min.element_index + 1;
            heapify_down_min_heap_nodes(heap, heap_size, 0);
        } else {
            // Elimină array-ul din heap
            heap[0] = heap[heap_size - 1];
            heap_size--;
            if (heap_size > 0) {
                heapify_down_min_heap_nodes(heap, heap_size, 0);
            }
        }
    }
    
    // Garbage collector eliberează automat;
    return result;
}
```

### Complexitate

- **Timp**: O(n log k) unde n = total elements, k = număr array-uri
- **Spațiu**: O(k) pentru heap

### Exemple din Viața Reală

1. **Merge liste**: Combină liste sortate
2. **Merge streams**: Combină stream-uri sortate
3. **External sort**: Sortare externă

## 🎯 Concepte Cheie

1. **Min heap**: Ține primul element din fiecare array
2. **Extract min**: Alege mereu minimul
3. **O(n log k)**: Eficient
4. **Merge**: Combină eficient

## 📝 Exemple Practice

```java
// Merge K sorted arrays cu priority queue
int* merge_k_sorted_arrays_pq(int** arrays, int k, int* sizes, int* returnSize) {
    // Similar cu implementarea de mai sus
    // Folosește priority queue pentru eficiență
}
```

## 🔗 Legături

- Concepte anterioare: Heap - K Smallest Elements (Day 127)
- Concepte următoare: Heap - Top K Frequent (Day 129)

## 💻 Probleme LeetCode

- [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/)
- [Merge k Sorted Arrays](https://www.geeksforgeeks.org/merge-k-sorted-arrays/)
