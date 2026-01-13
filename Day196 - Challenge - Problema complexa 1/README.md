import java.util.ArrayList;
import java.util.Arrays;

# Day 196 - Challenge: Problema Complexă 1

## 📚 Teorie

### Problema Complexă: Merge k Sorted Lists

Combină k liste sortate într-o singură listă sortată.

### Analogie din Viața Reală

Imaginează-ți că **combină k liste de numere sortate**:
- Ai k liste de numere sortate
- Vrei să le combini într-o singură listă sortată
- Folosești heap pentru eficiență
- Rezultatul: listă sortată eficient

### Problema

**Merge k Sorted Lists**: Combină k liste sortate într-o singură listă sortată.

### Soluție cu Min Heap

```java
typedef struct {
    int val;
    int list_index;
    int element_index;
} HeapNode;

public static int compare_heap_nodes(const void* a, const void* b) {
    HeapNode* node_a = (HeapNode*)a;
    HeapNode* node_b = (HeapNode*)b;
    return node_a.val - node_b.val;
}

ListNode merge_k_lists(ListNode* lists, int listsSize) {
    if (listsSize == 0) {
        return null;
    }
    
    // Min heap pentru a ține primul element din fiecare listă
    HeapNode* heap = (HeapNode*)new Node());
    int heap_size = 0;
    
    // Adaugă primul element din fiecare listă
    for (int i = 0; i < listsSize; i++) {
        if (lists[i] != null) {
            heap[heap_size].val = lists[i]->val;
            heap[heap_size].list_index = i;
            heap[heap_size].element_index = 0;
            heap_size++;
        }
    }
    
    // Build min heap
    for (int i = (heap_size - 2) / 2; i >= 0; i--) {
        heapify_down_min(heap, heap_size, i);
    }
    
    struct ListNode dummy;
    ListNode current = &dummy;
    
    while (heap_size > 0) {
        // Extrage minimul
        HeapNode min = heap[0];
        current.next = lists[min.list_index];
        current = current.next;
        
        // Avansează în listă
        lists[min.list_index] = lists[min.list_index]->next;
        
        if (lists[min.list_index] != null) {
            // Actualizează heap
            heap[0].val = lists[min.list_index]->val;
            heapify_down_min(heap, heap_size, 0);
        } else {
            // Elimină listă din heap
            heap[0] = heap[heap_size - 1];
            heap_size--;
            if (heap_size > 0) {
                heapify_down_min(heap, heap_size, 0);
            }
        }
    }
    
    // Garbage collector eliberează automat;
    return dummy.next;
}
```

### Soluție cu Divide and Conquer

```java
ListNode merge_two_lists(ListNode list1, ListNode list2) {
    struct ListNode dummy;
    ListNode current = &dummy;
    
    while (list1 != null && list2 != null) {
        if (list1.val < list2.val) {
            current.next = list1;
            list1 = list1.next;
        } else {
            current.next = list2;
            list2 = list2.next;
        }
        current = current.next;
    }
    
    current.next = (list1 != null) ? list1 : list2;
    return dummy.next;
}

ListNode merge_k_lists_divide_conquer(ListNode* lists, int listsSize) {
    if (listsSize == 0) {
        return null;
    }
    
    while (listsSize > 1) {
        int new_size = 0;
        for (int i = 0; i < listsSize; i += 2) {
            if (i + 1 < listsSize) {
                lists[new_size++] = merge_two_lists(lists[i], lists[i + 1]);
            } else {
                lists[new_size++] = lists[i];
            }
        }
        listsSize = new_size;
    }
    
    return lists[0];
}
```

### Complexitate

- **Min Heap**: O(n log k) timp unde n = total elements, k = număr liste
- **Divide and Conquer**: O(n log k) timp
- **Spațiu**: O(k) pentru heap, O(1) pentru divide and conquer

### Exemple din Viața Reală

1. **Merge lists**: Combină liste sortate
2. **External sort**: Sortare externă
3. **Priority queue**: Folosește heap

## 🎯 Concepte Cheie

1. **Heap**: Pentru eficiență
2. **Divide and conquer**: Alternativă eficientă
3. **O(n log k)**: Eficient
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Merge k Sorted Arrays (similar)
int* merge_k_sorted_arrays(int** arrays, int k, int* sizes, int* returnSize) {
    // Similar cu merge k lists dar pentru arrays
    // Folosește heap sau divide and conquer
}
```

## 🔗 Legături

- Concepte anterioare: Probleme Interviu - Apple Style (Day 195)
- Concepte următoare: Challenge - Problema Complexă 2 (Day 197)

## 💻 Probleme LeetCode

- [Merge k Sorted Lists](https://leetcode.com/problems/merge-k-sorted-lists/)
