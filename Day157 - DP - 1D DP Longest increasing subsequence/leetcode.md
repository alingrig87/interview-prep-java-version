# Probleme LeetCode - Day 157: DP - 1D DP Longest Increasing Subsequence

## 🎯 Problema Recomandată: Longest Increasing Subsequence (LeetCode 300)

### 📖 Descrierea Problemei
Găsește lungimea celei mai lungi secvențe crescătoare dintr-un array.

**Exemplu:**
- Input: `nums = [10,9,2,5,3,7,101,18]`
- Output: `4` (cea mai lungă secvență: [2,3,7,18] sau [2,5,7,18])

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cea mai lungă secvență de prețuri crescătoare**

Ai o serie de prețuri și vrei să găsești cea mai lungă secvență de prețuri care cresc.

**Cum ai rezolva problema reală:**
1. Pentru fiecare element, verifici toate elementele anterioare:
   - Dacă elementul curent > elementul anterior, poți extinde secvența
   - `dp[i]` = lungimea celei mai lungi secvențe care se termină la index i
   - `dp[i] = max(dp[j] + 1)` pentru toate j < i unde `nums[j] < nums[i]`

**Exemplu concret:**
- Array: [10, 9, 2, 5, 3, 7, 101, 18]
- dp[0] = 1 (secvența [10])
- dp[1] = 1 (secvența [9], 9 < 10)
- dp[2] = 1 (secvența [2])
- dp[3] = 2 (secvența [2, 5], 5 > 2)
- dp[4] = 2 (secvența [2, 3], 3 > 2)
- dp[5] = 3 (secvența [2, 3, 7] sau [2, 5, 7])
- dp[6] = 4 (secvența [2, 3, 7, 101])
- dp[7] = 4 (secvența [2, 3, 7, 18])
- Maxim: 4

### 💡 Hinturi pentru Cod

1. **Folosește 1D DP**:
   - `dp[i] = 1` pentru toate i (fiecare element este o secvență de lungime 1)
   - Pentru `i` de la 1 la n-1:
     - Pentru `j` de la 0 la i-1:
       - Dacă `nums[j] < nums[i]`: `dp[i] = max(dp[i], dp[j] + 1)`
   - Returnează `max(dp)`

**Complexitate:** O(n²) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Longest Continuous Increasing Subsequence (LeetCode 674)

### 📖 Descrierea Problemei
Găsește lungimea celei mai lungi secvențe crescătoare continue (consecutive).

**Exemplu:**
- Input: `nums = [1,3,5,4,7]`
- Output: `3` (secvența [1,3,5])

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cea mai lungă secvență de zile consecutive cu prețuri crescătoare**

Similar cu LIS, dar elementele trebuie să fie consecutive în array.

**Cum ai rezolva problema reală:**
1. Mai simplu decât LIS: verifici doar elementul anterior
2. `dp[i] = dp[i-1] + 1` dacă `nums[i] > nums[i-1]`, altfel `dp[i] = 1`

### 💡 Hinturi pentru Cod

1. **Folosește 1D DP Simplificat**:
   - `dp[0] = 1`
   - Pentru `i` de la 1 la n-1:
     - Dacă `nums[i] > nums[i-1]`: `dp[i] = dp[i-1] + 1`
     - Altfel: `dp[i] = 1`
   - Returnează `max(dp)`

**Complexitate:** O(n) timp, O(n) spațiu (poate fi optimizat la O(1) spațiu)
