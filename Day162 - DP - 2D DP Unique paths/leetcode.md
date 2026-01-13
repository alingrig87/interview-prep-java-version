# Probleme LeetCode - Day 162: DP - 2D DP Unique Paths

## 🎯 Problema Recomandată: Unique Paths (LeetCode 62)

### 📖 Descrierea Problemei
Găsește numărul de căi unice de la colțul stânga-sus la colțul dreapta-jos într-o grilă m x n.

**Exemplu:**
- Input: `m = 3`, `n = 7`
- Output: `28`

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare rute într-un oraș**

Ai o grilă de străzi și vrei să numeri câte rute unice există de la un colț la altul.

**Cum ai rezolva problema reală:**
1. `dp[i][j]` = numărul de căi de la (0,0) la (i,j)
2. `dp[i][j] = dp[i-1][j] + dp[i][j-1]` (poți veni de sus sau din stânga)
3. Base cases: prima linie și prima coloană = 1

### 💡 Hinturi pentru Cod

1. **Folosește 2D DP**:
   - Base cases: `dp[0][j] = 1`, `dp[i][0] = 1`
   - `dp[i][j] = dp[i-1][j] + dp[i][j-1]`

**Complexitate:** O(m*n) timp, O(m*n) spațiu

---

## 🎯 Problema Suplimentară: Minimum Path Sum (LeetCode 64)

### 📖 Descrierea Problemei
Găsește suma minimă a unei căi de la colțul stânga-sus la colțul dreapta-jos (fiecare celulă are un cost).

**Exemplu:**
- Input: `grid = [[1,3,1],[1,5,1],[4,2,1]]`
- Output: `7` (calea: 1→3→1→1→1)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cale cu cost minim**

Similar cu Unique Paths, dar minimizezi costul total al căii.

**Cum ai rezolva problema reală:**
1. Similar cu Unique Paths, dar minimizezi:
   - `dp[i][j] = grid[i][j] + min(dp[i-1][j], dp[i][j-1])`

### 💡 Hinturi pentru Cod

1. **Folosește 2D DP cu Minimizare**:
   - `dp[0][0] = grid[0][0]`
   - Prima linie: `dp[0][j] = grid[0][j] + dp[0][j-1]`
   - Prima coloană: `dp[i][0] = grid[i][0] + dp[i-1][0]`
   - `dp[i][j] = grid[i][j] + min(dp[i-1][j], dp[i][j-1])`

**Complexitate:** O(m*n) timp, O(m*n) spațiu
