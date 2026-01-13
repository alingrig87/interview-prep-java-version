# Probleme LeetCode - Day 164: DP - 2D DP Longest Common Subsequence

## 🎯 Problema Recomandată: Longest Common Subsequence (LeetCode 1143)

### 📖 Descrierea Problemei
Găsește lungimea celei mai lungi secvențe comune a două string-uri (nu trebuie să fie consecutive).

**Exemplu:**
- Input: `text1 = "abcde"`, `text2 = "ace"`
- Output: `3` (LCS: "ace")

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire secvență comună între două texte**

Ai două texte și vrei să găsești cea mai lungă secvență de caractere care apare în ambele (nu neapărat consecutive).

**Cum ai rezolva problema reală:**
1. `dp[i][j]` = lungimea LCS pentru primele i caractere din text1 și primele j caractere din text2
2. Pentru fiecare pereche de caractere:
   - Dacă `text1[i-1] == text2[j-1]`: `dp[i][j] = 1 + dp[i-1][j-1]` (caracterul se potrivește, adaugă la LCS)
   - Altfel: `dp[i][j] = max(dp[i-1][j], dp[i][j-1])` (alege maximul dintre cele două opțiuni)
3. Base cases: `dp[0][j] = 0`, `dp[i][0] = 0` (LCS pentru string-uri goale este 0)

**Exemplu concret:**
- text1 = "abcde", text2 = "ace"
- dp[1][1]: 'a' == 'a' → dp[1][1] = 1 + dp[0][0] = 1
- dp[2][2]: 'b' != 'c' → dp[2][2] = max(dp[1][2], dp[2][1]) = max(1, 1) = 1
- dp[3][2]: 'c' == 'c' → dp[3][2] = 1 + dp[2][1] = 2
- Continuă până la dp[5][3] = 3

### 💡 Hinturi pentru Cod

1. **Folosește 2D DP**:
   - `dp[0][j] = 0`, `dp[i][0] = 0`
   - Pentru `i` de la 1 la m, `j` de la 1 la n:
     - Dacă `text1[i-1] == text2[j-1]`: `dp[i][j] = 1 + dp[i-1][j-1]`
     - Altfel: `dp[i][j] = max(dp[i-1][j], dp[i][j-1])`
   - Returnează `dp[m][n]`

**Complexitate:** O(m*n) timp, O(m*n) spațiu

---

## 🎯 Problema Suplimentară: Longest Common Substring

### 📖 Descrierea Problemei
Găsește lungimea celei mai lungi subsecvențe comune (trebuie să fie consecutive).

**Exemplu:**
- Input: `text1 = "abcde"`, `text2 = "abce"`
- Output: `3` (substring: "abc")

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire subsecvență comună consecutivă**

Similar cu LCS, dar caracterele trebuie să fie consecutive.

**Cum ai rezolva problema reală:**
1. Similar cu LCS, dar:
   - Dacă caracterele se potrivesc: `dp[i][j] = 1 + dp[i-1][j-1]`
   - Dacă nu se potrivesc: `dp[i][j] = 0` (resetează, nu continuă)
2. Ții minte maximul găsit

### 💡 Hinturi pentru Cod

1. **Folosește 2D DP cu Resetare**:
   - Dacă caracterele se potrivesc: `dp[i][j] = 1 + dp[i-1][j-1]`
   - Altfel: `dp[i][j] = 0`
   - Ții minte `maxLen` global

**Complexitate:** O(m*n) timp, O(m*n) spațiu
