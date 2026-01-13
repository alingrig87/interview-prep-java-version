# Day 10 - Arrays: Căutare Binară

## 📚 Teorie

### Ce este Căutarea Binară?

**Căutarea binară** (Binary Search) este un algoritm eficient de căutare care funcționează doar pe array-uri **sortate**. Algoritmul compară elementul țintă cu elementul din mijlocul array-ului și elimină jumătate din spațiul de căutare la fiecare iterație.

### Analogie din Viața Reală

Imaginează-ți că cauți un **cuvânt într-un dicționar**:
- Deschizi dicționarul la mijloc
- Verifici dacă cuvântul este înainte sau după pagina curentă
- Elimini jumătate din dicționar
- Repetă procesul cu jumătatea rămasă
- Rezultatul: găsești cuvântul mult mai rapid decât parcurgerea pagină cu pagină

### Algoritm Iterativ

```java
public static int binary_search(int[] arr, int n, int target) {
    int stanga = 0;
    int dreapta = n - 1;
    
    while (stanga <= dreapta) {
        int mijloc = stanga + (dreapta - stanga) / 2;
        
        // Verifică dacă target-ul este la mijloc
        if (arr[mijloc] == target) {
            return mijloc;
        }
        
        // Dacă target-ul este mai mic, ignoră jumătatea dreaptă
        if (arr[mijloc] > target) {
            dreapta = mijloc - 1;
        }
        // Dacă target-ul este mai mare, ignoră jumătatea stângă
        else {
            stanga = mijloc + 1;
        }
    }
    
    // Elementul nu a fost găsit
    return -1;
}
```

### Algoritm Recursiv

```java
public static int binary_search_recursiv(int[] arr, int stanga, int dreapta, int target) {
    if (stanga > dreapta) {
        return -1;  // Nu s-a găsit
    }
    
    int mijloc = stanga + (dreapta - stanga) / 2;
    
    if (arr[mijloc] == target) {
        return mijloc;
    }
    
    if (arr[mijloc] > target) {
        return binary_search_recursiv(arr, stanga, mijloc - 1, target);
    } else {
        return binary_search_recursiv(arr, mijloc + 1, dreapta, target);
    }
}
```

### Cum Funcționează

1. **Compară cu mijlocul**: Verifică elementul din mijlocul array-ului
2. **Elimină jumătate**: Dacă target-ul este mai mic, caută în stânga; dacă este mai mare, caută în dreapta
3. **Repetă**: Continuă procesul pe jumătatea rămasă
4. **Găsește sau nu**: Returnează poziția sau -1 dacă nu există

### Exemplu Pas cu Pas

```
Array sortat: [2, 5, 8, 12, 16, 23, 38, 45, 67, 77, 82]
Căutăm: 23

Iterația 1: mijloc = 5, arr[5] = 23 ✅ GĂSIT!

Dacă căutăm 16:
Iterația 1: mijloc = 5, arr[5] = 23 > 16 → caută stânga [2, 5, 8, 12, 16]
Iterația 2: mijloc = 2, arr[2] = 8 < 16 → caută dreapta [12, 16]
Iterația 3: mijloc = 3, arr[3] = 12 < 16 → caută dreapta [16]
Iterația 4: mijloc = 4, arr[4] = 16 ✅ GĂSIT!
```

### Complexitate

- **Timp Best Case**: O(1) - elementul este la mijloc
- **Timp Average Case**: O(log n)
- **Timp Worst Case**: O(log n) - trebuie să elimini toate jumătățile
- **Spațiu Iterativ**: O(1)
- **Spațiu Recursiv**: O(log n) - stivă de recursivitate

### De Ce O(log n)?

La fiecare iterație, eliminăm jumătate din elemente:
- n elemente → n/2 → n/4 → n/8 → ... → 1
- Numărul de iterații = log₂(n)

### Exemple din Viața Reală

1. **Căutare în dicționar**: Elimini jumătate din pagini la fiecare deschidere
2. **Ghicire număr**: "Gândește-te la un număr între 1-100" - strategia optimă
3. **Căutare telefon**: Cauți un nume în agenda sortată alfabetic
4. **Căutare produs**: Găsești un produs în catalogul sortat după preț

### Când să Folosești Căutarea Binară

✅ **Folosește când**:
- Array-ul este sortat
- Ai nevoie de căutare rapidă
- Cauți de multe ori în același array
- Array-ul este mare

❌ **Nu folosi când**:
- Array-ul nu este sortat (sortarea costă O(n log n))
- Cauți o singură dată (căutarea liniară este suficientă)
- Array-ul este foarte mic

### Variante Utile

#### Găsește Prima Apariție

```java
public static int binary_search_first(int[] arr, int n, int target) {
    int stanga = 0, dreapta = n - 1;
    int rezultat = -1;
    
    while (stanga <= dreapta) {
        int mijloc = stanga + (dreapta - stanga) / 2;
        
        if (arr[mijloc] == target) {
            rezultat = mijloc;
            dreapta = mijloc - 1;  // Continuă să cauți în stânga
        } else if (arr[mijloc] < target) {
            stanga = mijloc + 1;
        } else {
            dreapta = mijloc - 1;
        }
    }
    
    return rezultat;
}
```

#### Găsește Ultima Apariție

```java
public static int binary_search_last(int[] arr, int n, int target) {
    int stanga = 0, dreapta = n - 1;
    int rezultat = -1;
    
    while (stanga <= dreapta) {
        int mijloc = stanga + (dreapta - stanga) / 2;
        
        if (arr[mijloc] == target) {
            rezultat = mijloc;
            stanga = mijloc + 1;  // Continuă să cauți în dreapta
        } else if (arr[mijloc] < target) {
            stanga = mijloc + 1;
        } else {
            dreapta = mijloc - 1;
        }
    }
    
    return rezultat;
}
```

## 🎯 Concepte Cheie

1. **Array sortat**: Precondiție esențială pentru căutarea binară
2. **Eliminare jumătate**: La fiecare iterație eliminăm 50% din spațiul de căutare
3. **O(log n)**: Complexitate logaritmică - foarte eficient
4. **Divide and Conquer**: Împarte problema în subprobleme mai mici

## 📝 Exemple Practice

```java
// Verifică dacă un element există
public static int exista(int[] arr, int n, int target) {
    return binary_search(arr, n, target) != -1;
}

// Găsește cel mai mic element >= target
public static int lower_bound(int[] arr, int n, int target) {
    int stanga = 0, dreapta = n - 1;
    int rezultat = n;
    
    while (stanga <= dreapta) {
        int mijloc = stanga + (dreapta - stanga) / 2;
        if (arr[mijloc] >= target) {
            rezultat = mijloc;
            dreapta = mijloc - 1;
        } else {
            stanga = mijloc + 1;
        }
    }
    
    return rezultat;
}
```

## 🔗 Legături

- Concepte anterioare: Comparație Algoritmi Sortare (Day 09)
- Concepte următoare: Two Pointers - Introducere (Day 11)

## 💻 Probleme LeetCode

- [Binary Search](https://leetcode.com/problems/binary-search/)
- [Search Insert Position](https://leetcode.com/problems/search-insert-position/)
- [Find First and Last Position](https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/)
