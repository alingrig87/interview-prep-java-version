# Probleme LeetCode - Day 124: Heap - Heapify și Operații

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

## 🎯 Problema Suplimentară: Sort Characters By Frequency (LeetCode 451)

### 📖 Descrierea Problemei
Sortează caracterele dintr-un string după frecvență (descrescător).

**Exemplu:**
- Input: `s = "tree"`
- Output: `"eert"` sau `"eetr"` (e apare de 2 ori, t și r de 1 dată)

### 🌍 Paralele cu Viața Reală

**Analogia: Sortare caractere după frecvență**

Ai un string și vrei să sortezi caracterele astfel încât cele mai frecvente să fie primele.

**Cum ai rezolva problema reală:**
1. Numără frecvențele caracterelor
2. Folosești Max Heap pentru a sorta după frecvență
3. Construiești string-ul rezultat

### 💡 Hinturi pentru Cod

1. **Folosește Hash Map + Max Heap**:
   - Numără frecvențele
   - Adaugă (frecvență, caracter) în Max Heap
   - Construiește string-ul din heap

**Complexitate:** O(n log n) timp, O(n) spațiu
