# Day 72 - Set: Implementare cu Hash Table

## 📚 Teorie

### Implementare Set cu Hash Table

Implementează un set folosind hash table pentru performanță optimă.

### Analogie din Viața Reală

Imaginează-ți un **index de cărți**:
- Fiecare carte are un număr unic
- Index-ul te duce direct la cartea dorită
- Verifici rapid dacă o carte există
- Rezultatul: acces rapid și eficient

### Structură

```java
private static final int SET_SIZE = 1000;

typedef struct {
    int* buckets[SET_SIZE];
    int sizes[SET_SIZE];
    int capacities[SET_SIZE];
    int total_size;
} HashSet;
```

### Funcție Hash

```java
public static int hash_set_hash(int value) {
    return abs(value) % SET_SIZE;
}
```

### Inițializare

```java
HashSet* hash_set_create() {
    HashSet* set = (HashSet*)new Node());
    set.total_size = 0;
    
    for (int i = 0; i < SET_SIZE; i++) {
        set.buckets[i] = null;
        set.sizes[i] = 0;
        set.capacities[i] = 0;
    }
    
    return set;
}
```

### Add (Adaugă Element)

```java
public static void hash_set_add(HashSet* set, int value) {
    int index = hash_set_hash(value);
    
    // Verifică dacă elementul există deja
    for (int i = 0; i < set.sizes[index]; i++) {
        if (set.buckets[index][i] == value) {
            return;  // Deja există
        }
    }
    
    // Redimensionează dacă e necesar
    if (set.sizes[index] >= set.capacities[index]) {
        int new_capacity = (set.capacities[index] == 0) ? 4 : set.capacities[index] * 2;
        set.buckets[index] = (int*)realloc(set.buckets[index], new_capacity * sizeof(int));
        set.capacities[index] = new_capacity;
    }
    
    // Adaugă elementul
    set.buckets[index][set.sizes[index]++] = value;
    set.total_size++;
}
```

### Contains (Verifică Existență)

```java
public static int hash_set_contains(HashSet* set, int value) {
    int index = hash_set_hash(value);
    
    for (int i = 0; i < set.sizes[index]; i++) {
        if (set.buckets[index][i] == value) {
            return 1;  // Există
        }
    }
    
    return 0;  // Nu există
}
```

### Remove (Elimină Element)

```java
public static int hash_set_remove(HashSet* set, int value) {
    int index = hash_set_hash(value);
    
    for (int i = 0; i < set.sizes[index]; i++) {
        if (set.buckets[index][i] == value) {
            // Mută ultimul element în locul celui eliminat
            set.buckets[index][i] = set.buckets[index][set.sizes[index] - 1];
            set.sizes[index]--;
            set.total_size--;
            return 1;  // Eliminat
        }
    }
    
    return 0;  // Nu există
}
```

### Size (Numără Elementele)

```java
public static int hash_set_size(HashSet* set) {
    return set.total_size;
}
```

### Complexitate

- **Add**: O(1) în medie, O(n) worst case
- **Contains**: O(1) în medie, O(n) worst case
- **Remove**: O(1) în medie, O(n) worst case
- **Spațiu**: O(n) - unde n este numărul de elemente

### Variante

#### Set Simplu cu Array

```java
typedef struct {
    int* elements;
    int size;
    int capacity;
} SimpleSet;

// Folosește căutare liniară (O(n))
// Simplu dar mai lent pentru set-uri mari
```

#### Set cu Binary Search Tree

```java
// Folosește BST pentru elemente sortate
// O(log n) pentru operații
// Menține ordinea
```

## 🎯 Concepte Cheie

1. **Hash table**: Implementare eficientă
2. **Chaining**: Linked list per bucket
3. **O(1) mediu**: Performanță excelentă
4. **Elemente unice**: Garantă fără duplicate

## 📝 Exemple Practice

```java
// Elimină duplicatele dintr-un array
public static void elimina_duplicate(int[] arr, int n, int[] rezultat, int* count) {
    HashSet* set = hash_set_create();
    *count = 0;
    
    for (int i = 0; i < n; i++) {
        if (!hash_set_contains(set, arr[i])) {
            hash_set_add(set, arr[i]);
            rezultat[(*count)++] = arr[i];
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Set - Introducere Concept (Day 71)
- Concepte următoare: Set - Operații Union Intersection (Day 73)

## 💻 Probleme LeetCode

- [Design HashSet](https://leetcode.com/problems/design-hashset/)
- [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/)
