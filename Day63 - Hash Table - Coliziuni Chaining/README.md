# Day 63 - Hash Table: Coliziuni Chaining

## 📚 Teorie

### Rezolvarea Coliziunilor - Chaining

**Chaining** (înlănțuire) rezolvă coliziunile stocând toate elementele cu același hash într-o listă legată.

### Analogie din Viața Reală

Imaginează-ți **cutii poștale într-un bloc**:
- Fiecare cutie are un număr (hash)
- Dacă două persoane au același număr, amândouă primesc cheia aceleiași cutii
- În cutie, există mai multe compartimente (linked list)
- Rezultatul: toate persoanele pot primi poșta, chiar dacă au același număr

### Structură cu Chaining

```java
typedef class HashNode {
    int key;
    int value;
    HashNode next;
} HashNode;

typedef struct {
    HashNode** buckets;  // Array de pointeri către liste
    int size;            // Dimensiunea tabelului
} HashTable;
```

### Inițializare

```java
HashTable* hash_table_create(int size) {
    HashTable* ht = (HashTable*)new Node());
    ht.size = size;
    ht.buckets = (HashNode**)calloc(size, sizeof(HashNode*));
    return ht;
}
```

### Inserare

```java
public static void hash_table_put(HashTable* ht, int key, int value) {
    int index = hash_function(key, ht.size);
    
    // Caută dacă cheia există deja
    HashNode* current = ht.buckets[index];
    while (current != null) {
        if (current.key == key) {
            // Update valoarea existentă
            current.value = value;
            return;
        }
        current = current.next;
    }
    
    // Adaugă nod nou la începutul listei
    HashNode* nod_nou = (HashNode*)new Node());
    nod_nou.key = key;
    nod_nou.value = value;
    nod_nou.next = ht.buckets[index];
    ht.buckets[index] = nod_nou;
}
```

### Căutare

```java
public static int hash_table_get(HashTable* ht, int key) {
    int index = hash_function(key, ht.size);
    
    HashNode* current = ht.buckets[index];
    while (current != null) {
        if (current.key == key) {
            return current.value;
        }
        current = current.next;
    }
    
    return -1;  // Nu s-a găsit
}
```

### Ștergere

```java
public static int hash_table_remove(HashTable* ht, int key) {
    int index = hash_function(key, ht.size);
    
    HashNode* current = ht.buckets[index];
    HashNode* prev = null;
    
    while (current != null) {
        if (current.key == key) {
            // Elimină nodul
            if (prev == null) {
                // Primul nod din listă
                ht.buckets[index] = current.next;
            } else {
                prev.next = current.next;
            }
            
            int value = current.value;
            // Garbage collector eliberează automat;
            return value;
        }
        
        prev = current;
        current = current.next;
    }
    
    return -1;  // Nu s-a găsit
}
```

### Complexitate

- **Inserare**: O(1) în medie, O(n) worst case (toate în același bucket)
- **Căutare**: O(1) în medie, O(n) worst case
- **Ștergere**: O(1) în medie, O(n) worst case
- **Spațiu**: O(n + m) - unde n este numărul de elemente, m este dimensiunea tabelului

### Avantaje

- ✅ Simplu de implementat
- ✅ Nu necesită redimensionare frecventă
- ✅ Funcționează bine pentru load factor > 1
- ✅ Flexibil

### Dezavantaje

- ❌ Memorie suplimentară pentru pointeri
- ❌ Nu este cache-friendly
- ❌ Worst case O(n) dacă toate cheile colidează

### Load Factor

**Load factor** = număr_elemente / dimensiune_tabel

- **Load factor < 0.7**: Performanță bună
- **Load factor > 1**: Multe coliziuni, performanță scăzută
- **Recomandat**: 0.5 - 0.75

### Optimizări

#### Redimensionare Dinamică

```java
public static void hash_table_resize(HashTable* ht) {
    int old_size = ht.size;
    HashNode** old_buckets = ht.buckets;
    
    // Dublează dimensiunea
    ht.size *= 2;
    ht.buckets = (HashNode**)calloc(ht.size, sizeof(HashNode*));
    
    // Rehash toate elementele
    for (int i = 0; i < old_size; i++) {
        HashNode* current = old_buckets[i];
        while (current != null) {
            HashNode* next = current.next;
            int new_index = hash_function(current.key, ht.size);
            current.next = ht.buckets[new_index];
            ht.buckets[new_index] = current;
            current = next;
        }
    }
    
    // Garbage collector eliberează automat;
}
```

## 🎯 Concepte Cheie

1. **Linked list per bucket**: Fiecare bucket este o listă
2. **Chaining**: Elementele colizionate sunt înlănțuite
3. **Load factor**: Măsură a ocupării
4. **Rehashing**: Redistribuie elementele la redimensionare

## 📝 Exemple Practice

```java
// Numără coliziunile
public static int numara_coliziuni(HashTable* ht) {
    int coliziuni = 0;
    
    for (int i = 0; i < ht.size; i++) {
        int count = 0;
        HashNode* current = ht.buckets[i];
        while (current != null) {
            count++;
            current = current.next;
        }
        
        if (count > 1) {
            coliziuni += count - 1;  // Toate în afară de primul
        }
    }
    
    return coliziuni;
}
```

## 🔗 Legături

- Concepte anterioare: Hash Table - Funcții Hash (Day 62)
- Concepte următoare: Hash Table - Coliziuni Open Addressing (Day 64)

## 💻 Probleme LeetCode

- [Design HashMap](https://leetcode.com/problems/design-hashmap/)
- [Design HashSet](https://leetcode.com/problems/design-hashset/)
