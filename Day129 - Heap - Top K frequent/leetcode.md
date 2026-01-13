# Probleme LeetCode - Day 129: Heap - Top K Frequent

## 🎯 Problema Recomandată: Top K Frequent Elements (LeetCode 347)

### 📖 Descrierea Problemei
Găsește cele k elemente cele mai frecvente dintr-un array (folosind Min Heap).

**Exemplu:**
- Input: `nums = [1,1,1,2,2,3]`, `k = 2`
- Output: `[1,2]` (1 apare de 3 ori, 2 apare de 2 ori)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire produsele cele mai vândute**

Ai un magazin și vrei să găsești cele k produse cele mai vândute (cele cu cele mai multe vânzări).

**Cum ai rezolva problema reală:**
1. Ai produse: [1, 1, 1, 2, 2, 3]
2. Numără frecvențele folosind hash map: {1: 3, 2: 2, 3: 1}
3. Folosești Min Heap de dimensiune k pentru a păstra cele k cele mai frecvente:
   - Pentru fiecare (element, frecvență):
     - Dacă heap-ul are < k elemente, adaugă (frecvență, element)
     - Altfel, dacă frecvența > minimul din heap, elimină minimul și adaugă noul element
4. Rezultat: elementele din heap

**Exemplu concret:**
- Frecvențe: {1: 3, 2: 2, 3: 1}, k = 2
- Heap: [(3, 1)] → [(3, 1), (2, 2)] → [(3, 1), (2, 2)] (1 < 2)
- Rezultat: [1, 2]

### 💡 Hinturi pentru Cod

1. **Folosește Hash Map + Min Heap**:
   - Numără frecvențele cu hash map
   - Folosești Min Heap de dimensiune k păstrând (frecvență, element)
   - Returnează elementele din heap

**Complexitate:** O(n log k) timp, O(n) spațiu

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
