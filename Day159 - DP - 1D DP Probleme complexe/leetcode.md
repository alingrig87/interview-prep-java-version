# Probleme LeetCode - Day 159: DP - 1D DP Probleme Complexe

## 🎯 Problema Recomandată: Best Time to Buy and Sell Stock (LeetCode 121) - varianta DP

### 📖 Descrierea Problemei
Găsește profitul maxim dintr-o tranzacție (cumpărare și vânzare) folosind DP.

**Exemplu:**
- Input: `prices = [7,1,5,3,6,4]`
- Output: `5` (cumpără la 1, vinde la 6, profit = 5)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire profit maxim dintr-o tranzacție de acțiuni**

Ai prețuri zilnice de acțiuni și vrei să găsești profitul maxim dintr-o singură tranzacție (cumpărare și vânzare).

**Cum ai rezolva problema reală:**
1. `dp[i]` = profitul maxim până la ziua i
2. Păstrezi prețul minim văzut până acum
3. Pentru fiecare zi, calculezi profitul: `prices[i] - minPrice`
4. Actualizezi profitul maxim

**Exemplu concret:**
- Prețuri: [7, 1, 5, 3, 6, 4]
- minPrice = 7 → 1 → 1 → 1 → 1 → 1
- Profit: 0 → 0 → 4 → 2 → 5 → 3
- Maxim: 5

### 💡 Hinturi pentru Cod

1. **Folosește DP Simplificat**:
   - `minPrice = prices[0]`, `maxProfit = 0`
   - Pentru `i` de la 1 la n-1:
     - `maxProfit = max(maxProfit, prices[i] - minPrice)`
     - `minPrice = min(minPrice, prices[i])`
   - Returnează `maxProfit`

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Best Time to Buy and Sell Stock with Cooldown (LeetCode 309)

### 📖 Descrierea Problemei
Găsește profitul maxim cu restricție: după vânzare, trebuie să aștepți o zi (cooldown).

**Exemplu:**
- Input: `prices = [1,2,3,0,2]`
- Output: `3` (cumpără la 1, vinde la 3, cooldown, cumpără la 0, vinde la 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire profit maxim cu perioadă de așteptare**

Similar cu Best Time to Buy and Sell Stock, dar după vânzare trebuie să aștepți o zi înainte de a cumpăra din nou.

**Cum ai rezolva problema reală:**
1. Folosești state machine:
   - `hold[i]` = profit maxim când deții acțiune la ziua i
   - `sold[i]` = profit maxim când ai vândut la ziua i
   - `rest[i]` = profit maxim când ești în cooldown la ziua i

### 💡 Hinturi pentru Cod

1. **Folosește State Machine DP**:
   - `hold[i] = max(hold[i-1], rest[i-1] - prices[i])` (păstrezi sau cumperi)
   - `sold[i] = hold[i-1] + prices[i]` (vinzi)
   - `rest[i] = max(rest[i-1], sold[i-1])` (cooldown sau rămâi în cooldown)
   - Returnează `max(sold[n-1], rest[n-1])`

**Complexitate:** O(n) timp, O(n) spațiu (poate fi optimizat la O(1))
