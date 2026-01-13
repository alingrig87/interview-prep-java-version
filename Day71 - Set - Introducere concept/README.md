import java.util.ArrayList;
import java.util.Arrays;

# Day 71 - Set: Introducere Concept

## 📚 Teorie

### Ce este un Set?

Un **Set** este o structură de date care stochează elemente unice, fără duplicate, și permite verificare rapidă a apartenenței.

### Analogie din Viața Reală

Imaginează-ți o **colecție de timbre unice**:
- Fiecare timbru apare o singură dată
- Poți verifica rapid dacă ai un timbru specific
- Poți adăuga timbre noi (dacă nu le ai deja)
- Rezultatul: colecție organizată fără duplicate

### Operații Principale

1. **Add**: Adaugă un element (dacă nu există deja)
2. **Remove**: Elimină un element
3. **Contains**: Verifică dacă un element există
4. **Size**: Returnează numărul de elemente
5. **Union**: Combină două set-uri
6. **Intersection**: Găsește elementele comune
7. **Difference**: Găsește diferența

### Caracteristici

- **Elemente unice**: Nu permite duplicate
- **Verificare rapidă**: O(1) pentru contains
- **Fără ordine**: Elementele nu sunt ordonate (în general)
- **Implementare**: De obicei cu hash table

### Exemple din Viața Reală

1. **Colecție timbre**: Fiecare timbru apare o dată
2. **Listă prieteni**: Fiecare prieten apare o dată
3. **Tag-uri unice**: Fiecare tag apare o dată
4. **ID-uri unice**: Fiecare ID apare o dată

### Avantaje

- ✅ Verificare rapidă O(1) pentru contains
- ✅ Garantă elemente unice
- ✅ Operații de set eficiente
- ✅ Simplu de folosit

### Dezavantaje

- ❌ Nu menține ordinea (în general)
- ❌ Nu permite duplicate
- ❌ Memorie suplimentară pentru hash table

### Când să Folosești Set

✅ **Folosește când**:
- Ai nevoie de elemente unice
- Verificare frecventă a apartenenței
- Operații de set (union, intersection)
- Eliminare duplicate

## 🎯 Concepte Cheie

1. **Elemente unice**: Fără duplicate
2. **Hash table**: Implementare eficientă
3. **O(1) contains**: Verificare rapidă
4. **Set operations**: Union, intersection, difference

## 📝 Exemple Practice

```java
// Exemplu simplu de utilizare
// Add: Adaugă element (dacă nu există)
// Contains: Verifică existență
// Remove: Elimină element
```

## 🔗 Legături

- Concepte anterioare: Hash Table - Probleme Complexe (Day 70)
- Concepte următoare: Set - Implementare cu Hash Table (Day 72)

## 💻 Probleme LeetCode

- [Design HashSet](https://leetcode.com/problems/design-hashset/)
- [Contains Duplicate](https://leetcode.com/problems/contains-duplicate/)
