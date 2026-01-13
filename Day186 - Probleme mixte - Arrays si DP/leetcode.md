# Probleme LeetCode - Day 186: Probleme Mixte - Arrays și DP

## 🎯 Problema Recomandată: Maximum Product Subarray (LeetCode 152)

### 📖 Descrierea Problemei
Găsește produsul maxim al unui subarray continuu (combină Arrays și DP).

**Exemplu:**
- Input: `nums = [2,3,-2,4]`
- Output: `6` (subarray [2,3] are produsul maxim)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire perioadă cu multiplicare maximă**

Ai un magazin cu profituri/pierderi zilnice și vrei să găsești perioada cu multiplicarea maximă (atenție la numere negative).

**Cum ai rezolva problema reală:**
1. Combină Arrays (parcurgere) cu DP (optimizare):
   - Similar cu Maximum Subarray, dar pentru produs
   - ții minte și minimul (pentru numere negative): `minProd` și `maxProd`
   - Pentru fiecare element: `maxProd = max(nums[i], nums[i] * maxProd, nums[i] * minProd)`
   - `minProd = min(nums[i], nums[i] * maxProd_old, nums[i] * minProd)`

**Exemplu concret:**
- nums = [2, 3, -2, 4]
- maxProd = 2, minProd = 2
- i=1: maxProd = max(3, 3*2, 3*2) = 6, minProd = min(3, 3*2, 3*2) = 3
- i=2: maxProd = max(-2, -2*6, -2*3) = max(-2, -12, -6) = -2, minProd = min(-2, -2*6, -2*3) = -12
- i=3: maxProd = max(4, 4*(-2), 4*(-12)) = max(4, -8, -48) = 4, minProd = min(4, 4*(-2), 4*(-12)) = -48
- Maxim: 6

### 💡 Hinturi pentru Cod

1. **Combină Arrays și DP**:
   - `maxProd = minProd = nums[0]`, `result = nums[0]`
   - Pentru `i` de la 1 la n-1:
     - `temp = maxProd`
     - `maxProd = max(nums[i], nums[i] * maxProd, nums[i] * minProd)`
     - `minProd = min(nums[i], nums[i] * temp, nums[i] * minProd)`
     - `result = max(result, maxProd)`
   - Returnează `result`

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Best Time to Buy and Sell Stock (LeetCode 121)

### 📖 Descrierea Problemei
Găsește profitul maxim dintr-o tranzacție (combină Arrays și DP).

**Exemplu:**
- Input: `prices = [7,1,5,3,6,4]`
- Output: `5` (cumpără la 1, vinde la 6)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire profit maxim dintr-o tranzacție**

Combină parcurgerea array-ului cu DP pentru optimizare.

**Cum ai rezolva problema reală:**
1. Parcurge array-ul și ții minte prețul minim văzut
2. Calculează profitul pentru fiecare zi: `prices[i] - minPrice`
3. Actualizează profitul maxim

### 💡 Hinturi pentru Cod

1. **Combină Arrays și DP**:
   - `minPrice = prices[0]`, `maxProfit = 0`
   - Pentru `i` de la 1 la n-1:
     - `maxProfit = max(maxProfit, prices[i] - minPrice)`
     - `minPrice = min(minPrice, prices[i])`
   - Returnează `maxProfit`

**Complexitate:** O(n) timp, O(1) spațiu
