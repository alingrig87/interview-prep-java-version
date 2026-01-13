# Probleme LeetCode - Day 161: DP - 2D DP Introducere

## 🎯 Problema Recomandată: Unique Paths (LeetCode 62)

### 📖 Descrierea Problemei
Găsește numărul de căi unice de la colțul stânga-sus la colțul dreapta-jos într-o grilă m x n (poți merge doar în jos sau la dreapta).

**Exemplu:**
- Input: `m = 3`, `n = 7`
- Output: `28` (28 de căi unice)

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare rute într-un oraș cu blocaje**

Ai o grilă de străzi și vrei să numeri câte rute unice există de la un colț la altul (poți merge doar în jos sau la dreapta).

**Cum ai rezolva problema reală:**
1. `dp[i][j]` = numărul de căi de la (0,0) la (i,j)
2. Pentru a ajunge la (i,j), poți veni de la (i-1,j) (sus) sau (i,j-1) (stânga)
3. `dp[i][j] = dp[i-1][j] + dp[i][j-1]`
4. Base cases: `dp[0][j] = 1` (doar o cale pe prima linie), `dp[i][0] = 1` (doar o cale pe prima coloană)

**Exemplu concret:**
- Grid 3x7:
  - Prima linie: toate 1 (doar o cale: mergi la dreapta)
  - Prima coloană: toate 1 (doar o cale: mergi în jos)
  - dp[1][1] = dp[0][1] + dp[1][0] = 1 + 1 = 2
  - Continuă până la dp[2][6] = 28

### 💡 Hinturi pentru Cod

1. **Folosește 2D DP**:
   - `dp[0][j] = 1` pentru toate j (prima linie)
   - `dp[i][0] = 1` pentru toate i (prima coloană)
   - Pentru `i` de la 1 la m-1, `j` de la 1 la n-1: `dp[i][j] = dp[i-1][j] + dp[i][j-1]`
   - Returnează `dp[m-1][n-1]`

**Complexitate:** O(m*n) timp, O(m*n) spațiu (poate fi optimizat la O(n))

---

## 🎯 Problema Suplimentară: Unique Paths II (LeetCode 63)

### 📖 Descrierea Problemei
Similar cu Unique Paths, dar există obstacole în grid (marked as 1).

**Exemplu:**
- Input: `obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]]`
- Output: `2` (2 căi unice, evitând obstacolul)

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare rute evitând blocaje**

Similar cu Unique Paths, dar trebuie să eviți anumite celule (obstacole).

**Cum ai rezolva problema reală:**
1. Similar cu Unique Paths, dar:
   - Dacă `obstacleGrid[i][j] == 1`, `dp[i][j] = 0` (nu poți ajunge acolo)
   - Altfel, `dp[i][j] = dp[i-1][j] + dp[i][j-1]`

### 💡 Hinturi pentru Cod

1. **Folosește 2D DP cu Verificare Obstacole**:
   - Dacă celula este obstacol, `dp[i][j] = 0`
   - Altfel, calculează normal

**Complexitate:** O(m*n) timp, O(m*n) spațiu
