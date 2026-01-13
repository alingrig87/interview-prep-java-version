# Probleme LeetCode - Day 165: DP - 2D DP Probleme Complexe

## 🎯 Problema Recomandată: Interleaving String (LeetCode 97)

### 📖 Descrierea Problemei
Verifică dacă un string poate fi format intercalând două string-uri date.

**Exemplu:**
- Input: `s1 = "aabcc"`, `s2 = "dbbca"`, `s3 = "aadbbcbcac"`
- Output: `true` (s3 poate fi format intercalând s1 și s2)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă un text poate fi format combinând două texte**

Ai două texte și vrei să verifici dacă un al treilea text poate fi format combinând caracterele din cele două texte, păstrând ordinea.

**Cum ai rezolva problema reală:**
1. `dp[i][j]` = true dacă primele i caractere din s1 și primele j caractere din s2 pot forma primele i+j caractere din s3
2. Pentru fiecare poziție:
   - Dacă `s1[i-1] == s3[i+j-1]`: poți folosi caracterul din s1 → `dp[i][j] = dp[i-1][j]`
   - Dacă `s2[j-1] == s3[i+j-1]`: poți folosi caracterul din s2 → `dp[i][j] = dp[i][j-1]`
   - `dp[i][j] = dp[i-1][j] || dp[i][j-1]` (dacă ambele condiții sunt adevărate)
3. Base case: `dp[0][0] = true` (string-uri goale)

**Exemplu concret:**
- s1 = "aabcc", s2 = "dbbca", s3 = "aadbbcbcac"
- dp[0][0] = true
- dp[1][0]: 'a' din s1 == 'a' din s3 → dp[1][0] = dp[0][0] = true
- dp[0][1]: 'd' din s2 == 'a' din s3? Nu → false
- Continuă până la dp[5][5] = true

### 💡 Hinturi pentru Cod

1. **Folosește 2D DP**:
   - `dp[0][0] = true`
   - Pentru `i` de la 0 la m, `j` de la 0 la n:
     - `dp[i][j] = false` inițial
     - Dacă `i > 0 && s1[i-1] == s3[i+j-1]`: `dp[i][j] = dp[i][j] || dp[i-1][j]`
     - Dacă `j > 0 && s2[j-1] == s3[i+j-1]`: `dp[i][j] = dp[i][j] || dp[i][j-1]`
   - Returnează `dp[m][n]`

**Complexitate:** O(m*n) timp, O(m*n) spațiu

---

## 🎯 Problema Suplimentară: Regular Expression Matching (LeetCode 10)

### 📖 Descrierea Problemei
Verifică dacă un string se potrivește cu un pattern (suportă '.' și '*').

**Exemplu:**
- Input: `s = "aa"`, `p = "a*"`
- Output: `true` ('a*' înseamnă 0 sau mai multe 'a')

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare potrivire text cu pattern**

Similar cu interleaving, dar pentru pattern matching cu wildcards.

**Cum ai rezolva problema reală:**
1. `dp[i][j]` = true dacă primele i caractere din s se potrivesc cu primele j caractere din p
2. Gestionare specială pentru '*' (0 sau mai multe repetări)

### 💡 Hinturi pentru Cod

1. **Folosește 2D DP cu Gestionare '*'**:
   - Dacă `p[j-1] == '*'`: poate fi 0 sau mai multe repetări
   - Altfel, verifică potrivire normală

**Complexitate:** O(m*n) timp, O(m*n) spațiu
