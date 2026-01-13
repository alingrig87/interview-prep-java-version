# Probleme LeetCode - Day 154: DP - 1D DP Climbing Stairs

## 🎯 Problema Recomandată: Climbing Stairs (LeetCode 70)

### 📖 Descrierea Problemei
Calculează numărul de moduri de a urca n trepte (poți urca 1 sau 2 trepte la fiecare pas).

**Exemplu:**
- Input: `n = 3`
- Output: `3` (3 moduri: 1+1+1, 1+2, 2+1)

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare moduri de a urca scări**

Ai o scară cu n trepte și vrei să numeri câte moduri există de a o urca (poți face 1 sau 2 trepte la fiecare pas).

**Cum ai rezolva problema reală:**
1. Observi pattern-ul:
   - Pentru a ajunge la treapta n, poți veni de la treapta n-1 (făcând 1 treaptă) sau de la treapta n-2 (făcând 2 trepte)
   - Numărul de moduri = numărul de moduri la n-1 + numărul de moduri la n-2
2. Base cases: treapta 1 = 1 mod, treapta 2 = 2 moduri
3. Folosești 1D DP: `dp[i]` = numărul de moduri de a ajunge la treapta i

**Exemplu concret:**
- dp[1] = 1 (1 mod: 1 treaptă)
- dp[2] = 2 (2 moduri: 1+1 sau 2)
- dp[3] = dp[2] + dp[1] = 2 + 1 = 3
- dp[4] = dp[3] + dp[2] = 3 + 2 = 5

### 💡 Hinturi pentru Cod

1. **Folosește 1D DP**:
   - `dp[1] = 1`, `dp[2] = 2`
   - Pentru `i` de la 3 la n: `dp[i] = dp[i-1] + dp[i-2]`
   - Returnează `dp[n]`

**Complexitate:** O(n) timp, O(n) spațiu (poate fi optimizat la O(1) spațiu)

---

## 🎯 Problema Suplimentară: Min Cost Climbing Stairs (LeetCode 746)

### 📖 Descrierea Problemei
Găsește costul minim de a urca scările (fiecare treaptă are un cost).

**Exemplu:**
- Input: `cost = [10,15,20]`
- Output: `15` (costul minim: începi de la treapta 1, sari peste treapta 2, ajungi la treapta 3)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cost minim de a urca scări cu costuri pe trepte**

Similar cu Climbing Stairs, dar fiecare treaptă are un cost și vrei să minimizezi costul total.

**Cum ai rezolva problema reală:**
1. Similar cu Climbing Stairs, dar minimizezi costul
2. `dp[i]` = costul minim de a ajunge la treapta i
3. `dp[i] = cost[i] + min(dp[i-1], dp[i-2])`

### 💡 Hinturi pentru Cod

1. **Folosește 1D DP cu Minimizare**:
   - `dp[0] = cost[0]`, `dp[1] = cost[1]`
   - Pentru `i` de la 2 la n: `dp[i] = cost[i] + min(dp[i-1], dp[i-2])`
   - Returnează `min(dp[n-1], dp[n-2])` (poți ajunge de la ultimele două trepte)

**Complexitate:** O(n) timp, O(n) spațiu
