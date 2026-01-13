# Probleme LeetCode - Day 170: DP - Probleme Mixte DP

## 🎯 Problema Recomandată: Longest Palindromic Subsequence (LeetCode 516)

### 📖 Descrierea Problemei
Găsește lungimea celei mai lungi subsecvențe palindromice dintr-un string.

**Exemplu:**
- Input: `s = "bbbab"`
- Output: `4` (subsecvența: "bbbb")

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cea mai lungă secvență palindromică**

Ai un text și vrei să găsești cea mai lungă secvență de caractere care se citește la fel în ambele sensuri.

**Cum ai rezolva problema reală:**
1. `dp[i][j]` = lungimea celei mai lungi subsecvențe palindromice pentru substring-ul s[i..j]
2. Dacă `s[i] == s[j]`: `dp[i][j] = 2 + dp[i+1][j-1]` (caracterele se potrivesc)
3. Altfel: `dp[i][j] = max(dp[i+1][j], dp[i][j-1])` (alege maximul)
4. Base cases: `dp[i][i] = 1` (un singur caracter)

**Exemplu concret:**
- s = "bbbab"
- dp[0][0] = 1, dp[1][1] = 1, ...
- dp[0][1]: 'b' == 'b' → dp[0][1] = 2 + dp[1][0] = 2
- dp[0][4]: 'b' == 'b' → dp[0][4] = 2 + dp[1][3] = 4
- Maxim: 4

### 💡 Hinturi pentru Cod

1. **Folosește 2D DP**:
   - `dp[i][i] = 1` pentru toate i
   - Pentru `len` de la 2 la n:
     - Pentru `i` de la 0 la n-len:
       - `j = i + len - 1`
       - Dacă `s[i] == s[j]`: `dp[i][j] = 2 + dp[i+1][j-1]`
       - Altfel: `dp[i][j] = max(dp[i+1][j], dp[i][j-1])`
   - Returnează `dp[0][n-1]`

**Complexitate:** O(n²) timp, O(n²) spațiu

---

## 🎯 Problema Suplimentară: Burst Balloons (LeetCode 312)

### 📖 Descrierea Problemei
Găsește suma maximă de monede obținute prin spargerea baloanelor (DP interval).

**Exemplu:**
- Input: `nums = [3,1,5,8]`
- Output: `167` (suma maximă)

### 🌍 Paralele cu Viața Reală

**Analogia: Maximizare profit din spargere baloane**

Ai baloane cu valori și vrei să maximizezi profitul spargându-le în ordine optimă.

**Cum ai rezolva problema reală:**
1. `dp[i][j]` = suma maximă pentru intervalul [i, j]
2. Pentru fiecare k în [i, j], consideră k ca ultimul balon spart:
   - `dp[i][j] = max(dp[i][j], nums[i-1]*nums[k]*nums[j+1] + dp[i][k-1] + dp[k+1][j])`

### 💡 Hinturi pentru Cod

1. **Folosește DP pe Intervale**:
   - `dp[i][j]` = suma maximă pentru intervalul [i, j]
   - Pentru fiecare k în [i, j]: calculează profitul dacă k este ultimul spart

**Complexitate:** O(n³) timp, O(n²) spațiu
