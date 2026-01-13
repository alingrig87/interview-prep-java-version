# Day 124 - Heap: Heapify și Operații

## 📚 Teorie

### Heapify și Operații Avansate

Învață operații avansate pe heap: heapify, update, delete.

### Analogie din Viața Reală

Imaginează-ți că **gestionezi o listă de priorități**:
- Poți actualiza priorități
- Poți șterge elemente
- Structura se ajustează automat
- Rezultatul: gestionare eficientă

### Heapify (Build Heap)

```java
public static void heapify_max(int* array, int n, int index) {
    int largest = index;
    int left = 2 * index + 1;
    int right = 2 * index + 2;
    
    if (left < n && array[left] > array[largest]) {
        largest = left;
    }
    
    if (right < n && array[right] > array[largest]) {
        largest = right;
    }
    
    if (largest != index) {
        int temp = array[index];
        array[index] = array[largest];
        array[largest] = temp;
        
        heapify_max(array, n, largest);
    }
}

public static void build_heap_max(int* array, int n) {
    // Heapify de la ultimul nod intern
    for (int i = (n - 2) / 2; i >= 0; i--) {
        heapify_max(array, n, i);
    }
}
```

### Update Value

```java
public static void update_value_max_heap(MaxHeap heap, int index, int new_value) {
    if (index < 0 || index >= heap.size) {
        System.out.println("Index invalid!\n");
        return;
    }
    
    int old_value = heap.array[index];
    heap.array[index] = new_value;
    
    if (new_value > old_value) {
        heapify_up_max(heap, index);
    } else {
        heapify_down_max(heap, index);
    }
}
```

### Delete Element

```java
public static void delete_element_max_heap(MaxHeap heap, int index) {
    if (index < 0 || index >= heap.size) {
        System.out.println("Index invalid!\n");
        return;
    }
    
    // Schimbă cu ultimul element
    heap.array[index] = heap.array[heap.size - 1];
    heap.size--;
    
    // Heapify down
    heapify_down_max(heap, index);
}
```

### Decrease Key (Min Heap)

```java
public static void decrease_key_min_heap(MinHeap heap, int index, int new_value) {
    if (index < 0 || index >= heap.size) {
        System.out.println("Index invalid!\n");
        return;
    }
    
    if (new_value > heap.array[index]) {
        System.out.println("New value trebuie să fie mai mic!\n");
        return;
    }
    
    heap.array[index] = new_value;
    heapify_up_min(heap, index);
}
```

### Complexitate

- **Heapify**: O(log n)
- **Build Heap**: O(n)
- **Update**: O(log n)
- **Delete**: O(log n)

### Exemple din Viața Reală

1. **Update priorități**: Actualizează priorități
2. **Delete task**: Șterge task-uri
3. **Build heap**: Construiește heap rapid

## 🎯 Concepte Cheie

1. **Heapify**: Ajustează structura
2. **Update**: Actualizează valori
3. **Delete**: Șterge elemente
4. **O(log n)**: Operații eficiente

## 📝 Exemple Practice

```java
// Heap Sort folosind heapify
public static void heap_sort(int* array, int n) {
    // Build max heap
    build_heap_max(array, n);
    
    // Extract max și pune la final
    for (int i = n - 1; i > 0; i--) {
        int temp = array[0];
        array[0] = array[i];
        array[i] = temp;
        
        heapify_max(array, i, 0);
    }
}
```

## 🔗 Legături

- Concepte anterioare: Heap - Min Heap Implementare (Day 123)
- Concepte următoare: Heap - Probleme de Bază (Day 125)

## 💻 Probleme LeetCode

- [Heap Operations](https://leetcode.com/tag/heap-priority-queue/)
