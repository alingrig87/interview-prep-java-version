# Day 129 - Heap: Top K Frequent

## 📚 Teorie

### Top K Frequent Elements

Găsește cele K elemente cu cea mai mare frecvență folosind heap.

### Analogie din Viața Reală

Imaginează-ți că **găsești top K cuvinte cele mai folosite**:
- Numără frecvența fiecărui cuvânt
- Găsești top K cuvinte cu cea mai mare frecvență
- Folosești heap pentru eficiență
- Rezultatul: top K elemente frecvente

### Algoritm

```java
typedef struct {
    int value;
    int frequency;
} FrequencyNode;

public static int compare_frequency(const void* a, const void* b) {
    FrequencyNode* node_a = (FrequencyNode*)a;
    FrequencyNode* node_b = (FrequencyNode*)b;
    return node_a.frequency - node_b.frequency;  // Min heap
}

int* top_k_frequent(int* array, int n, int k, int* returnSize) {
    // Pas 1: Numără frecvențele
    int max_val = array[0];
    for (int i = 1; i < n; i++) {
        if (array[i] > max_val) {
            max_val = array[i];
        }
    }
    
    int* frequency = (int*)calloc(max_val + 1, sizeof(int));
    for (int i = 0; i < n; i++) {
        frequency[array[i]]++;
    }
    
    // Pas 2: Folosește min heap pentru a ține top K
    FrequencyNode* heap = (FrequencyNode*)new Node());
    int heap_size = 0;
    
    for (int i = 0; i <= max_val; i++) {
        if (frequency[i] > 0) {
            if (heap_size < k) {
                heap[heap_size].value = i;
                heap[heap_size].frequency = frequency[i];
                heap_size++;
                
                // Heapify up
                int index = heap_size - 1;
                while (index > 0) {
                    int parent = (index - 1) / 2;
                    if (heap[parent].frequency <= heap[index].frequency) {
                        break;
                    }
                    FrequencyNode temp = heap[parent];
                    heap[parent] = heap[index];
                    heap[index] = temp;
                    index = parent;
                }
            } else if (frequency[i] > heap[0].frequency) {
                heap[0].value = i;
                heap[0].frequency = frequency[i];
                
                // Heapify down
                int index = 0;
                while (1) {
                    int smallest = index;
                    int left = 2 * index + 1;
                    int right = 2 * index + 2;
                    
                    if (left < heap_size && heap[left].frequency < heap[smallest].frequency) {
                        smallest = left;
                    }
                    if (right < heap_size && heap[right].frequency < heap[smallest].frequency) {
                        smallest = right;
                    }
                    
                    if (smallest == index) break;
                    
                    FrequencyNode temp = heap[index];
                    heap[index] = heap[smallest];
                    heap[smallest] = temp;
                    index = smallest;
                }
            }
        }
    }
    
    // Pas 3: Extrage rezultatele
    int* result = (int*)new Node());
    *returnSize = k;
    
    for (int i = k - 1; i >= 0; i--) {
        result[i] = heap[0].value;
        // Remove min (simplificat)
        heap[0] = heap[heap_size - 1];
        heap_size--;
        // Heapify down
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return result;
}
```

### Complexitate

- **Timp**: O(n + m log k) unde m = număr elemente unice
- **Spațiu**: O(m + k)

### Exemple din Viața Reală

1. **Top K cuvinte**: Găsește top K cuvinte frecvente
2. **Top K produse**: Găsește top K produse populare
3. **Top K utilizatori**: Găsește top K utilizatori activi

## 🎯 Concepte Cheie

1. **Frequency counting**: Numără frecvențele
2. **Min heap**: Ține top K
3. **O(n + m log k)**: Eficient
4. **Top K**: Găsește top K frecvente

## 📝 Exemple Practice

```java
// Top K frequent cu hash map
int* top_k_frequent_hash(int* array, int n, int k, int* returnSize) {
    // Folosește hash map pentru frecvențe
    // Apoi min heap pentru top K
}
```

## 🔗 Legături

- Concepte anterioare: Heap - Merge K Sorted Arrays (Day 128)
- Concepte următoare: Heap - Probleme Complexe (Day 130)

## 💻 Probleme LeetCode

- [Top K Frequent Elements](https://leetcode.com/problems/top-k-frequent-elements/)
- [Top K Frequent Words](https://leetcode.com/problems/top-k-frequent-words/)
