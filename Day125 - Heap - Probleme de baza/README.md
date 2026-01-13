# Day 125 - Heap: Probleme de Bază

## 📚 Teorie

### Probleme de Bază cu Heap

Rezolvă probleme fundamentale folosind heap-uri.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi probleme practice**:
- Aplici conceptele învățate
- Rezolvi probleme reale
- Optimizezi soluțiile
- Rezultatul: înțelegere profundă

### 1. Find Median

Găsește medianul dintr-un stream de numere.

```java
class MedianFinder {
    MaxHeap max_heap;  // Prima jumătate (mai mică)
    MinHeap min_heap;  // A doua jumătate (mai mare)
};

public static void add_num(MedianFinder finder, int num) {
    if (finder.max_heap->size == 0 || num <= finder.max_heap->array[0]) {
        insert_max_heap(finder.max_heap, num);
    } else {
        insert_min_heap(finder.min_heap, num);
    }
    
    // Balancează heap-urile
    if (finder.max_heap->size > finder.min_heap->size + 1) {
        int val = extract_max(finder.max_heap);
        insert_min_heap(finder.min_heap, val);
    } else if (finder.min_heap->size > finder.max_heap->size + 1) {
        int val = extract_min(finder.min_heap);
        insert_max_heap(finder.max_heap, val);
    }
}

double find_median(MedianFinder finder) {
    if (finder.max_heap->size == finder.min_heap->size) {
        return (finder.max_heap->array[0] + finder.min_heap->array[0]) / 2.0;
    } else if (finder.max_heap->size > finder.min_heap->size) {
        return finder.max_heap->array[0];
    } else {
        return finder.min_heap->array[0];
    }
}
```

### 2. Merge Two Heaps

Combină două heap-uri.

```java
MaxHeap merge_max_heaps(MaxHeap heap1, MaxHeap heap2) {
    int new_size = heap1.size + heap2.size;
    MaxHeap merged = creare_max_heap(new_size);
    
    // Adaugă toate elementele
    for (int i = 0; i < heap1.size; i++) {
        merged.array[i] = heap1.array[i];
    }
    for (int i = 0; i < heap2.size; i++) {
        merged.array[heap1.size + i] = heap2.array[i];
    }
    
    merged.size = new_size;
    
    // Build heap
    build_max_heap(merged, merged.array, new_size);
    
    return merged;
}
```

### 3. Heap to Sorted Array

Convertește heap-ul într-un array sortat.

```java
public static void heap_to_sorted_array(MaxHeap heap, int* result) {
    MaxHeap temp = creare_max_heap(heap.size);
    for (int i = 0; i < heap.size; i++) {
        temp.array[i] = heap.array[i];
    }
    temp.size = heap.size;
    
    int index = 0;
    while (temp.size > 0) {
        result[index++] = extract_max(temp);
    }
}
```

### Complexitate

- **Find Median**: O(log n) pentru add, O(1) pentru find
- **Merge Heaps**: O(n)
- **Heap to Sorted**: O(n log n)

### Exemple din Viața Reală

1. **Find median**: Găsește medianul din stream
2. **Merge heaps**: Combină heap-uri
3. **Sort**: Sortează folosind heap

## 🎯 Concepte Cheie

1. **Two heaps**: Pentru median
2. **Merge**: Combină heap-uri
3. **Sort**: Heap sort
4. **O(log n)**: Operații eficiente

## 📝 Exemple Practice

```java
// Verifică dacă un array este heap valid
public static int este_heap_valid(int* array, int n, int is_max_heap) {
    for (int i = 0; i < n; i++) {
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        
        if (is_max_heap) {
            if (left < n && array[i] < array[left]) return 0;
            if (right < n && array[i] < array[right]) return 0;
        } else {
            if (left < n && array[i] > array[left]) return 0;
            if (right < n && array[i] > array[right]) return 0;
        }
    }
    return 1;
}
```

## 🔗 Legături

- Concepte anterioare: Heap - Heapify și Operații (Day 124)
- Concepte următoare: Heap - K Largest Elements (Day 126)

## 💻 Probleme LeetCode

- [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/)
