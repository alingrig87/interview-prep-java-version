# Day 13 - Arrays: Two Pointers - Eliminare Duplicate

## 📚 Teorie

### Problema Eliminare Duplicate

Elimină duplicatele dintr-un array sortat, păstrând doar o singură copie a fiecărui element unic.

### Analogie din Viața Reală

Imaginează-ți că ai **două cutii de cărți**:
- O cutie conține toate cărțile (inclusiv duplicate)
- O altă cutie goală pentru cărțile unice
- Parcurgi prima cutie și pui fiecare carte nouă în a doua cutie
- Ignori cărțile pe care le-ai văzut deja
- Rezultatul: o cutie cu doar cărți unice

### Algoritm cu Two Pointers

```java
public static int elimina_duplicate(int[] arr, int n) {
    if (n == 0) return 0;
    
    int slow = 0;  // Pointer pentru poziția următorului element unic
    
    // Fast pointer parcurge tot array-ul
    for (int fast = 1; fast < n; fast++) {
        // Dacă găsim un element diferit, îl adăugăm
        if (arr[fast] != arr[slow]) {
            slow++;
            arr[slow] = arr[fast];
        }
    }
    
    return slow + 1;  // Numărul de elemente unice
}
```

### Cum Funcționează

1. **Slow pointer**: Menține poziția unde urmează să punem următorul element unic
2. **Fast pointer**: Parcurge tot array-ul căutând elemente noi
3. **Comparare**: Când găsește un element diferit, îl mută la poziția slow
4. **Rezultat**: Primele (slow + 1) elemente sunt unice

### Exemplu Pas cu Pas

```
Array sortat: [1, 1, 2, 2, 2, 3, 4, 4, 5]

slow=0, fast=1: arr[1]=1 == arr[0]=1 → skip
slow=0, fast=2: arr[2]=2 != arr[0]=1 → slow=1, arr[1]=2
slow=1, fast=3: arr[3]=2 == arr[1]=2 → skip
slow=1, fast=4: arr[4]=2 == arr[1]=2 → skip
slow=1, fast=5: arr[5]=3 != arr[1]=2 → slow=2, arr[2]=3
slow=2, fast=6: arr[6]=4 != arr[2]=3 → slow=3, arr[3]=4
slow=3, fast=7: arr[7]=4 == arr[3]=4 → skip
slow=3, fast=8: arr[8]=5 != arr[3]=4 → slow=4, arr[4]=5

Rezultat: [1, 2, 3, 4, 5] - 5 elemente unice
```

### Complexitate

- **Timp**: O(n) - o singură parcurgere
- **Spațiu**: O(1) - modifică array-ul în loc

### Exemple din Viața Reală

1. **Curățare listă contacte**: Elimini numerele duplicate din agenda telefonică
2. **Organizare produse**: Elimini produsele duplicate din inventar
3. **Curățare playlist**: Elimini melodiile duplicate dintr-o playlist
4. **Deduplicare date**: Elimini înregistrările duplicate dintr-o bază de date

### Variante

#### Elimină duplicate, permite maximum k apariții

```java
public static int elimina_duplicate_k(int[] arr, int n, int k) {
    if (n <= k) return n;
    
    int slow = k;  // Primele k elemente sunt deja ok
    
    for (int fast = k; fast < n; fast++) {
        // Verifică dacă elementul este diferit de cel de la poziția slow-k
        if (arr[fast] != arr[slow - k]) {
            arr[slow] = arr[fast];
            slow++;
        }
    }
    
    return slow;
}
```

#### Elimină toate duplicatele (nu lasă niciunul)

```java
public static int elimina_toate_duplicatele(int[] arr, int n) {
    int write = 0;
    
    for (int read = 0; read < n; read++) {
        // Verifică dacă elementul curent este duplicat
        int este_duplicat = 0;
        
        // Verifică în partea deja procesată
        for (int i = 0; i < write; i++) {
            if (arr[i] == arr[read]) {
                este_duplicat = 1;
                break;
            }
        }
        
        // Dacă nu este duplicat, îl adăugăm
        if (!este_duplicat) {
            arr[write] = arr[read];
            write++;
        }
    }
    
    return write;
}
```

## 🎯 Concepte Cheie

1. **Slow & Fast pointers**: Slow păstrează poziția, fast caută elemente noi
2. **Array sortat**: Precondiție pentru eficiență maximă
3. **In-place**: Modifică array-ul original fără memorie suplimentară
4. **O(n) complexitate**: O singură parcurgere prin array

## 📝 Exemple Practice

```java
// Verifică dacă array-ul are duplicate
public static int are_duplicate(int[] arr, int n) {
    for (int i = 0; i < n - 1; i++) {
        if (arr[i] == arr[i + 1]) {
            return 1;  // Are duplicate
        }
    }
    return 0;  // Nu are duplicate
}
```

## 🔗 Legături

- Concepte anterioare: Two Pointers - Sumă Țintă (Day 12)
- Concepte următoare: Two Pointers - Validare Palindrom (Day 14)

## 💻 Probleme LeetCode

- [Remove Duplicates from Sorted Array](https://leetcode.com/problems/remove-duplicates-from-sorted-array/)
- [Remove Duplicates from Sorted Array II](https://leetcode.com/problems/remove-duplicates-from-sorted-array-ii/)
