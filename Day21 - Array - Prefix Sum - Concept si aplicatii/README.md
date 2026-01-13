# Day 21 - Arrays: Prefix Sum - Concept și Aplicații

## 📚 Teorie

### Ce este Prefix Sum?

**Prefix Sum** (Sumă Prefix) este o tehnică care precalculează sumele cumulate ale elementelor unui array, permițând calcularea rapidă a sumei oricărui subarray în O(1) timp după preprocesare.

### Analogie din Viața Reală

Imaginează-ți că ai un **contor de kilometri în mașină**:
- La începutul zilei, contorul arată 0
- Pe măsură ce conduci, contorul se acumulează
- Dacă vrei să știi câți kilometri ai făcut între ora 10 și ora 14, scazi contorul de la ora 10 din contorul de la ora 14
- Nu trebuie să aduni toți kilometrii din nou - doar faci o scădere
- Rezultatul: calcul rapid al distanței pentru orice interval

### Construire Prefix Sum

```java
public static void construieste_prefix_sum(int[] arr, int n, int[] prefix) {
    prefix[0] = arr[0];
    
    for (int i = 1; i < n; i++) {
        prefix[i] = prefix[i - 1] + arr[i];
    }
}
```

### Calculare Sumă Subarray

```java
public static int suma_subarray(int[] prefix, int stanga, int dreapta) {
    if (stanga == 0) {
        return prefix[dreapta];
    }
    return prefix[dreapta] - prefix[stanga - 1];
}
```

### Cum Funcționează

1. **Preprocesare**: Construiește array-ul prefix sum în O(n)
2. **Query**: Calculează suma oricărui subarray în O(1)
3. **Formula**: `suma[i..j] = prefix[j] - prefix[i-1]`

### Exemplu Pas cu Pas

```
Array: [1, 3, 4, 8, 6, 1, 4, 2]

Prefix Sum:
prefix[0] = 1
prefix[1] = 1 + 3 = 4
prefix[2] = 4 + 4 = 8
prefix[3] = 8 + 8 = 16
prefix[4] = 16 + 6 = 22
prefix[5] = 22 + 1 = 23
prefix[6] = 23 + 4 = 27
prefix[7] = 27 + 2 = 29

Prefix Sum Array: [1, 4, 8, 16, 22, 23, 27, 29]

Suma subarray [2..5] (elementele 4, 8, 6, 1):
= prefix[5] - prefix[1]
= 23 - 4
= 19 ✅
```

### Complexitate

- **Preprocesare**: O(n) - o singură parcurgere
- **Query**: O(1) - o simplă scădere
- **Spațiu**: O(n) - array suplimentar pentru prefix sum

### Exemple din Viața Reală

1. **Cont bancar**: Vezi soldul cumulat la fiecare tranzacție
2. **Statistici vânzări**: Vânzări cumulate pe parcursul anului
3. **Analiză trafic**: Trafic cumulat pe parcursul zilei
4. **Scoruri jocuri**: Scor cumulat pe parcursul meciului

### Avantaje

- ✅ Query-uri O(1) pentru sume de subarray-uri
- ✅ Eficient pentru multe query-uri
- ✅ Simplu de implementat
- ✅ Optim pentru probleme de sumă

### Când să Folosești Prefix Sum

✅ **Folosește când**:
- Ai multe query-uri pentru sume de subarray-uri
- Vrei să optimizezi de la O(n) la O(1) per query
- Problema implică sume cumulate
- Ai nevoie de statistici pe intervale

## 🎯 Concepte Cheie

1. **Preprocesare**: Construiește prefix sum o singură dată
2. **Query O(1)**: Calculează suma rapid folosind scădere
3. **Sumă cumulată**: Fiecare element este suma tuturor elementelor anterioare
4. **Optimizare**: Trade-off între spațiu (O(n)) și timp (O(1) query)

## 📝 Exemple Practice

```java
// Găsește dacă există un subarray cu sumă țintă
public static int exista_subarray_suma(int[] arr, int n, int target) {
    int prefix[n];
    construieste_prefix_sum(arr, n, prefix);
    
    // Folosește hash map pentru a găsi rapid
    // Dacă prefix[j] - prefix[i] == target
    // Atunci prefix[j] - target == prefix[i]
    
    // Implementare cu hash map...
    return 0;
}
```

## 🔗 Legături

- Concepte anterioare: Sliding Window - Probleme Complexe (Day 20)
- Concepte următoare: Prefix Sum - Sumă Subarray (Day 22)

## 💻 Probleme LeetCode

- [Range Sum Query - Immutable](https://leetcode.com/problems/range-sum-query-immutable/)
- [Subarray Sum Equals K](https://leetcode.com/problems/subarray-sum-equals-k/)
- [Maximum Size Subarray Sum Equals k](https://leetcode.com/problems/maximum-size-subarray-sum-equals-k/)
