# Day 171 - Greedy: Introducere Concept

## 📚 Teorie

### Ce este Algoritmul Greedy?

Un **algoritm greedy** face întotdeauna alegerea care pare cea mai bună la momentul curent, fără să se gândească la consecințele viitoare.

### Analogie din Viața Reală

Imaginează-ți că **mănânci prăjiturile**:
- La fiecare pas, alegi cea mai mare prăjitură disponibilă
- Nu te gândești la viitor
- Rezultatul: satisfacție imediată (dar nu neapărat optimă)

### Proprietăți

1. **Greedy Choice Property**: Alegerea greedy este întotdeauna parte din soluția optimă
2. **Optimal Substructure**: Subproblema rămasă este similară cu problema originală

### Când Funcționează

✅ **Funcționează când**:
- Problema are greedy choice property
- Problema are optimal substructure
- Soluția greedy este întotdeauna optimă

❌ **Nu funcționează când**:
- Alegerea greedy nu duce la soluție optimă
- Necesită planificare pe termen lung

### Avantaje

- ✅ Simplu de implementat
- ✅ Eficient (O(n log n) sau O(n))
- ✅ Intuitiv

### Dezavantaje

- ❌ Nu funcționează pentru toate problemele
- ❌ Poate da soluții suboptimale
- ❌ Trebuie dovedit că funcționează

### Exemple din Viața Reală

1. **Activity Selection**: Alege activități care nu se suprapun
2. **Coin Change (greedy)**: Alege moneda cea mai mare
3. **Huffman Coding**: Codare optimă
4. **MST**: Minimum Spanning Tree

## 🎯 Concepte Cheie

1. **Greedy choice**: Alege mereu optimul local
2. **Optimal substructure**: Subproblema este similară
3. **Simplu**: Ușor de implementat
4. **Eficient**: O(n log n) sau O(n)

## 📝 Exemple Practice

```java
// Exemplu simplu: Maximum Element
public static int find_max_greedy(int* array, int n) {
    int max = array[0];
    for (int i = 1; i < n; i++) {
        if (array[i] > max) {
            max = array[i];  // Greedy: alege maximul curent
        }
    }
    return max;
}
```

## 🔗 Legături

- Concepte anterioare: DP - Probleme Mixte DP (Day 170)
- Concepte următoare: Greedy - Activity Selection (Day 172)

## 💻 Probleme LeetCode

- [Greedy Tag](https://leetcode.com/tag/greedy/)
