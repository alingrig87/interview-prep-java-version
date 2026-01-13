# Probleme LeetCode - Day 195: Probleme Interviu - Apple Style

## 🎯 Problema Recomandată: Product of Array Except Self (LeetCode 238)

### 📖 Descrierea Problemei
Găsește produsul tuturor elementelor din array, exceptând elementul curent (fără divizare).

**Exemplu:**
- Input: `nums = [1,2,3,4]`
- Output: `[24,12,8,6]` (24=2*3*4, 12=1*3*4, etc.)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul produs fără elementul curent**

Ai un array de numere și vrei să calculezi produsul tuturor elementelor, exceptând elementul curent (fără să folosești divizare).

**Cum ai rezolva problema reală:**
1. Folosești două treceri:
   - Prima trecere (stânga-dreapta): calculează produsul elementelor din stânga
   - A doua trecere (dreapta-stânga): calculează produsul elementelor din dreapta și înmulțește cu produsul din stânga

**Exemplu concret:**
- nums = [1, 2, 3, 4]
- Left products: [1, 1, 2, 6] (produsul elementelor din stânga)
- Right products: [24, 12, 4, 1] (produsul elementelor din dreapta)
- Result: [1*24, 1*12, 2*4, 6*1] = [24, 12, 8, 6]

### 💡 Hinturi pentru Cod

1. **Folosește Două Trecere**:
   - `result[0] = 1`
   - Prima trecere: `result[i] = result[i-1] * nums[i-1]` (produs din stânga)
   - `right = 1`
   - A doua trecere (descrescător): `result[i] *= right`, `right *= nums[i]` (produs din dreapta)
   - Returnează `result`

**Complexitate:** O(n) timp, O(1) spațiu (excluzând array-ul de rezultat)

---

## 🎯 Problema Suplimentară: Trapping Rain Water (LeetCode 42)

### 📖 Descrierea Problemei
Calculează cantitatea de apă prinsă între baraje.

**Exemplu:**
- Input: `height = [0,1,0,2,1,0,1,3,2,1,2,1]`
- Output: `6`

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul apă prinsă între baraje**

Ai baraje de înălțimi diferite și vrei să calculezi câtă apă se poate acumula între ele.

**Cum ai rezolva problema reală:**
1. Folosești Two Pointers sau Stack:
   - Two Pointers: calculează apă prinsă între left_max și right_max
   - Stack: calculează apă prinsă folosind stack pentru baraje

### 💡 Hinturi pentru Cod

1. **Folosește Two Pointers**:
   - `left = 0`, `right = n-1`, `leftMax = 0`, `rightMax = 0`, `water = 0`
   - Cât timp `left < right`:
     - Dacă `height[left] < height[right]`:
       - Dacă `height[left] >= leftMax`: `leftMax = height[left]`
       - Altfel: `water += leftMax - height[left]`
       - `left++`
     - Altfel (similar pentru right)
   - Returnează `water`

**Complexitate:** O(n) timp, O(1) spațiu
