# Day 64 - Hash Table: Coliziuni Open Addressing

## 📚 Teorie

### Rezolvarea Coliziunilor - Open Addressing

**Open Addressing** rezolvă coliziunile găsind o altă poziție liberă în tabelă folosind o secvență de probare (probing sequence).

### Analogie din Viața Reală

Imaginează-ți că **cauți un loc de parcare**:
- Locul tău preferat este ocupat (coliziune)
- Cauți următorul loc liber (probing)
- Continuă până găsești un loc liber
- Rezultatul: toți găsesc un loc, chiar dacă nu este cel ideal

### Tipuri de Probing

#### 1. Linear Probing

```java
public static int linear_probe(int hash, int i, int table_size) {
    return (hash + i) % table_size;
}
```

**Avantaje**: Simplu
**Dezavantaje**: Cluster-ing (grupări)

#### 2. Quadratic Probing

```java
public static int quadratic_probe(int hash, int i, int table_size) {
    return (hash + i * i) % table_size;
}
```

**Avantaje**: Mai puțin cluster-ing
**Dezavantaje**: Poate sări peste slot-uri libere

#### 3. Double Hashing

```java
public static int hash1(int key, int table_size) {
    return key % table_size;
}

public static int hash2(int key, int table_size) {
    return 1 + (key % (table_size - 1));
}

public static int double_hash_probe(int hash1, int hash2, int i, int table_size) {
    return (hash1 + i * hash2) % table_size;
}
```

**Avantaje**: Cea mai bună distribuție
**Dezavantaje**: Mai complex

### Structură cu Open Addressing

```java
typedef struct {
    int* keys;
    int* values;
    int* deleted;  // Marker pentru elemente șterse
    int size;
    int capacity;
} HashTableOpen;
```

### Inițializare

```java
HashTableOpen* hash_table_open_create(int capacity) {
    HashTableOpen* ht = (HashTableOpen*)new Node());
    ht.capacity = capacity;
    ht.size = 0;
    ht.keys = (int*)calloc(capacity, sizeof(int));
    ht.values = (int*)calloc(capacity, sizeof(int));
    ht.deleted = (int*)calloc(capacity, sizeof(int));
    
    // Marchează toate slot-urile ca libere
    for (int i = 0; i < capacity; i++) {
        ht.keys[i] = -1;  // -1 = liber
    }
    
    return ht;
}
```

### Inserare cu Linear Probing

```java
public static void hash_table_open_put(HashTableOpen* ht, int key, int value) {
    if (ht.size >= ht.capacity) {
        System.out.println("Tabelul este plin!\n");
        return;
    }
    
    int index = hash_function(key, ht.capacity);
    int original_index = index;
    
    // Caută slot liber sau cheie existentă
    while (ht.keys[index] != -1 && ht.keys[index] != key && !ht.deleted[index]) {
        index = (index + 1) % ht.capacity;
        
        // Verifică dacă am făcut o tură completă
        if (index == original_index) {
            System.out.println("Tabelul este plin!\n");
            return;
        }
    }
    
    // Dacă cheia există, actualizează valoarea
    if (ht.keys[index] == key && !ht.deleted[index]) {
        ht.values[index] = value;
        return;
    }
    
    // Adaugă element nou
    ht.keys[index] = key;
    ht.values[index] = value;
    ht.deleted[index] = 0;
    ht.size++;
}
```

### Căutare cu Linear Probing

```java
public static int hash_table_open_get(HashTableOpen* ht, int key) {
    int index = hash_function(key, ht.capacity);
    int original_index = index;
    
    // Caută cheia
    while (ht.keys[index] != -1 || ht.deleted[index]) {
        if (ht.keys[index] == key && !ht.deleted[index]) {
            return ht.values[index];
        }
        
        index = (index + 1) % ht.capacity;
        
        // Dacă am făcut o tură completă, cheia nu există
        if (index == original_index) {
            break;
        }
    }
    
    return -1;  // Nu s-a găsit
}
```

### Ștergere cu Lazy Deletion

```java
public static int hash_table_open_remove(HashTableOpen* ht, int key) {
    int index = hash_function(key, ht.capacity);
    int original_index = index;
    
    // Caută cheia
    while (ht.keys[index] != -1 || ht.deleted[index]) {
        if (ht.keys[index] == key && !ht.deleted[index]) {
            // Lazy deletion: marchează ca șters
            ht.deleted[index] = 1;
            ht.size--;
            return ht.values[index];
        }
        
        index = (index + 1) % ht.capacity;
        
        if (index == original_index) {
            break;
        }
    }
    
    return -1;  // Nu s-a găsit
}
```

### Complexitate

- **Inserare**: O(1) în medie, O(n) worst case
- **Căutare**: O(1) în medie, O(n) worst case
- **Ștergere**: O(1) în medie, O(n) worst case
- **Spațiu**: O(m) - unde m este capacitatea

### Avantaje

- ✅ Cache-friendly (elementele sunt contigue)
- ✅ Fără pointeri suplimentari
- ✅ Utilizare eficientă a memoriei
- ✅ Predictibil în memorie

### Dezavantaje

- ❌ Load factor trebuie să fie < 1
- ❌ Cluster-ing pentru linear probing
- ❌ Ștergere complicată (necesită lazy deletion)
- ❌ Redimensionare mai complexă

### Comparație Chaining vs Open Addressing

| Caracteristică | Chaining | Open Addressing |
|---------------|----------|-----------------|
| **Load factor** | Poate fi > 1 | Trebuie să fie < 1 |
| **Memorie** | Pointeri suplimentari | Fără pointeri |
| **Cache** | Not friendly | Friendly |
| **Ștergere** | Simplă | Complicată (lazy deletion) |
| **Cluster-ing** | Nu | Da (linear probing) |

## 🎯 Concepte Cheie

1. **Probing sequence**: Secvența de căutare a slot-ului
2. **Lazy deletion**: Marchează ca șters în loc să șterge
3. **Load factor < 1**: Necesar pentru open addressing
4. **Cache-friendly**: Elementele sunt contigue în memorie

## 📝 Exemple Practice

```java
// Rehash toate elementele (după ștergere)
public static void hash_table_open_rehash(HashTableOpen* ht) {
    int* old_keys = ht.keys;
    int* old_values = ht.values;
    int old_capacity = ht.capacity;
    
    ht.capacity *= 2;
    ht.keys = (int*)calloc(ht.capacity, sizeof(int));
    ht.values = (int*)calloc(ht.capacity, sizeof(int));
    ht.deleted = (int*)calloc(ht.capacity, sizeof(int));
    
    for (int i = 0; i < ht.capacity; i++) {
        ht.keys[i] = -1;
    }
    
    int old_size = ht.size;
    ht.size = 0;
    
    // Reinserează toate elementele nevăzute
    for (int i = 0; i < old_capacity; i++) {
        if (old_keys[i] != -1 && !ht.deleted[i]) {
            hash_table_open_put(ht, old_keys[i], old_values[i]);
        }
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
}
```

## 🔗 Legături

- Concepte anterioare: Hash Table - Coliziuni Chaining (Day 63)
- Concepte următoare: Hash Table - Implementare Simplă (Day 65)

## 💻 Probleme LeetCode

- [Design HashMap](https://leetcode.com/problems/design-hashmap/)
- [Design HashSet](https://leetcode.com/problems/design-hashset/)
