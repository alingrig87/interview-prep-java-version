# Probleme LeetCode - Day 126: Heap - K Largest Elements

## 🎯 Problema Recomandată: Kth Largest Element in an Array (LeetCode 215)

### 📖 Descrierea Problemei
Găsește al k-lea cel mai mare element dintr-un array nesortat (folosind Min Heap).

**Exemplu:**
- Input: `nums = [3,2,1,5,6,4]`, `k = 2`
- Output: `5` (al doilea cel mai mare element)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire al k-lea cel mai bun produs**

Ai un magazin cu produse și vrei să găsești al k-lea cel mai bun produs (după un criteriu, de exemplu preț).

**Cum ai rezolva problema reală:**
1. Ai produse: [3, 2, 1, 5, 6, 4]
2. Folosești un Min Heap de dimensiune k:
   - Păstrezi doar cele k cele mai mari produse
   - Când heap-ul are k elemente și vine un produs mai mare decât minimul, elimini minimul și adaugi noul produs
3. La sfârșit, minimul din heap este al k-lea cel mai mare

**Exemplu concret:**
- Produse: [3, 2, 1, 5, 6, 4], k = 2
- Heap (min): [3] → [3, 2] → [3, 2] (1 < 3) → [5, 3] (5 > 3) → [6, 5] (6 > 5) → [6, 5] (4 < 5)
- Al 2-lea cel mai mare: 5 (minimul din heap)

### 💡 Hinturi pentru Cod

1. **Folosește Min Heap de Dimensiune k**:
   - Creează un Min Heap
   - Pentru fiecare element:
     - Dacă heap-ul are < k elemente, adaugă elementul
     - Altfel, dacă elementul > minimul din heap, elimină minimul și adaugă elementul
   - Returnează minimul din heap (al k-lea cel mai mare)

**Complexitate:** O(n log k) timp, O(k) spațiu

---

## 🎯 Problema Suplimentară: Top K Frequent Words (LeetCode 692)

### 📖 Descrierea Problemei
Găsește cele k cuvinte cele mai frecvente dintr-un array de cuvinte.

**Exemplu:**
- Input: `words = ["i","love","leetcode","i","love","coding"]`, `k = 2`
- Output: `["i","love"]` (cele 2 cuvinte cele mai frecvente)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cele k cuvinte cele mai folosite**

Ai un text și vrei să găsești cele k cuvinte cele mai frecvente.

**Cum ai rezolva problema reală:**
1. Numără frecvențele cu hash map
2. Folosești Min Heap de dimensiune k pentru a păstra cele k cele mai frecvente
3. La sfârșit, sortează rezultatul (dacă frecvențele sunt egale, sortează lexicografic)

### 💡 Hinturi pentru Cod

1. **Folosește Hash Map + Min Heap**:
   - Numără frecvențele
   - Min Heap păstrează (frecvență, cuvânt) cu comparator personalizat
   - Returnează cuvintele din heap, sortate dacă este necesar

**Complexitate:** O(n log k) timp, O(n) spațiu
