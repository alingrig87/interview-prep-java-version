# Probleme LeetCode - Day 160: Recapitulare DP 1D

## 🎯 Problema Recomandată: Maximum Subarray (LeetCode 53) - Kadane cu DP

### 📖 Descrierea Problemei
Găsește suma maximă a unui subarray continuu folosind DP (Kadane's Algorithm).

**Exemplu:**
- Input: `nums = [-2,1,-3,4,-1,2,1,-5,4]`
- Output: `6` (subarray [4,-1,2,1] are suma maximă)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire perioadă cu profit maxim**

Ai un magazin cu profituri/pierderi zilnice și vrei să găsești perioada cu profitul maxim.

**Cum ai rezolva problema reală:**
1. `dp[i]` = suma maximă a unui subarray care se termină la index i
2. Pentru fiecare element, ai două opțiuni:
   - Începi un subarray nou: `dp[i] = nums[i]`
   - Extinzi subarray-ul anterior: `dp[i] = nums[i] + dp[i-1]`
3. Alege maximul: `dp[i] = max(nums[i], nums[i] + dp[i-1])`

**Exemplu concret:**
- Array: [-2, 1, -3, 4, -1, 2, 1, -5, 4]
- dp[0] = -2
- dp[1] = max(1, 1 + (-2)) = max(1, -1) = 1
- dp[2] = max(-3, -3 + 1) = max(-3, -2) = -2
- dp[3] = max(4, 4 + (-2)) = max(4, 2) = 4
- dp[4] = max(-1, -1 + 4) = max(-1, 3) = 3
- dp[5] = max(2, 2 + 3) = 5
- dp[6] = max(1, 1 + 5) = 6
- Maxim: 6

### 💡 Hinturi pentru Cod

1. **Folosește Kadane's Algorithm (DP)**:
   - `maxEndingHere = nums[0]`, `maxSoFar = nums[0]`
   - Pentru `i` de la 1 la n-1:
     - `maxEndingHere = max(nums[i], nums[i] + maxEndingHere)`
     - `maxSoFar = max(maxSoFar, maxEndingHere)`
   - Returnează `maxSoFar`

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Maximum Product Subarray (LeetCode 152)

### 📖 Descrierea Problemei
Găsește produsul maxim al unui subarray continuu.

**Exemplu:**
- Input: `nums = [2,3,-2,4]`
- Output: `6` (subarray [2,3] are produsul maxim)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire perioadă cu multiplicare maximă**

Similar cu Maximum Subarray, dar pentru produs (atenție la numere negative).

**Cum ai rezolva problema reală:**
1. Similar cu Maximum Subarray, dar ții minte și minimul (pentru numere negative):
   - `maxProd[i]` = produsul maxim care se termină la i
   - `minProd[i]` = produsul minim care se termină la i (pentru numere negative)

### 💡 Hinturi pentru Cod

1. **Folosește DP cu Min și Max**:
   - `maxProd = minProd = nums[0]`, `result = nums[0]`
   - Pentru `i` de la 1 la n-1:
     - `temp = maxProd`
     - `maxProd = max(nums[i], nums[i] * maxProd, nums[i] * minProd)`
     - `minProd = min(nums[i], nums[i] * temp, nums[i] * minProd)`
     - `result = max(result, maxProd)`
   - Returnează `result`

**Complexitate:** O(n) timp, O(1) spațiu
