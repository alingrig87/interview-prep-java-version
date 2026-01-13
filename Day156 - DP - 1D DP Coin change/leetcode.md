# Probleme LeetCode - Day 156: DP - 1D DP Coin Change

## 🎯 Problema Recomandată: Coin Change (LeetCode 322)

### 📖 Descrierea Problemei
Găsește numărul minim de monede necesare pentru a face o sumă dată.

**Exemplu:**
- Input: `coins = [1,2,5]`, `amount = 11`
- Output: `3` (5 + 5 + 1 = 11, 3 monede)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire număr minim de monede pentru o sumă**

Ai monede de diferite valori și vrei să găsești numărul minim de monede pentru a face o sumă dată.

**Cum ai rezolva problema reală:**
1. Pentru fiecare sumă de la 0 la amount:
   - `dp[i]` = numărul minim de monede pentru suma i
   - Pentru fiecare monedă, verifici dacă poți face suma i folosind moneda:
     - Dacă `i >= coin`, `dp[i] = min(dp[i], 1 + dp[i-coin])`
2. Dacă `dp[amount]` rămâne infinit, nu poți face suma

**Exemplu concret:**
- Monede: [1, 2, 5], amount = 11
- dp[0] = 0 (0 monede pentru suma 0)
- dp[1] = 1 (1 monedă de 1)
- dp[2] = min(1 + dp[1], 1 + dp[0]) = min(2, 1) = 1 (1 monedă de 2)
- dp[3] = min(1 + dp[2], 1 + dp[1]) = min(2, 2) = 2 (1 monedă de 2 + 1 monedă de 1)
- Continuă până la dp[11] = 3

### 💡 Hinturi pentru Cod

1. **Folosește 1D DP**:
   - `dp[0] = 0`
   - Pentru `i` de la 1 la amount: `dp[i] = INF`
   - Pentru fiecare `coin` în coins:
     - Pentru `i` de la `coin` la amount: `dp[i] = min(dp[i], 1 + dp[i-coin])`
   - Returnează `dp[amount]` (sau -1 dacă este INF)

**Complexitate:** O(amount * n) timp, O(amount) spațiu, unde n = număr monede

---

## 🎯 Problema Suplimentară: Coin Change 2 (LeetCode 518)

### 📖 Descrierea Problemei
Găsește numărul de combinații de monede pentru a face o sumă dată (nu numărul minim).

**Exemplu:**
- Input: `amount = 5`, `coins = [1,2,5]`
- Output: `4` (4 combinații: 5, 2+2+1, 2+1+1+1, 1+1+1+1+1)

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare combinații de monede**

Similar cu Coin Change, dar vrei să numeri toate combinațiile posibile, nu doar minimul.

**Cum ai rezolva problema reală:**
1. Similar cu Coin Change, dar numără combinațiile:
   - `dp[i]` = numărul de combinații pentru suma i
   - Pentru fiecare monedă, adaugi combinațiile: `dp[i] += dp[i-coin]`

### 💡 Hinturi pentru Cod

1. **Folosește 1D DP cu Numărare**:
   - `dp[0] = 1` (1 combinație pentru suma 0: fără monede)
   - Pentru fiecare `coin`, pentru `i` de la `coin` la amount: `dp[i] += dp[i-coin]`
   - Returnează `dp[amount]`

**Complexitate:** O(amount * n) timp, O(amount) spațiu
