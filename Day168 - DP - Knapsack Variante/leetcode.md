# Probleme LeetCode - Day 168: DP - Knapsack Variante

## 🎯 Problema Recomandată: Coin Change (LeetCode 322) - varianta Knapsack

### 📖 Descrierea Problemei
Găsește numărul minim de monede pentru o sumă dată (Knapsack cu repetări).

**Exemplu:**
- Input: `coins = [1,2,5]`, `amount = 11`
- Output: `3` (5 + 5 + 1 = 11)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire număr minim de monede (Knapsack cu repetări)**

Ai monede nelimitate și vrei să găsești numărul minim de monede pentru o sumă (Knapsack cu repetări, nu 0-1).

**Cum ai rezolva problema reală:**
1. Diferență față de Knapsack 0-1: poți folosi același element de mai multe ori
2. `dp[i]` = numărul minim de monede pentru suma i
3. Pentru fiecare monedă, pentru fiecare sumă: `dp[i] = min(dp[i], 1 + dp[i-coin])`

**Exemplu concret:**
- coins = [1, 2, 5], amount = 11
- dp[0] = 0
- dp[1] = 1 (1 monedă de 1)
- dp[2] = min(1 + dp[1], 1 + dp[0]) = min(2, 1) = 1 (1 monedă de 2)
- dp[3] = min(1 + dp[2], 1 + dp[1]) = min(2, 2) = 2
- Continuă până la dp[11] = 3

### 💡 Hinturi pentru Cod

1. **Folosește Knapsack cu Repetări**:
   - `dp[0] = 0`
   - Pentru fiecare `coin` în coins:
     - Pentru `i` de la `coin` la amount:
       - `dp[i] = min(dp[i], 1 + dp[i-coin])`
   - Returnează `dp[amount]`

**Complexitate:** O(amount * n) timp, O(amount) spațiu

---

## 🎯 Problema Suplimentară: Coin Change 2 (LeetCode 518)

### 📖 Descrierea Problemei
Numără combinațiile de monede pentru o sumă dată (nu numărul minim).

**Exemplu:**
- Input: `amount = 5`, `coins = [1,2,5]`
- Output: `4` (4 combinații)

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare combinații de monede**

Similar cu Coin Change, dar numără toate combinațiile, nu doar minimul.

**Cum ai rezolva problema reală:**
1. Similar cu Coin Change, dar numără combinațiile:
   - `dp[i]` = numărul de combinații pentru suma i
   - `dp[i] += dp[i-coin]` pentru fiecare monedă

### 💡 Hinturi pentru Cod

1. **Folosește Knapsack cu Numărare**:
   - `dp[0] = 1`
   - Pentru fiecare `coin`, pentru `i` de la `coin` la amount: `dp[i] += dp[i-coin]`
   - Returnează `dp[amount]`

**Complexitate:** O(amount * n) timp, O(amount) spațiu
