# Day 11 - Arrays: Two Pointers - Introducere

## 📚 Teorie

### Ce este Tehnica Two Pointers?

**Two Pointers** este o tehnică de algoritm care folosește doi indici (pointeri) care se mișcă prin array în moduri diferite pentru a rezolva probleme eficient, adesea reducând complexitatea de la O(n²) la O(n).

### Analogie din Viața Reală

Imaginează-ți că ai **două persoane la capetele opuse ale unei cozi**:
- O persoană începe de la început, alta de la sfârșit
- Se mișcă una către alta
- Compară sau procesează elementele pe măsură ce se întâlnesc
- Rezultatul: procesare eficientă a întregului array într-o singură parcurgere

### Tipuri de Two Pointers

#### 1. Pointers care se mișcă în direcții opuse

```java
public static int two_pointers_opuse(int[] arr, int n) {
    int stanga = 0;
    int dreapta = n - 1;
    
    while (stanga < dreapta) {
        // Procesează arr[stanga] și arr[dreapta]
        // Mută pointerii către centru
        stanga++;
        dreapta--;
    }
}
```

#### 2. Pointers care se mișcă în aceeași direcție (fast & slow)

```java
public static int two_pointers_aceeasi_directie(int[] arr, int n) {
    int slow = 0;
    int fast = 0;
    
    while (fast < n) {
        // Procesează elementele
        if (conditie) {
            arr[slow] = arr[fast];
            slow++;
        }
        fast++;
    }
}
```

### Exemple din Viața Reală

1. **Verificare palindrom**: Două persoane citesc un cuvânt de la capete opuse
2. **Găsire perechi**: Două oameni caută un obiect, unul de la început, altul de la sfârșit
3. **Filtrare elemente**: Un pointer "slow" păstrează poziția, altul "fast" caută elemente valide
4. **Merge două liste**: Compară elemente din două liste sortate folosind doi pointeri

### Avantaje

- ✅ Reduce complexitatea de la O(n²) la O(n)
- ✅ Eficient în spațiu (O(1) memorie suplimentară)
- ✅ Simplu de implementat
- ✅ Optim pentru array-uri sortate

### Când să Folosești Two Pointers

✅ **Folosește când**:
- Array-ul este sortat
- Cauți perechi sau tripleți
- Vrei să elimini duplicate
- Vrei să inversezi sau să rearanjezi elemente

## 🎯 Concepte Cheie

1. **Doi indici**: Folosește doi pointeri în loc de bucle imbricate
2. **Mișcare coordonată**: Pointerii se mișcă în moduri coordonate
3. **O(n) complexitate**: O singură parcurgere prin array
4. **Eficient**: Reduce timpul și spațiul necesar

## 📝 Exemple Practice

```java
// Inversare array folosind two pointers
public static void inverseaza(int[] arr, int n) {
    int stanga = 0, dreapta = n - 1;
    while (stanga < dreapta) {
        int temp = arr[stanga];
        arr[stanga] = arr[dreapta];
        arr[dreapta] = temp;
        stanga++;
        dreapta--;
    }
}
```

## 🔗 Legături

- Concepte anterioare: Căutare Binară (Day 10)
- Concepte următoare: Two Pointers - Sumă Țintă (Day 12)

## 💻 Probleme LeetCode

- [Two Sum](https://leetcode.com/problems/two-sum/)
- [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/)
- [Reverse String](https://leetcode.com/problems/reverse-string/)
