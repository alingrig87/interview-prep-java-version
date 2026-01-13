import java.util.ArrayList;
import java.util.Arrays;

# Day 70 - Hash Table: Probleme Complexe

## 📚 Teorie

### Probleme Complexe cu Hash Table

Acum că ai învățat toate conceptele fundamentale, putem rezolva probleme complexe care combină multiple tehnici.

### Analogie din Viața Reală

Imaginează-ți că ești un **analist de date**:
- Analizezi pattern-uri complexe
- Găsești relații între date
- Optimizezi procesarea
- Rezultatul: soluții elegante pentru probleme reale

### 1. Longest Consecutive Sequence

Găsește lungimea celei mai lungi secvențe consecutive.

```java
public static int longest_consecutive(int* nums, int numsSize) {
    if (numsSize == 0) return 0;
    
    int[] hash_set = {0};
    
    // Adaugă toate numerele în hash set
    for (int i = 0; i < numsSize; i++) {
        hash_set[nums[i] + 10000] = 1;
    }
    
    int max_len = 0;
    
    for (int i = 0; i < numsSize; i++) {
        int num = nums[i];
        
        // Verifică dacă este începutul unei secvențe
        if (num - 1 + 10000 < 0 || !hash_set[num - 1 + 10000]) {
            int current_num = num;
            int current_len = 1;
            
            // Extinde secvența
            while (current_num + 1 + 10000 < 20001 && 
                   hash_set[current_num + 1 + 10000]) {
                current_num++;
                current_len++;
            }
            
            if (current_len > max_len) {
                max_len = current_len;
            }
        }
    }
    
    return max_len;
}
```

### 2. Copy List with Random Pointer

Copiază o linked list cu pointeri random folosind hash map.

```java
typedef class Node {
    int val;
    Node next;
    Node random;
} Node;

Node* copyRandomList(Node* head) {
    if (head == null) return null;
    
    // Hash map: nod_original -> nod_copiat
    Node* hash_map[1000];
    int map_size = 0;
    
    // Pas 1: Creează noduri noi și le mapează
    Node* current = head;
    Node* new_head = null;
    Node* new_current = null;
    
    while (current != null) {
        Node* nod_nou = (Node*)new Node());
        nod_nou.val = current.val;
        nod_nou.next = null;
        nod_nou.random = null;
        
        // Mapează nodurile
        hash_map[map_size] = current;
        hash_map[map_size + 500] = nod_nou;  // +500 pentru nodul copiat
        map_size++;
        
        if (new_head == null) {
            new_head = nod_nou;
            new_current = nod_nou;
        } else {
            new_current.next = nod_nou;
            new_current = nod_nou;
        }
        
        current = current.next;
    }
    
    // Pas 2: Copiază pointerii random
    current = head;
    new_current = new_head;
    
    while (current != null) {
        if (current.random != null) {
            // Găsește nodul copiat corespunzător
            for (int i = 0; i < map_size; i++) {
                if (hash_map[i] == current.random) {
                    new_current.random = hash_map[i + 500];
                    break;
                }
            }
        }
        
        current = current.next;
        new_current = new_current.next;
    }
    
    return new_head;
}
```

### 3. LRU Cache

Implementează un LRU Cache folosind hash map și doubly linked list.

```java
typedef class Node {
    int key;
    int value;
    Node prev;
    Node next;
} Node;

typedef struct {
    int capacity;
    int size;
    Node* head;
    Node* tail;
    Node* hash_map[10000];  // key -> Node
} LRUCache;

LRUCache* lRUCacheCreate(int capacity) {
    LRUCache* cache = (LRUCache*)new Node());
    cache.capacity = capacity;
    cache.size = 0;
    cache.head = null;
    cache.tail = null;
    
    for (int i = 0; i < 10000; i++) {
        cache.hash_map[i] = null;
    }
    
    return cache;
}

public static void move_to_head(LRUCache* obj, Node* node) {
    if (node == obj.head) return;
    
    // Elimină din poziția curentă
    if (node.prev) node.prev->next = node.next;
    if (node.next) node.next->prev = node.prev;
    if (node == obj.tail) obj.tail = node.prev;
    
    // Mută la head
    node.next = obj.head;
    node.prev = null;
    if (obj.head) obj.head->prev = node;
    obj.head = node;
    if (obj.tail == null) obj.tail = node;
}

public static int lRUCacheGet(LRUCache* obj, int key) {
    if (obj.hash_map[key] == null) {
        return -1;
    }
    
    Node* node = obj.hash_map[key];
    move_to_head(obj, node);
    return node.value;
}

public static void lRUCachePut(LRUCache* obj, int key, int value) {
    if (obj.hash_map[key] != null) {
        // Update existent
        Node* node = obj.hash_map[key];
        node.value = value;
        move_to_head(obj, node);
    } else {
        // Adaugă nou
        if (obj.size >= obj.capacity) {
            // Elimină cel mai vechi (tail)
            Node* tail = obj.tail;
            obj.hash_map[tail.key] = null;
            obj.tail = tail.prev;
            if (obj.tail) obj.tail->next = null;
            // Garbage collector eliberează automat;
            obj.size--;
        }
        
        Node* nod_nou = (Node*)new Node());
        nod_nou.key = key;
        nod_nou.value = value;
        nod_nou.prev = null;
        nod_nou.next = obj.head;
        
        if (obj.head) obj.head->prev = nod_nou;
        obj.head = nod_nou;
        if (obj.tail == null) obj.tail = nod_nou;
        
        obj.hash_map[key] = nod_nou;
        obj.size++;
    }
}
```

### 4. Design Twitter (simplificat)

Implementează un sistem simplificat de Twitter.

```java
// Vezi Day 59 pentru implementare completă
// Folosește hash map pentru:
// - User tweets
// - Following relationships
// - Feed generation
```

### Complexitate

- **Longest Consecutive**: O(n) timp, O(n) spațiu
- **Copy Random List**: O(n) timp, O(n) spațiu
- **LRU Cache**: O(1) pentru ambele operații
- **Twitter**: O(1) post, O(k log k) feed

### Exemple din Viața Reală

1. **Longest consecutive**: Găsește secvențe continue
2. **Copy random**: Clonare structuri complexe
3. **LRU Cache**: Gestionare memorie cache
4. **Twitter**: Sistem de social media

## 🎯 Concepte Cheie

1. **Hash set pentru lookup**: O(1) verificare existență
2. **Hash map pentru mapping**: O(1) mapping între structuri
3. **Combinare structuri**: Hash map + linked list pentru LRU
4. **Optimizare**: Folosește hash table pentru eficiență

## 📝 Exemple Practice

```java
// Verifică dacă două array-uri au aceleași elemente (fără ordine)
public static int au_aceleasi_elemente(int[] arr1, int n1, int[] arr2, int n2) {
    if (n1 != n2) return 0;
    
    int[] hash_map = {0};
    
    // Adaugă elementele din arr1
    for (int i = 0; i < n1; i++) {
        hash_map[arr1[i] + 5000]++;
    }
    
    // Elimină elementele din arr2
    for (int i = 0; i < n2; i++) {
        hash_map[arr2[i] + 5000]--;
        if (hash_map[arr2[i] + 5000] < 0) {
            return 0;  // Prea multe apariții în arr2
        }
    }
    
    // Verifică dacă toate sunt 0
    for (int i = 0; i < 10000; i++) {
        if (hash_map[i] != 0) {
            return 0;
        }
    }
    
    return 1;
}
```

## 🔗 Legături

- Concepte anterioare: Hash Table - Subarray Sum (Day 69)
- Concepte următoare: Set - Introducere Concept (Day 71)

## 💻 Probleme LeetCode

- [Longest Consecutive Sequence](https://leetcode.com/problems/longest-consecutive-sequence/)
- [Copy List with Random Pointer](https://leetcode.com/problems/copy-list-with-random-pointer/)
- [LRU Cache](https://leetcode.com/problems/lru-cache/)
