# Day 75 - Set: Probleme Practice

## 📚 Teorie

### Probleme Practice cu Set

Rezolvă probleme practice folosind set pentru eficiență maximă.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi probleme practice**:
- Folosești set pentru tracking eficient
- Optimizezi soluțiile
- Găsești pattern-uri
- Rezultatul: soluții elegante și eficiente

### 1. Intersection of Two Arrays

Găsește intersecția a două array-uri.

```java
int* intersection(int* nums1, int nums1Size, int* nums2, int nums2Size, 
                  int* returnSize) {
    HashSet* set1 = hash_set_create();
    HashSet* set2 = hash_set_create();
    
    // Adaugă elementele din primul array
    for (int i = 0; i < nums1Size; i++) {
        hash_set_add(set1, nums1[i]);
    }
    
    // Adaugă elementele comune din al doilea array
    for (int i = 0; i < nums2Size; i++) {
        if (hash_set_contains(set1, nums2[i])) {
            hash_set_add(set2, nums2[i]);
        }
    }
    
    // Convertește set-ul în array
    int* rezultat = (int*)new Node() * sizeof(int));
    *returnSize = 0;
    
    for (int i = 0; i < SET_SIZE; i++) {
        for (int j = 0; j < set2.sizes[i]; j++) {
            rezultat[(*returnSize)++] = set2.buckets[i][j];
        }
    }
    
    return rezultat;
}
```

### 2. Happy Number

Verifică dacă un număr este "happy".

```java
public static int este_happy(int n) {
    HashSet* vazute = hash_set_create();
    
    while (n != 1) {
        if (hash_set_contains(vazute, n)) {
            return 0;  // Ciclu detectat, nu este happy
        }
        
        hash_set_add(vazute, n);
        
        // Calculează suma pătratelor cifrelor
        int suma = 0;
        while (n > 0) {
            int cifra = n % 10;
            suma += cifra * cifra;
            n /= 10;
        }
        n = suma;
    }
    
    return 1;  // Este happy
}
```

### 3. Contains Duplicate

Verifică dacă un array conține duplicate.

```java
public static int contains_duplicate(int* nums, int numsSize) {
    HashSet* set = hash_set_create();
    
    for (int i = 0; i < numsSize; i++) {
        if (hash_set_contains(set, nums[i])) {
            return 1;  // Are duplicate
        }
        hash_set_add(set, nums[i]);
    }
    
    return 0;  // Nu are duplicate
}
```

### 4. Single Number

Găsește elementul care apare o singură dată (restul apar de două ori).

```java
public static int single_number(int* nums, int numsSize) {
    HashSet* set = hash_set_create();
    
    for (int i = 0; i < numsSize; i++) {
        if (hash_set_contains(set, nums[i])) {
            hash_set_remove(set, nums[i]);
        } else {
            hash_set_add(set, nums[i]);
        }
    }
    
    // Returnează singurul element rămas
    for (int i = 0; i < SET_SIZE; i++) {
        if (set.sizes[i] > 0) {
            return set.buckets[i][0];
        }
    }
    
    return -1;
}
```

### 5. Missing Number

Găsește numărul lipsă dintr-un array cu numere de la 0 la n.

```java
public static int missing_number(int* nums, int numsSize) {
    HashSet* set = hash_set_create();
    
    // Adaugă toate numerele
    for (int i = 0; i < numsSize; i++) {
        hash_set_add(set, nums[i]);
    }
    
    // Caută numărul lipsă
    for (int i = 0; i <= numsSize; i++) {
        if (!hash_set_contains(set, i)) {
            return i;
        }
    }
    
    return -1;
}
```

### Complexitate

- **Intersection**: O(n + m) timp, O(min(n, m)) spațiu
- **Happy Number**: O(log n) iterații, O(log n) spațiu
- **Contains Duplicate**: O(n) timp, O(n) spațiu
- **Single Number**: O(n) timp, O(n) spațiu
- **Missing Number**: O(n) timp, O(n) spațiu

### Exemple din Viața Reală

1. **Intersection**: Găsește prieteni comuni
2. **Happy number**: Verifică proprietăți matematice
3. **Contains duplicate**: Validare date
4. **Single number**: Găsește element unic
5. **Missing number**: Detectează erori în secvențe

## 🎯 Concepte Cheie

1. **Set pentru tracking**: Ține evidența elementelor
2. **O(1) contains**: Verificare rapidă
3. **Eficient**: Optim pentru multe probleme
4. **Simplu**: Cod clar și ușor de înțeles

## 📝 Exemple Practice

```java
// Găsește toate numerele care apar exact k ori
public static void numere_frecventa_k(int[] arr, int n, int k, int[] rezultat, int* count) {
    int[] frecventa = {0};
    *count = 0;
    
    // Numără frecvențele
    for (int i = 0; i < n; i++) {
        frecventa[arr[i] + 5000]++;
    }
    
    // Găsește numerele cu frecvență k
    for (int i = 0; i < 10000; i++) {
        if (frecventa[i] == k) {
            rezultat[(*count)++] = i - 5000;
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Set - Duplicate Detection (Day 74)
- Concepte următoare: Binary Tree - Introducere Structură (Day 76)

## 💻 Probleme LeetCode

- [Intersection of Two Arrays](https://leetcode.com/problems/intersection-of-two-arrays/)
- [Happy Number](https://leetcode.com/problems/happy-number/)
- [Single Number](https://leetcode.com/problems/single-number/)
