# Probleme LeetCode - Day 163: DP - 2D DP Edit Distance

## 🎯 Problema Recomandată: Edit Distance (LeetCode 72)

### 📖 Descrierea Problemei
Găsește numărul minim de operații (insert, delete, replace) pentru a transforma un string în altul.

**Exemplu:**
- Input: `word1 = "horse"`, `word2 = "ros"`
- Output: `3` (horse → rorse → rose → ros)

### 🌍 Paralele cu Viața Reală

**Analogia: Transformare text cu costuri minime**

Ai două texte și vrei să găsești numărul minim de operații pentru a transforma unul în celălalt (inserare, ștergere, înlocuire caracter).

**Cum ai rezolva problema reală:**
1. `dp[i][j]` = numărul minim de operații pentru a transforma primele i caractere din word1 în primele j caractere din word2
2. Pentru fiecare pereche de caractere:
   - Dacă `word1[i-1] == word2[j-1]`: `dp[i][j] = dp[i-1][j-1]` (nu trebuie operație)
   - Altfel: `dp[i][j] = 1 + min(dp[i-1][j], dp[i][j-1], dp[i-1][j-1])` (delete, insert, replace)
3. Base cases: `dp[0][j] = j` (inserare j caractere), `dp[i][0] = i` (ștergere i caractere)

**Exemplu concret:**
- word1 = "horse", word2 = "ros"
- dp[0][0] = 0, dp[0][1] = 1, dp[0][2] = 2, dp[0][3] = 3
- dp[1][0] = 1, dp[2][0] = 2, ...
- dp[1][1]: 'h' != 'r' → min(delete 'h', insert 'r', replace 'h' cu 'r') = min(1, 1, 1) = 1
- Continuă până la dp[5][3] = 3

### 💡 Hinturi pentru Cod

1. **Folosește 2D DP**:
   - `dp[0][j] = j`, `dp[i][0] = i`
   - Pentru `i` de la 1 la m, `j` de la 1 la n:
     - Dacă `word1[i-1] == word2[j-1]`: `dp[i][j] = dp[i-1][j-1]`
     - Altfel: `dp[i][j] = 1 + min(dp[i-1][j], dp[i][j-1], dp[i-1][j-1])`
   - Returnează `dp[m][n]`

**Complexitate:** O(m*n) timp, O(m*n) spațiu

---

## 🎯 Problema Suplimentară: Delete Operation for Two Strings (LeetCode 583)

### 📖 Descrierea Problemei
Găsește numărul minim de caractere de șters pentru a face două string-uri egale.

**Exemplu:**
- Input: `word1 = "sea"`, `word2 = "eat"`
- Output: `2` (șterge 's' din word1 și 't' din word2)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire caractere comune minime de șters**

Similar cu Edit Distance, dar doar operații de ștergere.

**Cum ai rezolva problema reală:**
1. Găsește LCS (Longest Common Subsequence)
2. Numărul minim de ștergeri = len(word1) + len(word2) - 2 * LCS

### 💡 Hinturi pentru Cod

1. **Folosește LCS**:
   - Calculează LCS folosind 2D DP
   - Returnează `len(word1) + len(word2) - 2 * LCS`

**Complexitate:** O(m*n) timp, O(m*n) spațiu
