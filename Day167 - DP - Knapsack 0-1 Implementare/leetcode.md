# Probleme LeetCode - Day 167: DP - Knapsack 0-1 Implementare

## 🎯 Problema Recomandată: Partition Equal Subset Sum (LeetCode 416) - implementare

### 📖 Descrierea Problemei
Verifică dacă un array poate fi împărțit în două subset-uri cu sume egale (implementare Knapsack 0-1).

**Exemplu:**
- Input: `nums = [1,5,11,5]`
- Output: `true`

### 🌍 Paralele cu Viața Reală

**Analogia: Implementare împărțire bunuri**

Implementează algoritmul Knapsack 0-1 pentru a verifica dacă poți împărți bunurile în două grupuri egale.

**Cum ai rezolva problema reală:**
1. **Implementare 2D DP**:
   - `dp[i][j]` = true dacă primele i elemente pot forma suma j
   - `dp[i][j] = dp[i-1][j] || dp[i-1][j-nums[i-1]]`
2. **Optimizare 1D DP**:
   - `dp[j]` = true dacă poți forma suma j
   - Iterează de la target la 0 (pentru a evita reutilizarea elementelor)
   - `dp[j] = dp[j] || dp[j-nums[i]]`

**Exemplu concret:**
- nums = [1, 5, 11, 5], target = 11
- dp[0] = true
- Pentru num = 1: dp[1] = true
- Pentru num = 5: dp[6] = true, dp[5] = true
- Pentru num = 11: dp[11] = true (găsit!)
- Pentru num = 5: dp[16] = true, dp[10] = true

### 💡 Hinturi pentru Cod

1. **Implementare Optimizată 1D**:
   - `dp[0] = true`
   - Pentru fiecare `num` în nums:
     - Pentru `j` de la `target` la `num` (descrescător):
       - `dp[j] = dp[j] || dp[j-num]`
   - Returnează `dp[target]`

**Complexitate:** O(n * target) timp, O(target) spațiu

---

## 🎯 Problema Suplimentară: Last Stone Weight II (LeetCode 1049)

### 📖 Descrierea Problemei
Găsește greutatea minimă a ultimei pietre după ciocniri (varianta Knapsack).

**Exemplu:**
- Input: `stones = [2,7,4,1,8,1]`
- Output: `1` (greutatea minimă rămasă)

### 🌍 Paralele cu Viața Reală

**Analogia: Minimizare greutate rămasă**

Similar cu Partition, dar minimizezi diferența dintre două grupuri.

**Cum ai rezolva problema reală:**
1. Transformă problema: găsește subset cu suma cât mai apropiată de sum/2
2. Folosește Knapsack pentru a găsi suma maximă <= sum/2
3. Greutatea minimă = sum - 2 * maxSum

### 💡 Hinturi pentru Cod

1. **Folosește Knapsack**:
   - Găsește suma maximă <= sum/2
   - Returnează `sum - 2 * maxSum`

**Complexitate:** O(n * sum) timp, O(sum) spațiu
