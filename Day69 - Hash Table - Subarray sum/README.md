# Day 69 - Hash Table: Subarray Sum

## 📚 Teorie

### Probleme cu Subarray Sum

Folosește hash table cu prefix sum pentru a rezolva probleme de sumă subarray eficient.

### Analogie din Viața Reală

Imaginează-ți că **calculezi profitul cumulat**:
- Ai profituri/pierderi zilnice
- Calculezi profitul cumulat până la fiecare zi
- Când vrei să știi profitul între două zile, scazi profitul cumulat de la prima zi din cel de la a doua
- Rezultatul: calcul rapid al profitului pentru orice perioadă

### Subarray Sum Equals K

Găsește numărul de subarray-uri cu sumă egală cu k.

```java
public static int subarray_sum_equals_k(int* nums, int numsSize, int k) {
    int count = 0;
    int prefix_sum = 0;
    int[] hash_map = {0};  // Ajustează pentru range
    
    hash_map[0 + 10000] = 1;  // Suma 0 apare o dată (subarray gol)
    
    for (int i = 0; i < numsSize; i++) {
        prefix_sum += nums[i];
        
        // Dacă (prefix_sum - k) există, am găsit un subarray
        int target = prefix_sum - k;
        if (target + 10000 >= 0 && target + 10000 < 20001) {
            count += hash_map[target + 10000];
        }
        
        // Adaugă prefix_sum curent în hash map
        hash_map[prefix_sum + 10000]++;
    }
    
    return count;
}
```

### Cum Funcționează

```
Array: [1, 1, 1]
K = 2

i=0: prefix_sum=1, target=1-2=-1 → count=0, hash_map[1]=1
i=1: prefix_sum=2, target=2-2=0 → count+=hash_map[0]=1, hash_map[2]=1
i=2: prefix_sum=3, target=3-2=1 → count+=hash_map[1]=1, hash_map[3]=1

Total: 2 subarray-uri ✅
[1,1] și [1,1] (de la index 0-1 și 1-2)
```

### Maximum Size Subarray Sum Equals K

Găsește lungimea maximă a unui subarray cu sumă k.

```java
public static int max_subarray_sum_equals_k(int* nums, int numsSize, int k) {
    int max_len = 0;
    int prefix_sum = 0;
    int[] hash_map;
    
    // Inițializează cu -1 (nu există)
    for (int i = 0; i < 20001; i++) {
        hash_map[i] = -1;
    }
    
    hash_map[0 + 10000] = -1;  // Suma 0 la index -1
    
    for (int i = 0; i < numsSize; i++) {
        prefix_sum += nums[i];
        
        int target = prefix_sum - k;
        
        if (target + 10000 >= 0 && target + 10000 < 20001 && 
            hash_map[target + 10000] != -1) {
            int len = i - hash_map[target + 10000];
            if (len > max_len) {
                max_len = len;
            }
        }
        
        // Salvează prima apariție a acestui prefix_sum
        if (hash_map[prefix_sum + 10000] == -1) {
            hash_map[prefix_sum + 10000] = i;
        }
    }
    
    return max_len;
}
```

### Continuous Subarray Sum

Verifică dacă există un subarray cu sumă multiplu de k.

```java
public static int continuous_subarray_sum(int* nums, int numsSize, int k) {
    int prefix_sum = 0;
    int[] hash_map = {0};  // rest -> index
    hash_map[0] = -1;  // Rest 0 la index -1
    
    for (int i = 0; i < numsSize; i++) {
        prefix_sum += nums[i];
        int rest = prefix_sum % k;
        
        // Dacă restul a mai apărut, există un subarray cu sumă multiplu de k
        if (hash_map[rest] != 0 || (hash_map[rest] == 0 && i > 0)) {
            if (i - hash_map[rest] >= 2) {
                return 1;  // Subarray de lungime >= 2
            }
        } else {
            hash_map[rest] = i;
        }
    }
    
    return 0;
}
```

### Subarray Sum Divisible by K

Găsește numărul de subarray-uri cu sumă divizibilă cu k.

```java
public static int subarray_sum_divisible_k(int* nums, int numsSize, int k) {
    int count = 0;
    int prefix_sum = 0;
    int[] hash_map = {0};
    
    hash_map[0] = 1;  // Rest 0 apare o dată
    
    for (int i = 0; i < numsSize; i++) {
        prefix_sum += nums[i];
        int rest = ((prefix_sum % k) + k) % k;  // Rest pozitiv
        
        count += hash_map[rest];
        hash_map[rest]++;
    }
    
    return count;
}
```

### Complexitate

- **Timp**: O(n) - o singură parcurgere
- **Spațiu**: O(n) - hash map pentru prefix sums

### Exemple din Viața Reală

1. **Subarray sum**: Găsește perioade cu profit țintă
2. **Maximum size**: Găsește cea mai lungă perioadă cu profit țintă
3. **Divisible by k**: Găsește perioade cu profit multiplu
4. **Continuous**: Verifică dacă există perioade valide

## 🎯 Concepte Cheie

1. **Prefix sum**: Suma cumulată până la fiecare index
2. **Hash map pentru prefix sums**: O(1) lookup
3. **Target = prefix_sum - k**: Găsește subarray-uri cu sumă k
4. **O(n) timp**: Eficient pentru array-uri mari

## 📝 Exemple Practice

```java
// Găsește toate subarray-urile cu sumă k
public static void toate_subarray_suma_k(int* nums, int numsSize, int k) {
    int prefix_sum = 0;
    int[] hash_map[100];  // prefix_sum -> lista de indici
    int[] hash_sizes = {0};
    
    hash_map[0 + 10000][hash_sizes[0 + 10000]++] = -1;
    
    for (int i = 0; i < numsSize; i++) {
        prefix_sum += nums[i];
        int target = prefix_sum - k;
        
        if (target + 10000 >= 0 && target + 10000 < 20001) {
            for (int j = 0; j < hash_sizes[target + 10000]; j++) {
                int start = hash_map[target + 10000][j] + 1;
                System.out.println("Subarray [%d..%d]\n" + start, i);
            }
        }
        
        hash_map[prefix_sum + 10000][hash_sizes[prefix_sum + 10000]++] = i;
    }
}
```

## 🔗 Legături

- Concepte anterioare: Hash Table - Grouping Problems (Day 68)
- Concepte următoare: Hash Table - Probleme Complexe (Day 70)

## 💻 Probleme LeetCode

- [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/)
- [Maximum Size Subarray Sum Equals k](https://leetcode.com/problems/maximum-size-subarray-sum-equals-k/)
- [Continuous Subarray Sum](https://leetcode.com/problems/continuous-subarray-sum/)
