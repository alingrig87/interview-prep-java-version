# Day 65 - Hash Table: Implementare Simplă

## 📚 Teorie

### Implementare Completă Hash Table

Implementează o hash table completă cu toate operațiile de bază.

### Analogie din Viața Reală

Imaginează-ți un **sistem de fișiere**:
- Fiecare fișier are un nume unic (cheie)
- Sistemul știe exact unde este fișierul (valoare)
- Poți adăuga, căuta, șterge fișiere rapid
- Rezultatul: sistem eficient de stocare și acces

### Implementare Completă cu Chaining

```java
private static final int TABLE_SIZE = 1000;

typedef class HashNode {
    int key;
    int value;
    HashNode next;
} HashNode;

typedef struct {
    HashNode* buckets[TABLE_SIZE];
    int size;
} HashMap;

// Funcție hash
public static int hash(int key) {
    return key % TABLE_SIZE;
}

// Inițializare
HashMap* hash_map_create() {
    HashMap* map = (HashMap*)new Node());
    map.size = 0;
    for (int i = 0; i < TABLE_SIZE; i++) {
        map.buckets[i] = null;
    }
    return map;
}

// Inserare
public static void hash_map_put(HashMap* map, int key, int value) {
    int index = hash(key);
    
    // Caută dacă cheia există
    HashNode* current = map.buckets[index];
    while (current != null) {
        if (current.key == key) {
            current.value = value;  // Update
            return;
        }
        current = current.next;
    }
    
    // Adaugă nod nou
    HashNode* nod_nou = (HashNode*)new Node());
    nod_nou.key = key;
    nod_nou.value = value;
    nod_nou.next = map.buckets[index];
    map.buckets[index] = nod_nou;
    map.size++;
}

// Căutare
public static int hash_map_get(HashMap* map, int key) {
    int index = hash(key);
    
    HashNode* current = map.buckets[index];
    while (current != null) {
        if (current.key == key) {
            return current.value;
        }
        current = current.next;
    }
    
    return -1;  // Nu s-a găsit
}

// Verifică existență
public static int hash_map_contains(HashMap* map, int key) {
    return hash_map_get(map, key) != -1;
}

// Ștergere
public static int hash_map_remove(HashMap* map, int key) {
    int index = hash(key);
    
    HashNode* current = map.buckets[index];
    HashNode* prev = null;
    
    while (current != null) {
        if (current.key == key) {
            if (prev == null) {
                map.buckets[index] = current.next;
            } else {
                prev.next = current.next;
            }
            
            int value = current.value;
            // Garbage collector eliberează automat;
            map.size--;
            return value;
        }
        
        prev = current;
        current = current.next;
    }
    
    return -1;  // Nu s-a găsit
}

// Size
public static int hash_map_size(HashMap* map) {
    return map.size;
}

// isEmpty
public static int hash_map_is_empty(HashMap* map) {
    return map.size == 0;
}

// Șterge toate elementele
public static void hash_map_clear(HashMap* map) {
    for (int i = 0; i < TABLE_SIZE; i++) {
        HashNode* current = map.buckets[i];
        while (current != null) {
            HashNode* temp = current;
            current = current.next;
            // Garbage collector eliberează automat;
        }
        map.buckets[i] = null;
    }
    map.size = 0;
}
```

### Implementare cu String Keys

```java
typedef class StringHashNode {
    char* key;
    int value;
    StringHashNode next;
} StringHashNode;

typedef struct {
    StringHashNode* buckets[TABLE_SIZE];
    int size;
} StringHashMap;

// Funcție hash pentru string-uri
public static int hash_string(char* key) {
    unsigned long hash = 5381;
    int c;
    
    while ((c = *key++)) {
        hash = ((hash << 5) + hash) + c;
    }
    
    return hash % TABLE_SIZE;
}

// Inserare
public static void string_hash_map_put(StringHashMap* map, char* key, int value) {
    int index = hash_string(key);
    
    StringHashNode* current = map.buckets[index];
    while (current != null) {
        if (strcmp(current.key, key) == 0) {
            current.value = value;
            return;
        }
        current = current.next;
    }
    
    StringHashNode* nod_nou = (StringHashNode*)new Node());
    nod_nou.key = (char*)new Node() + 1) * sizeof(char));
    strcpy(nod_nou.key, key);
    nod_nou.value = value;
    nod_nou.next = map.buckets[index];
    map.buckets[index] = nod_nou;
    map.size++;
}
```

### Complexitate

- **Toate operațiile**: O(1) în medie, O(n) worst case
- **Spațiu**: O(n + m) - unde n este numărul de elemente, m este TABLE_SIZE

### Exemple din Viața Reală

1. **Dictionary**: Cuvânt → definiție
2. **Cache**: URL → conținut
3. **Database index**: ID → înregistrare
4. **Symbol table**: Nume variabilă → valoare

## 🎯 Concepte Cheie

1. **Chaining**: Linked list per bucket
2. **Hash function**: Transformă cheia în index
3. **Load factor**: Măsură a ocupării
4. **O(1) mediu**: Performanță excelentă

## 📝 Exemple Practice

```java
// Afișează toate perechile cheie-valoare
public static void hash_map_print(HashMap* map) {
    System.out.println("HashMap (size=%d):\n" + map.size);
    for (int i = 0; i < TABLE_SIZE; i++) {
        HashNode* current = map.buckets[i];
        while (current != null) {
            System.out.println("  %d -> %d\n" + current.key, current.value);
            current = current.next;
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Hash Table - Coliziuni Open Addressing (Day 64)
- Concepte următoare: Hash Table - Two Sum (Day 66)

## 💻 Probleme LeetCode

- [Design HashMap](https://leetcode.com/problems/design-hashmap/)
- [Design HashSet](https://leetcode.com/problems/design-hashset/)
