# Probleme LeetCode - Day 128: Heap - Merge K Sorted Arrays

## 🎯 Problema Recomandată: Merge k Sorted Lists (LeetCode 23)

### 📖 Descrierea Problemei
Fuzionează k liste sortate într-una singură sortată (folosind Min Heap).

**Exemplu:**
- Input: `lists = [[1,4,5],[1,3,4],[2,6]]`
- Output: `[1,1,2,3,4,4,5,6]`

### 🌍 Paralele cu Viața Reală

**Analogia: Fuzionare k liste de clienți sortate**

Ai k liste de clienți sortate alfabetic și vrei să le combini într-o singură listă sortată.

**Cum ai rezolva problema reală:**
1. Ai liste: Lista1 = [1, 4, 5], Lista2 = [1, 3, 4], Lista3 = [2, 6]
2. Folosești Min Heap pentru a menține primul element nevizitat din fiecare listă:
   - Adaugi primele elemente din fiecare listă în heap
   - La fiecare pas, elimini minimul și adaugi următorul element din lista corespunzătoare
3. Continuă până când toate listele sunt epuizate

**Exemplu concret:**
- Heap: [1 (lista1), 1 (lista2), 2 (lista3)]
- Elimină 1 (lista1), adaugă 4 → [1 (lista2), 2 (lista3), 4 (lista1)]
- Elimină 1 (lista2), adaugă 3 → [2 (lista3), 3 (lista2), 4 (lista1)]
- Continuă...

### 💡 Hinturi pentru Cod

1. **Folosește Min Heap**:
   - Heap păstrează (valoare, index_listă, index_element)
   - Adaugă primul element din fiecare listă
   - Cât timp heap-ul nu este gol:
     - Elimină minimul și adaugă-l la rezultat
     - Adaugă următorul element din lista corespunzătoare (dacă există)

**Complexitate:** O(n log k) timp, O(k) spațiu, unde n = total elemente, k = număr liste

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
1. Similar cu Merge k Sorted Lists, dar pentru perechi
2. Folosești Min Heap pentru a găsi perechile cu suma minimă

### 💡 Hinturi pentru Cod

1. **Folosește Min Heap**:
   - Heap păstrează (sumă, index1, index2)
   - Adaugă primele perechi (0,0), (0,1), etc.
   - Elimină k perechi cu suma minimă

**Complexitate:** O(k log k) timp, O(k) spațiu
