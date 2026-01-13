# Probleme LeetCode - Day 28: Array - Probleme cu Frecvențe

## 🎯 Problema Recomandată: Top K Frequent Elements (LeetCode 347)

### 📖 Descrierea Problemei
Găsește cele k elemente cele mai frecvente dintr-un array.

**Exemplu:**
- Input: `nums = [1,1,1,2,2,3]`, `k = 2`
- Output: `[1,2]` (1 apare de 3 ori, 2 apare de 2 ori)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire produsele cele mai vândute**

Ai un magazin și vrei să găsești cele k produse cele mai vândute (cele cu cele mai multe vânzări).

**Cum ai rezolva problema reală:**
1. Ai o listă de produse vândute: [Produs1, Produs1, Produs1, Produs2, Produs2, Produs3]
2. Numără frecvența fiecărui produs:
   - Produs1: 3 vânzări
   - Produs2: 2 vânzări
   - Produs3: 1 vânzare
3. Sortează produsele după frecvență (descrescător)
4. Ia primele k produse

**Exemplu concret:**
- Produse: [1, 1, 1, 2, 2, 3], k = 2
- Frecvențe: {1: 3, 2: 2, 3: 1}
- Sortat după frecvență: [1, 2, 3]
- Primele k: [1, 2]

### 💡 Hinturi pentru Cod

1. **Folosește Hash Map pentru frecvențe**:
   - Parcurge array-ul și numără frecvențele
   - Sortează elementele după frecvență (descrescător)
   - Ia primele k elemente
2. **Optimizare** (mai târziu vei învăța Heap):
   - Folosește Min Heap de dimensiune k pentru a menține cele k cele mai frecvente

**Complexitate:** O(n log n) timp cu sortare, O(n) spațiu

---

## 🎯 Problema Suplimentară: Find All Duplicates in an Array (LeetCode 442)

### 📖 Descrierea Problemei
Găsește toate duplicatele dintr-un array unde fiecare element apare de 1 sau 2 ori.

**Exemplu:**
- Input: `nums = [4,3,2,7,8,2,3,1]`
- Output: `[2,3]` (elementele care apar de 2 ori)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire produse duplicate în inventar**

Ai un inventar cu produse numerotate de la 1 la n, dar unele produse apar de două ori (duplicate). Vrei să găsești toate produsele duplicate.

**Cum ai rezolva problema reală:**
1. Ai produse: [4, 3, 2, 7, 8, 2, 3, 1]
2. Metoda 1 - Hash Map:
   - Numără frecvențele
   - Găsește elementele cu frecvență = 2
3. Metoda 2 - Marking (fără spațiu extra):
   - Folosește semnul elementelor pentru a marca elementele văzute
   - Dacă un element este deja marcat, este duplicat

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Hash Map**:
   - Numără frecvențele
   - Returnează elementele cu frecvență = 2
2. **Metoda 2 - Marking**:
   - Pentru fiecare element, folosește `abs(nums[i]) - 1` ca index
   - Dacă `nums[index]` este negativ, elementul este duplicat
   - Altfel, marchează-l negativ

**Complexitate:** O(n) timp, O(1) spațiu cu marking
