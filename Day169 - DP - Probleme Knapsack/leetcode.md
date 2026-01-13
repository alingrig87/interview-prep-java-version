# Probleme LeetCode - Day 169: DP - Probleme Knapsack

## 🎯 Problema Recomandată: Ones and Zeroes (LeetCode 474)

### 📖 Descrierea Problemei
Găsește numărul maxim de string-uri pe care le poți forma cu cel mult m '0' și n '1' (Knapsack 2D).

**Exemplu:**
- Input: `strs = ["10","0001","111001","1","0"]`, `m = 5`, `n = 3`
- Output: `4` (4 string-uri: "10", "0001", "1", "0")

### 🌍 Paralele cu Viața Reală

**Analogia: Knapsack cu două constrângeri**

Ai string-uri și vrei să maximizezi numărul de string-uri pe care le poți forma, având două resurse limitate (număr de '0' și '1').

**Cum ai rezolva problema reală:**
1. Knapsack 2D: `dp[i][j]` = numărul maxim de string-uri cu i '0' și j '1'
2. Pentru fiecare string, calculezi numărul de '0' și '1'
3. `dp[i][j] = max(dp[i][j], 1 + dp[i-zeros][j-ones])` pentru fiecare string

**Exemplu concret:**
- strs = ["10", "0001", "111001", "1", "0"], m = 5, n = 3
- "10": 1 zero, 1 unu → dp[1][1] = 1
- "0001": 3 zerouri, 1 unu → dp[3][1] = 1, dp[4][2] = 2
- Continuă până la dp[5][3] = 4

### 💡 Hinturi pentru Cod

1. **Folosește Knapsack 2D**:
   - `dp[i][j]` = numărul maxim de string-uri cu i '0' și j '1'
   - Pentru fiecare string, calculează zeros și ones
   - Pentru `i` de la m la zeros, `j` de la n la ones (descrescător):
     - `dp[i][j] = max(dp[i][j], 1 + dp[i-zeros][j-ones])`
   - Returnează `dp[m][n]`

**Complexitate:** O(len(strs) * m * n) timp, O(m * n) spațiu

---

## 🎯 Problema Suplimentară: Target Sum (LeetCode 494)

### 📖 Descrierea Problemei
Găsește numărul de moduri de a atribui '+' sau '-' fiecărui număr pentru a obține target.

**Exemplu:**
- Input: `nums = [1,1,1,1,1]`, `target = 3`
- Output: `5`

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare combinații de semne**

Transformă problema în Knapsack: găsește subset-uri cu suma = (sum + target) / 2.

**Cum ai rezolva problema reală:**
1. Transformă: subset-uri cu '+' și subset-uri cu '-'
2. Suma subset-ului '+' - Suma subset-ului '-' = target
3. Suma subset-ului '+' = (sum + target) / 2
4. Folosește Knapsack pentru a număra subset-urile cu această sumă

### 💡 Hinturi pentru Cod

1. **Transformă în Knapsack**:
   - `targetSum = (sum + target) / 2`
   - Numără subset-urile cu suma = targetSum folosind DP

**Complexitate:** O(n * targetSum) timp, O(targetSum) spațiu
