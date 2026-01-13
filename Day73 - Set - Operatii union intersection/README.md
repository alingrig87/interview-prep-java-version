# Day 73 - Set: Operații Union Intersection

## 📚 Teorie

### Operații de Set

Implementează operațiile fundamentale de set: union, intersection, difference.

### Analogie din Viața Reală

Imaginează-ți că **combină două colecții de timbre**:
- **Union**: Toate timbrele din ambele colecții (fără duplicate)
- **Intersection**: Doar timbrele comune
- **Difference**: Timbrele din prima colecție care nu sunt în a doua
- Rezultatul: analiză completă a colecțiilor

### Union (Reuniune)

```java
HashSet* set_union(HashSet* set1, HashSet* set2) {
    HashSet* result = hash_set_create();
    
    // Adaugă toate elementele din set1
    for (int i = 0; i < SET_SIZE; i++) {
        for (int j = 0; j < set1.sizes[i]; j++) {
            hash_set_add(result, set1.buckets[i][j]);
        }
    }
    
    // Adaugă toate elementele din set2 (add evită duplicatele)
    for (int i = 0; i < SET_SIZE; i++) {
        for (int j = 0; j < set2.sizes[i]; j++) {
            hash_set_add(result, set2.buckets[i][j]);
        }
    }
    
    return result;
}
```

### Intersection (Intersecție)

```java
HashSet* set_intersection(HashSet* set1, HashSet* set2) {
    HashSet* result = hash_set_create();
    
    // Adaugă doar elementele comune
    for (int i = 0; i < SET_SIZE; i++) {
        for (int j = 0; j < set1.sizes[i]; j++) {
            int value = set1.buckets[i][j];
            if (hash_set_contains(set2, value)) {
                hash_set_add(result, value);
            }
        }
    }
    
    return result;
}
```

### Difference (Diferență)

```java
HashSet* set_difference(HashSet* set1, HashSet* set2) {
    HashSet* result = hash_set_create();
    
    // Adaugă elementele din set1 care nu sunt în set2
    for (int i = 0; i < SET_SIZE; i++) {
        for (int j = 0; j < set1.sizes[i]; j++) {
            int value = set1.buckets[i][j];
            if (!hash_set_contains(set2, value)) {
                hash_set_add(result, value);
            }
        }
    }
    
    return result;
}
```

### Symmetric Difference

```java
HashSet* set_symmetric_difference(HashSet* set1, HashSet* set2) {
    // (set1 - set2) U (set2 - set1)
    HashSet* diff1 = set_difference(set1, set2);
    HashSet* diff2 = set_difference(set2, set1);
    HashSet* result = set_union(diff1, diff2);
    
    // Cleanup
    // free diff1 și diff2
    
    return result;
}
```

### Subset (Verifică dacă este Subset)

```java
public static int is_subset(HashSet* set1, HashSet* set2) {
    // Verifică dacă set1 este subset al set2
    for (int i = 0; i < SET_SIZE; i++) {
        for (int j = 0; j < set1.sizes[i]; j++) {
            int value = set1.buckets[i][j];
            if (!hash_set_contains(set2, value)) {
                return 0;  // Nu este subset
            }
        }
    }
    
    return 1;  // Este subset
}
```

### Complexitate

- **Union**: O(n + m) - unde n și m sunt dimensiunile set-urilor
- **Intersection**: O(min(n, m)) - parcurge set-ul mai mic
- **Difference**: O(n) - parcurge primul set
- **Subset**: O(n) - parcurge primul set

### Exemple din Viața Reală

1. **Union**: Combină listele de prieteni
2. **Intersection**: Găsește prieteni comuni
3. **Difference**: Găsește prieteni unici
4. **Subset**: Verifică dacă o listă este inclusă în alta

### Aplicații

#### Găsire Prieteni Comuni

```java
HashSet* prieteni_comuni(HashSet* prieteni_user1, HashSet* prieteni_user2) {
    return set_intersection(prieteni_user1, prieteni_user2);
}
```

#### Găsire Tag-uri Unice

```java
HashSet* taguri_unice(HashSet* taguri_post1, HashSet* taguri_post2) {
    return set_symmetric_difference(taguri_post1, taguri_post2);
}
```

## 🎯 Concepte Cheie

1. **Union**: Toate elementele din ambele set-uri
2. **Intersection**: Doar elementele comune
3. **Difference**: Elementele din primul set care nu sunt în al doilea
4. **O(n+m) timp**: Eficient pentru set-uri mari

## 📝 Exemple Practice

```java
// Verifică dacă două set-uri sunt egale
public static int set_egal(HashSet* set1, HashSet* set2) {
    if (hash_set_size(set1) != hash_set_size(set2)) {
        return 0;
    }
    
    return is_subset(set1, set2) && is_subset(set2, set1);
}
```

## 🔗 Legături

- Concepte anterioare: Set - Implementare cu Hash Table (Day 72)
- Concepte următoare: Set - Duplicate Detection (Day 74)

## 💻 Probleme LeetCode

- [Intersection of Two Arrays](https://leetcode.com/problems/intersection-of-two-arrays/)
- [Union of Two Arrays](https://www.geeksforgeeks.org/find-union-and-intersection-of-two-unsorted-arrays/)
