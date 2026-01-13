import java.util.ArrayList;
import java.util.Arrays;

# Day 40 - Linked List: Probleme Complexe

## 📚 Teorie

### Java Collections Framework - Stack

Java oferă `java.util.Stack` care extinde `Vector`:

```java
import java.util.Stack;

Stack<Integer> stack = new Stack<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```

**Notă**: `java.util.Stack` este considerat legacy. Pentru producție, se recomandă `ArrayDeque`:

```java
import java.util.ArrayDeque;

ArrayDeque<Integer> stack = new ArrayDeque<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```


### Probleme Complexe cu Linked Lists

Acum că ai învățat toate conceptele fundamentale, putem rezolva probleme complexe care combină multiple tehnici.

### Analogie din Viața Reală

Imaginează-ți că ești un **inginer** care rezolvă probleme complexe:
- Combină multiple tehnici și concepte
- Adaptează soluții existente pentru probleme noi
- Optimizează pentru performanță și spațiu
- Rezultatul: soluții elegante pentru probleme reale

### 1. Reorder List

Reordonează lista: L0 → L1 → ... → Ln-1 → Ln → L0 → Ln-1 → L1 → ...

```java
public static void reorder_list(Node head) {
    if (head == null || head.next == null) {
        return;
    }
    
    // Găsește mijlocul
    Node slow = head;
    Node fast = head;
    
    while (fast.next != null && fast.next->next != null) {
        slow = slow.next;
        fast = fast.next->next;
    }
    
    // Inversează a doua jumătate
    Node second_half = inversare_iterativa(slow.next);
    slow.next = null;
    
    // Intercalare
    Node first = head;
    Node second = second_half;
    
    while (second != null) {
        Node temp1 = first.next;
        Node temp2 = second.next;
        
        first.next = second;
        second.next = temp1;
        
        first = temp1;
        second = temp2;
    }
}
```

### 2. Flatten a Multilevel Doubly Linked List

Aplatizează o listă dublă cu niveluri multiple.

```java
class Node {
    int data;
    Node next;
    Node prev;
    Node child;  // Pointer către lista copil
};

Node flatten_list(Node head) {
    if (head == null) {
        return null;
    }
    
    Node current = head;
    
    while (current != null) {
        if (current.child != null) {
            // Salvează următorul nod
            Node next = current.next;
            
            // Aplatizează lista copil
            Node child_tail = current.child;
            while (child_tail.next != null) {
                child_tail = child_tail.next;
            }
            
            // Conectează lista copil
            current.next = current.child;
            current.child->prev = current;
            current.child = null;
            
            // Conectează la următorul nod
            if (next != null) {
                child_tail.next = next;
                next.prev = child_tail;
            }
        }
        
        current = current.next;
    }
    
    return head;
}
```

### 3. Copy List with Random Pointer

Copiază o listă cu pointeri random.

```java
class Node {
    int data;
    Node next;
    Node random;  // Pointer către un nod random
};

Node copy_list_random(Node head) {
    if (head == null) {
        return null;
    }
    
    // Pas 1: Creează noduri noi între nodurile originale
    Node current = head;
    while (current != null) {
        Node nod_nou = creare_nod(current.data);
        nod_nou.next = current.next;
        current.next = nod_nou;
        current = nod_nou.next;
    }
    
    // Pas 2: Copiază pointerii random
    current = head;
    while (current != null) {
        if (current.random != null) {
            current.next->random = current.random->next;
        }
        current = current.next->next;
    }
    
    // Pas 3: Separă listele
    current = head;
    Node new_head = head.next;
    Node new_current = new_head;
    
    while (current != null) {
        current.next = current.next->next;
        if (new_current.next != null) {
            new_current.next = new_current.next->next;
        }
        current = current.next;
        new_current = new_current.next;
    }
    
    return new_head;
}
```

### 4. LRU Cache Implementation

Implementează un LRU Cache folosind linked list și hash map.

```java
typedef struct {
    int key;
    int value;
    Node prev;
    Node next;
} CacheNode;

typedef struct {
    int capacity;
    int size;
    CacheNode* head;
    CacheNode* tail;
    CacheNode** hash;  // Hash map pentru acces rapid
} LRUCache;

LRUCache* lru_create(int capacity) {
    LRUCache* cache = (LRUCache*)new Node());
    cache.capacity = capacity;
    cache.size = 0;
    cache.head = null;
    cache.tail = null;
    cache.hash = (CacheNode**)calloc(10000, sizeof(CacheNode*));
    return cache;
}

public static void move_to_head(LRUCache* cache, CacheNode* node) {
    if (node == cache.head) {
        return;
    }
    
    // Elimină din poziția curentă
    if (node.prev) {
        node.prev->next = node.next;
    }
    if (node.next) {
        node.next->prev = node.prev;
    }
    if (node == cache.tail) {
        cache.tail = node.prev;
    }
    
    // Mută la head
    node.next = cache.head;
    node.prev = null;
    if (cache.head) {
        cache.head->prev = node;
    }
    cache.head = node;
    if (cache.tail == null) {
        cache.tail = node;
    }
}

public static int lru_get(LRUCache* cache, int key) {
    CacheNode* node = cache.hash[key];
    if (node == null) {
        return -1;
    }
    
    move_to_head(cache, node);
    return node.value;
}

public static void lru_put(LRUCache* cache, int key, int value) {
    CacheNode* node = cache.hash[key];
    
    if (node != null) {
        // Update existent
        node.value = value;
        move_to_head(cache, node);
    } else {
        // Adaugă nou
        if (cache.size >= cache.capacity) {
            // Elimină cel mai vechi (tail)
            CacheNode* tail = cache.tail;
            cache.hash[tail.key] = null;
            cache.tail = tail.prev;
            if (cache.tail) {
                cache.tail->next = null;
            }
            // Garbage collector eliberează automat;
            cache.size--;
        }
        
        // Creează nod nou
        node = (CacheNode*)new Node());
        node.key = key;
        node.value = value;
        node.prev = null;
        node.next = cache.head;
        
        if (cache.head) {
            cache.head->prev = node;
        }
        cache.head = node;
        if (cache.tail == null) {
            cache.tail = node;
        }
        
        cache.hash[key] = node;
        cache.size++;
    }
}
```

### Exemple din Viața Reală

1. **Reorder list**: Reorganizează elemente pentru optimizare
2. **Flatten**: Aplatizează structuri ierarhice
3. **Copy random**: Clonare structuri complexe
4. **LRU Cache**: Gestionare memorie cache eficientă

## 🎯 Concepte Cheie

1. **Combinare tehnici**: Folosește multiple abordări
2. **Optimizare**: Găsește soluții eficiente
3. **Structuri complexe**: Gestionează pointeri multipli
4. **Pattern recognition**: Identifică tipul de problemă

## 📝 Exemple Practice

```java
// Verifică dacă o listă este palindrom (optimizat)
public static int este_palindrom_optimizat(Node head) {
    if (head == null || head.next == null) {
        return 1;
    }
    
    // Găsește mijlocul și inversează a doua jumătate
    Node slow = head;
    Node fast = head;
    
    while (fast.next != null && fast.next->next != null) {
        slow = slow.next;
        fast = fast.next->next;
    }
    
    Node second_half = inversare_iterativa(slow.next);
    Node first = head;
    
    // Compară
    int rezultat = 1;
    while (second_half != null) {
        if (first.data != second_half.data) {
            rezultat = 0;
            break;
        }
        first = first.next;
        second_half = second_half.next;
    }
    
    // Restaurează lista
    slow.next = inversare_iterativa(slow.next);
    
    return rezultat;
}
```

## 🔗 Legături

- Concepte anterioare: Linked List - Merge Two Sorted Lists (Day 39)
- Concepte următoare: Stack - Introducere Concept LIFO (Day 41)

## 💻 Probleme LeetCode

- [Reorder List](https://leetcode.com/problems/reorder-list/)
- [Flatten a Multilevel Doubly Linked List](https://leetcode.com/problems/flatten-a-multilevel-doubly-linked-list/)
- [Copy List with Random Pointer](https://leetcode.com/problems/copy-list-with-random-pointer/)
- [LRU Cache](https://leetcode.com/problems/lru-cache/)
