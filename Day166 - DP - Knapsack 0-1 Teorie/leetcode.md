# Probleme LeetCode - Day 166: DP - Knapsack 0-1 Teorie

## 🎯 Problema Recomandată: Partition Equal Subset Sum (LeetCode 416)

### 📖 Descrierea Problemei
Verifică dacă un array poate fi împărțit în două subset-uri cu sume egale (varianta Knapsack 0-1).

**Exemplu:**
- Input: `nums = [1,5,11,5]`
- Output: `true` ([1,5,5] și [11] au sume egale: 11)

### 🌍 Paralele cu Viața Reală

**Analogia: Împărțire bunuri în două grupuri egale**

Ai o grămadă de bunuri cu valori diferite și vrei să verifici dacă poți le împărți în două grupuri cu valoare totală egală.

**Cum ai rezolva problema reală:**
1. Dacă suma totală este impară, nu poți împărți în două grupuri egale
2. Caută dacă există un subset cu suma = totalSum / 2 (varianta Knapsack 0-1):
   - `dp[i][j]` = true dacă primele i elemente pot forma suma j
   - Pentru fiecare element, ai două opțiuni: îl incluzi sau nu
   - `dp[i][j] = dp[i-1][j] || dp[i-1][j-nums[i-1]]` (nu incluzi sau incluzi)

**Exemplu concret:**
- nums = [1, 5, 11, 5], sum = 22, target = 11
- dp[0][0] = true (suma 0 cu 0 elemente)
- dp[1][1] = true (suma 1 cu elementul 1)
- dp[2][6] = true (suma 6 cu elementele 1 și 5)
- Continuă până la dp[4][11] = true

### 💡 Hinturi pentru Cod

1. **Folosește Knapsack 0-1**:
   - Dacă `sum % 2 != 0`, returnează false
   - `target = sum / 2`
   - `dp[i][j]` = true dacă primele i elemente pot forma suma j
   - `dp[i][j] = dp[i-1][j] || (j >= nums[i-1] && dp[i-1][j-nums[i-1]])`
   - Returnează `dp[n][target]`

**Complexitate:** O(n * sum) timp, O(n * sum) spațiu (poate fi optimizat la O(sum))

---

## 🎯 Problema Suplimentară: Target Sum (LeetCode 494)

### 📖 Descrierea Problemei
Găsește numărul de moduri de a atribui '+' sau '-' fiecărui număr astfel încât suma să fie target.

**Exemplu:**
- Input: `nums = [1,1,1,1,1]`, `target = 3`
- Output: `5` (5 moduri de a obține suma 3)

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare combinații de semne**

Similar cu Partition, dar atribui '+' sau '-' fiecărui număr.

**Cum ai rezolva problema reală:**
1. Transformă problema: găsește subset-uri cu suma = (sum + target) / 2
2. Folosește Knapsack 0-1 pentru a număra combinațiile

### 💡 Hinturi pentru Cod

1. **Folosește Knapsack 0-1 cu Numărare**:
   - Transformă problema în găsire subset-uri cu suma specifică
   - Numără combinațiile folosind DP

**Complexitate:** O(n * sum) timp, O(sum) spațiu
