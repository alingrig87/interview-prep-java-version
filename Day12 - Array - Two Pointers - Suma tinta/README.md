# Day 12 - Arrays: Two Pointers - Sumă Țintă

## 📚 Teorie

### Problema Sumă Țintă

Găsește două elemente într-un array sortat care adunate dau o sumă țintă specificată.

### Analogie din Viața Reală

Imaginează-ți că cauți **două produse în magazin** care împreună costă exact bugetul tău:
- Ai un catalog sortat după preț
- Începi de la produsul cel mai ieftin și cel mai scump
- Dacă suma este prea mică, treci la un produs mai scump
- Dacă suma este prea mare, treci la un produs mai ieftin
- Rezultatul: găsești rapid perechea perfectă

### Algoritm

```java
int* two_sum_sortat(int[] arr, int n, int target, int[] rezultat) {
    int stanga = 0;
    int dreapta = n - 1;
    
    while (stanga < dreapta) {
        int suma = arr[stanga] + arr[dreapta];
        
        if (suma == target) {
            rezultat[0] = stanga;
            rezultat[1] = dreapta;
            return rezultat;
        } else if (suma < target) {
            stanga++;  // Trebuie o sumă mai mare
        } else {
            dreapta--;  // Trebuie o sumă mai mică
        }
    }
    
    rezultat[0] = -1;
    rezultat[1] = -1;
    return rezultat;
}
```

### Cum Funcționează

1. **Pointeri la capete**: Un pointer la început, altul la sfârșit
2. **Calculează suma**: Adună elementele la pozițiile pointerilor
3. **Compară cu ținta**: 
   - Dacă suma = target → găsit!
   - Dacă suma < target → mută pointerul stâng (sumă mai mare)
   - Dacă suma > target → mută pointerul drept (sumă mai mică)
4. **Repetă**: Până găsești perechea sau pointerii se întâlnesc

### Exemplu Pas cu Pas

```
Array sortat: [2, 7, 11, 15]
Target: 9

Iterația 1: stanga=0 (2), dreapta=3 (15), suma=17 > 9
  → dreapta = 2

Iterația 2: stanga=0 (2), dreapta=2 (11), suma=13 > 9
  → dreapta = 1

Iterația 3: stanga=0 (2), dreapta=1 (7), suma=9 = 9 ✅
  → GĂSIT! [0, 1]
```

### Complexitate

- **Timp**: O(n) - o singură parcurgere
- **Spațiu**: O(1) - doar doi pointeri

### De Ce Funcționează?

Pentru că array-ul este sortat:
- Dacă suma este prea mică, știm că toate elementele din stânga sunt și ele prea mici
- Dacă suma este prea mare, știm că toate elementele din dreapta sunt și ele prea mari
- Putem elimina sigur jumătate din posibilități la fiecare pas

### Exemple din Viața Reală

1. **Găsire perechi de prețuri**: Două produse care împreună costă exact bugetul
2. **Planificare vacanță**: Două destinații care împreună costă exact bugetul
3. **Investiții**: Două acțiuni care împreună valorează o sumă țintă
4. **Dietă**: Două alimente care împreună au exact caloriile necesare

### Variante

#### Găsește toate perechile

```java
public static void toate_perechile(int[] arr, int n, int target) {
    int stanga = 0, dreapta = n - 1;
    
    while (stanga < dreapta) {
        int suma = arr[stanga] + arr[dreapta];
        
        if (suma == target) {
            System.out.println("Pereche: [%d, %d]\n" + stanga, dreapta);
            stanga++;
            dreapta--;
        } else if (suma < target) {
            stanga++;
        } else {
            dreapta--;
        }
    }
}
```

#### Three Sum (trei elemente)

```java
public static void three_sum(int[] arr, int n, int target) {
    for (int i = 0; i < n - 2; i++) {
        int stanga = i + 1;
        int dreapta = n - 1;
        
        while (stanga < dreapta) {
            int suma = arr[i] + arr[stanga] + arr[dreapta];
            
            if (suma == target) {
                System.out.println("Triplet: [%d, %d, %d]\n" + i, stanga, dreapta);
                stanga++;
                dreapta--;
            } else if (suma < target) {
                stanga++;
            } else {
                dreapta--;
            }
        }
    }
}
```

## 🎯 Concepte Cheie

1. **Array sortat**: Precondiție esențială
2. **Eliminare sigură**: Putem elimina jumătate din posibilități
3. **O(n) complexitate**: Mult mai rapid decât O(n²) brute force
4. **Doi pointeri**: Unul de la început, altul de la sfârșit

## 📝 Exemple Practice

```java
// Verifică dacă există o pereche
public static int exista_pereche(int[] arr, int n, int target) {
    int stanga = 0, dreapta = n - 1;
    
    while (stanga < dreapta) {
        int suma = arr[stanga] + arr[dreapta];
        if (suma == target) return 1;
        if (suma < target) stanga++;
        else dreapta--;
    }
    
    return 0;
}
```

## 🔗 Legături

- Concepte anterioare: Two Pointers - Introducere (Day 11)
- Concepte următoare: Two Pointers - Eliminare Duplicate (Day 13)

## 💻 Probleme LeetCode

- [Two Sum II](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)
- [3Sum](https://leetcode.com/problems/3sum/)
- [4Sum](https://leetcode.com/problems/4sum/)
