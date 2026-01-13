# Probleme LeetCode - Day 123: Heap - Min Heap Implementare

## 🎯 Problema Recomandată: Kth Smallest Element in a Sorted Matrix (LeetCode 378)

### 📖 Descrierea Problemei
Găsește al k-lea cel mai mic element dintr-o matrice sortată pe linii și coloane (folosind Min Heap).

**Exemplu:**
- Input: `matrix = [[1,5,9],[10,11,13],[12,13,15]]`, `k = 8`
- Output: `13` (al 8-lea cel mai mic element)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire al k-lea cel mai ieftin produs dintr-o matrice sortată**

Ai o matrice de produse sortată pe linii și coloane și vrei să găsești al k-lea cel mai ieftin produs.

**Cum ai rezolva problema reală:**
1. Ai matrice sortată: fiecare linie și coloană este sortată
2. Folosești Min Heap pentru a parcurge matricea eficient:
   - Adaugi primul element din fiecare linie în heap
   - La fiecare pas, elimini minimul și adaugi următorul element din aceeași linie
   - Al k-lea element eliminat este răspunsul

**Exemplu concret:**
- Matrice: [1, 5, 9]
           [10, 11, 13]
           [12, 13, 15]
- Heap: [1, 10, 12]
- Elimină 1, adaugă 5 → [5, 10, 12]
- Elimină 5, adaugă 9 → [9, 10, 12]
- Continuă până la al 8-lea element

### 💡 Hinturi pentru Cod

1. **Folosește Min Heap**:
   - Heap păstrează (valoare, linie, coloană)
   - Adaugă primul element din fiecare linie
   - Pentru k-1 ori: elimină minimul, adaugă următorul element din aceeași linie
   - Al k-lea minim este răspunsul

**Complexitate:** O(k log n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Find K Pairs with Smallest Sums (LeetCode 373)

### 📖 Descrierea Problemei
Găsește cele k perechi cu suma minimă din două array-uri sortate (folosind Min Heap).

**Exemplu:**
- Input: `nums1 = [1,7,11]`, `nums2 = [2,4,6]`, `k = 3`
- Output: `[[1,2],[1,4],[1,6]]` (cele 3 perechi cu suma minimă)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cele k cele mai bune combinații**

Ai două liste de produse sortate și vrei să găsești cele k cele mai bune combinații (sume minime).

**Cum ai rezolva problema reală:**
1. Similar cu problema anterioară, dar pentru perechi
2. Folosești Min Heap pentru a găsi perechile cu suma minimă

### 💡 Hinturi pentru Cod

1. **Folosește Min Heap**:
   - Heap păstrează (sumă, index1, index2)
   - Adaugă primele perechi (0,0), (0,1), etc.
   - Elimină k perechi cu suma minimă

**Complexitate:** O(k log k) timp, O(k) spațiu
