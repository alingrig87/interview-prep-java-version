# Day 130 - Heap: Probleme Complexe

## 📚 Teorie

### Probleme Complexe cu Heap

Acum că ai învățat toate conceptele fundamentale, putem rezolva probleme complexe.

### Analogie din Viața Reală

Imaginează-ți că ești un **expert** care rezolvă probleme complexe:
- Combină multiple concepte
- Optimizează soluțiile
- Gestionează cazuri speciale
- Rezultatul: soluții elegante

### 1. Find Median from Data Stream

Găsește medianul dintr-un stream continuu de numere.

```java
class MedianFinder {
    MaxHeap max_heap;  // Prima jumătate (mai mică)
    MinHeap min_heap;  // A doua jumătate (mai mare)
};

public static void add_num_median(MedianFinder finder, int num) {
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

double find_median_median(MedianFinder finder) {
    if (finder.max_heap->size == finder.min_heap->size) {
        return (finder.max_heap->array[0] + finder.min_heap->array[0]) / 2.0;
    } else if (finder.max_heap->size > finder.min_heap->size) {
        return finder.max_heap->array[0];
    } else {
        return finder.min_heap->array[0];
    }
}
```

### 2. Sliding Window Maximum

Găsește maximul pentru fiecare fereastră glisantă.

```java
int* max_sliding_window(int* array, int n, int k, int* returnSize) {
    *returnSize = n - k + 1;
    int* result = (int*)new Node() * sizeof(int));
    
    // Folosește deque pentru eficiență (sau max heap)
    MaxHeap heap = creare_max_heap(k);
    
    for (int i = 0; i < k; i++) {
        insert_max_heap(heap, array[i]);
    }
    
    result[0] = heap.array[0];
    
    for (int i = k; i < n; i++) {
        // Elimină elementul care iese din fereastră
        // Adaugă elementul nou
        // Găsește maximul
    }
    
    return result;
}
```

### 3. Kth Largest in Stream

Găsește al K-lea cel mai mare element dintr-un stream.

```java
class KthLargest {
    MinHeap heap;
    int k;
};

public static void add_kth_largest(KthLargest obj, int val) {
    if (obj.heap->size < obj.k) {
        insert_min_heap(obj.heap, val);
    } else if (val > obj.heap->array[0]) {
        extract_min(obj.heap);
        insert_min_heap(obj.heap, val);
    }
}

public static int get_kth_largest(KthLargest obj) {
    return obj.heap->array[0];
}
```

### Complexitate

- **Find Median**: O(log n) pentru add, O(1) pentru find
- **Sliding Window**: O(n log k)
- **Kth Largest**: O(log k) pentru add, O(1) pentru get

### Exemple din Viața Reală

1. **Find median**: Găsește medianul din stream
2. **Sliding window**: Analiză ferestre glisante
3. **Kth largest**: Găsește al K-lea element

## 🎯 Concepte Cheie

1. **Two heaps**: Pentru median
2. **Sliding window**: Pentru ferestre glisante
3. **Stream processing**: Pentru stream-uri
4. **Eficient**: O(log n) sau O(log k)

## 📝 Exemple Practice

```java
// Design Twitter Feed (simplificat)
class Twitter {
    MaxHeap feed_heap;
    // Alte structuri pentru utilizatori, tweet-uri, etc.
};
```

## 🔗 Legături

- Concepte anterioare: Heap - Top K Frequent (Day 129)
- Concepte următoare: Trie - Introducere Structură (Day 131)

## 💻 Probleme LeetCode

- [Find Median from Data Stream](https://leetcode.com/problems/find-median-from-data-stream/)
- [Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/)
- [Kth Largest Element in a Stream](https://leetcode.com/problems/kth-largest-element-in-a-stream/)
