# Probleme LeetCode - Day 67: Hash Table - Frequency Counting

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
2. Numără frecvența fiecărui produs folosind hash map:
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
   - Numără frecvențele tuturor elementelor
   - Sortează elementele după frecvență (descrescător)
   - Returnează primele k elemente
2. **Optimizare** (mai târziu vei învăța Heap):
   - Folosește Min Heap de dimensiune k pentru a menține cele k cele mai frecvente

**Complexitate:** O(n log n) timp cu sortare, O(n) spațiu

---

## 🎯 Problema Suplimentară: Find All Anagrams in a String (LeetCode 438)

### 📖 Descrierea Problemei
Găsește toate începuturile de anagrame ale unui pattern într-un string (folosind frequency counting).

**Exemplu:**
- Input: `s = "cbaebabacd"`, `p = "abc"`
- Output: `[0,6]` (anagramele "cba" și "bac" încep la indici 0 și 6)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire secvențe de cărți identice**

Ai o grămadă de cărți și un set de cărți țintă. Vrei să găsești toate secvențele consecutive care conțin exact aceleași cărți ca setul țintă (indiferent de ordine).

**Cum ai rezolva problema reală:**
1. Calculează frecvența caracterelor din pattern
2. Pentru fiecare fereastră de lungime pattern, calculează frecvența caracterelor
3. Dacă frecvențele coincid, fereastra este anagramă

### 💡 Hinturi pentru Cod

1. **Folosește Hash Map pentru frecvențe**:
   - Calculează frecvența caracterelor din pattern
   - Pentru fiecare fereastră, calculează frecvența și compară cu pattern-ul
   - Dacă frecvențele coincid, adaugă indexul de start la rezultat

**Complexitate:** O(n) timp, O(1) spațiu (pentru alfabet fix)
