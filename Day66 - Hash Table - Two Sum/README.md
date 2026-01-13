# Day 66 - Hash Table: Two Sum

## 📚 Teorie

### Problema Two Sum

Găsește doi indici astfel încât suma elementelor la acei indici să fie egală cu o valoare țintă.

### Analogie din Viața Reală

Imaginează-ți că **cauți două produse în magazin** care împreună costă exact bugetul tău:
- Ai un buget țintă
- Parcurgi produsele și ții evidența prețurilor văzute
- Când găsești un produs, verifici dacă ai văzut deja unul complementar
- Rezultatul: găsești rapid perechea perfectă

### Algoritm cu Hash Table

```java
int* two_sum(int* nums, int numsSize, int target, int* returnSize) {
    // Hash map: valoare -> index
    int[] hash_map;  // Ajustează pentru range-ul valorilor
    for (int i = 0; i < 20001; i++) {
        hash_map[i] = -1;  // -1 = nu există
    }
    
    int* rezultat = (int*)new Node());
    *returnSize = 2;
    
    for (int i = 0; i < numsSize; i++) {
        int complement = target - nums[i];
        
        // Verifică dacă complementul există în hash map
        int complement_index = hash_map[complement + 10000];  // Offset pentru numere negative
        
        if (complement_index != -1) {
            rezultat[0] = complement_index;
            rezultat[1] = i;
            return rezultat;
        }
        
        // Adaugă elementul curent în hash map
        hash_map[nums[i] + 10000] = i;
    }
    
    // Nu s-a găsit
    *returnSize = 0;
    return null;
}
```

### Cum Funcționează

```
Array: [2, 7, 11, 15]
Target: 9

i=0: nums[0]=2, complement=7
     hash_map[7] nu există → adaugă hash_map[2]=0

i=1: nums[1]=7, complement=2
     hash_map[2]=0 există! → GĂSIT! [0, 1] ✅
```

### Complexitate

- **Timp**: O(n) - o singură parcurgere
- **Spațiu**: O(n) - hash map pentru n elemente

### Variante

#### Two Sum - Sorted Array

```java
int* two_sum_sorted(int* nums, int numsSize, int target, int* returnSize) {
    int stanga = 0, dreapta = numsSize - 1;
    int* rezultat = (int*)new Node());
    *returnSize = 2;
    
    while (stanga < dreapta) {
        int suma = nums[stanga] + nums[dreapta];
        
        if (suma == target) {
            rezultat[0] = stanga;
            rezultat[1] = dreapta;
            return rezultat;
        } else if (suma < target) {
            stanga++;
        } else {
            dreapta--;
        }
    }
    
    *returnSize = 0;
    return null;
}
```

#### Two Sum - All Pairs

```java
public static void two_sum_toate_perechile(int* nums, int numsSize, int target) {
    int[] hash_map;
    for (int i = 0; i < 20001; i++) {
        hash_map[i] = -1;
    }
    
    for (int i = 0; i < numsSize; i++) {
        int complement = target - nums[i];
        int complement_index = hash_map[complement + 10000];
        
        if (complement_index != -1) {
            System.out.println("Pereche: [%d, %d]\n" + complement_index, i);
        }
        
        hash_map[nums[i] + 10000] = i;
    }
}
```

#### Two Sum - Closest to Target

```java
int* two_sum_closest(int* nums, int numsSize, int target, int* returnSize) {
    // Sortează array-ul
    qsort(nums, numsSize, sizeof(int), compare_int);
    
    int stanga = 0, dreapta = numsSize - 1;
    int min_diff = INT_MAX;
    int* rezultat = (int*)new Node());
    *returnSize = 2;
    
    while (stanga < dreapta) {
        int suma = nums[stanga] + nums[dreapta];
        int diff = abs(suma - target);
        
        if (diff < min_diff) {
            min_diff = diff;
            rezultat[0] = stanga;
            rezultat[1] = dreapta;
        }
        
        if (suma < target) {
            stanga++;
        } else {
            dreapta--;
        }
    }
    
    return rezultat;
}
```

### Exemple din Viața Reală

1. **Găsire perechi**: Două produse care împreună costă exact bugetul
2. **Matching**: Găsește perechi complementare
3. **Optimizare**: Găsește cea mai bună combinație
4. **Analiză**: Identifică relații între elemente

## 🎯 Concepte Cheie

1. **Hash map pentru lookup**: O(1) căutare a complementului
2. **O(n) timp**: O singură parcurgere
3. **Trade-off spațiu-timp**: Folosește spațiu pentru timp
4. **Complement**: target - element_curent

## 📝 Exemple Practice

```java
// Verifică dacă există o pereche
public static int exista_two_sum(int* nums, int numsSize, int target) {
    int[] hash_map;
    for (int i = 0; i < 20001; i++) {
        hash_map[i] = 0;
    }
    
    for (int i = 0; i < numsSize; i++) {
        int complement = target - nums[i];
        if (hash_map[complement + 10000]) {
            return 1;  // Există
        }
        hash_map[nums[i] + 10000] = 1;
    }
    
    return 0;  // Nu există
}
```

## 🔗 Legături

- Concepte anterioare: Hash Table - Implementare Simplă (Day 65)
- Concepte următoare: Hash Table - Frequency Counting (Day 67)

## 💻 Probleme LeetCode

- [Two Sum](https://leetcode.com/problems/two-sum/)
- [Two Sum II - Input array is sorted](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)
- [3Sum](https://leetcode.com/problems/3sum/)
