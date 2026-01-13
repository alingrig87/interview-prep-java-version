# Probleme LeetCode - Day 121: Heap - Introducere Concept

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

## 🎯 Problema Suplimentară: Find Kth Largest (LeetCode 215) - varianta cu Max Heap

### 📖 Descrierea Problemei
Găsește al k-lea cel mai mare element folosind Max Heap.

**Exemplu:**
- Input: `nums = [3,2,1,5,6,4]`, `k = 2`
- Output: `5`

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire al k-lea cel mai bun produs (metodă alternativă)**

Similar cu problema anterioară, dar folosești Max Heap și elimini k-1 elemente.

**Cum ai rezolva problema reală:**
1. Construiește Max Heap cu toate elementele
2. Elimină k-1 elemente (cele mai mari)
3. Al k-lea cel mai mare este rădăcina heap-ului

### 💡 Hinturi pentru Cod

1. **Folosește Max Heap**:
   - Construiește Max Heap cu toate elementele
   - Elimină k-1 elemente (pop)
   - Returnează rădăcina heap-ului

**Complexitate:** O(n + k log n) timp, O(n) spațiu
