# Probleme LeetCode - Day 155: DP - 1D DP House Robber

## 🎯 Problema Recomandată: House Robber (LeetCode 198)

### 📖 Descrierea Problemei
Găsește suma maximă de bani pe care o poți fura fără să jefuiești două case adiacente.

**Exemplu:**
- Input: `nums = [2,7,9,3,1]`
- Output: `12` (jefuiești casele 0, 2, 4: 2 + 9 + 1 = 12)

### 🌍 Paralele cu Viața Reală

**Analogia: Jefuire case cu restricție de adiacență**

Ai o serie de case cu bani și vrei să maximizezi suma furată, dar nu poți jefui două case adiacente (alarmă).

**Cum ai rezolva problema reală:**
1. Pentru fiecare casă, ai două opțiuni:
   - Jefuiești casa curentă: suma = nums[i] + dp[i-2] (nu poți jefui casa anterioară)
   - Nu jefuiești casa curentă: suma = dp[i-1] (păstrezi suma de la casa anterioară)
2. Alege maximul: `dp[i] = max(nums[i] + dp[i-2], dp[i-1])`

**Exemplu concret:**
- Case: [2, 7, 9, 3, 1]
- dp[0] = 2 (jefuiești casa 0)
- dp[1] = max(7, 2) = 7 (jefuiești casa 1, nu casa 0)
- dp[2] = max(9 + 2, 7) = max(11, 7) = 11 (jefuiești casele 0 și 2)
- dp[3] = max(3 + 7, 11) = max(10, 11) = 11 (nu jefuiești casa 3)
- dp[4] = max(1 + 11, 11) = max(12, 11) = 12 (jefuiești casele 0, 2, 4)

### 💡 Hinturi pentru Cod

1. **Folosește 1D DP**:
   - `dp[0] = nums[0]`
   - `dp[1] = max(nums[0], nums[1])`
   - Pentru `i` de la 2 la n-1: `dp[i] = max(nums[i] + dp[i-2], dp[i-1])`
   - Returnează `dp[n-1]`

**Complexitate:** O(n) timp, O(n) spațiu (poate fi optimizat la O(1) spațiu)

---

## 🎯 Problema Suplimentară: House Robber II (LeetCode 213)

### 📖 Descrierea Problemei
Similar cu House Robber, dar casele sunt aranjate într-un cerc (prima și ultima sunt adiacente).

**Exemplu:**
- Input: `nums = [2,3,2]`
- Output: `3` (jefuiești doar casa 1)

### 🌍 Paralele cu Viața Reală

**Analogia: Jefuire case în cerc**

Similar cu House Robber, dar casele sunt în cerc (prima și ultima sunt adiacente).

**Cum ai rezolva problema reală:**
1. Ai două scenarii:
   - Jefuiești casele 0 la n-2 (excludem ultima)
   - Jefuiești casele 1 la n-1 (excludem prima)
2. Returnează maximul dintre cele două scenarii

### 💡 Hinturi pentru Cod

1. **Folosește House Robber de două ori**:
   - Scenariul 1: House Robber pentru nums[0..n-2]
   - Scenariul 2: House Robber pentru nums[1..n-1]
   - Returnează maximul

**Complexitate:** O(n) timp, O(n) spațiu
