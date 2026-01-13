# Probleme LeetCode - Day 146: Recursion - Arrays Sumă Căutare

## 🎯 Problema Recomandată: Search in Rotated Sorted Array (LeetCode 33) - varianta simplificată

### 📖 Descrierea Problemei
Caută un element într-un array sortat rotit folosind recursie (binary search).

**Exemplu:**
- Input: `nums = [4,5,6,7,0,1,2]`, `target = 0`
- Output: `4` (elementul 0 este la index 4)

### 🌍 Paralele cu Viața Reală

**Analogia: Căutare carte într-o bibliotecă rotită**

Ai o bibliotecă sortată care a fost rotită (de exemplu, cărțile de la sfârșit au fost mutate la început). Vrei să găsești o carte specifică.

**Cum ai rezolva problema reală:**
1. Folosești binary search modificat cu recursie:
   - Găsești mijlocul
   - Verifici dacă partea stângă este sortată sau partea dreaptă
   - Dacă target este în partea sortată, continuă acolo
   - Altfel, continuă în cealaltă parte

**Exemplu concret:**
- Array: [4,5,6,7,0,1,2], target = 0
- Mijloc: 7, stânga [4,5,6] sortată, dreapta [0,1,2] sortată
- 0 < 7 și 0 >= 0 (primul din dreapta) → continuă în dreapta
- Mijloc: 1, 0 < 1 → continuă în stânga
- Găsit: 0

### 💡 Hinturi pentru Cod

1. **Folosește Binary Search Recursiv**:
   - Funcție helper `search(nums, left, right, target)`:
     - Dacă `left > right`, returnează -1
     - `mid = (left + right) / 2`
     - Dacă `nums[mid] == target`, returnează mid
     - Dacă partea stângă este sortată și target este în interval, continuă în stânga
     - Altfel, continuă în dreapta

**Complexitate:** O(log n) timp, O(log n) spațiu

---

## 🎯 Problema Suplimentară: Find Peak Element (LeetCode 162)

### 📖 Descrierea Problemei
Găsește un element vârf într-un array (mai mare decât vecinii) folosind binary search recursiv.

**Exemplu:**
- Input: `nums = [1,2,3,1]`
- Output: `2` (elementul 3 este vârf la index 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire vârf de munte**

Ai o serie de înălțimi și vrei să găsești un vârf (mai înalt decât vecinii).

**Cum ai rezolva problema reală:**
1. Folosești binary search recursiv:
   - Dacă elementul de la mijloc este vârf, returnează-l
   - Dacă elementul din dreapta este mai mare, continuă în dreapta (există vârf acolo)
   - Altfel, continuă în stânga

### 💡 Hinturi pentru Cod

1. **Folosește Binary Search Recursiv**:
   - Verifică dacă mid este vârf
   - Dacă nu, continuă în direcția unde există element mai mare

**Complexitate:** O(log n) timp, O(log n) spațiu
