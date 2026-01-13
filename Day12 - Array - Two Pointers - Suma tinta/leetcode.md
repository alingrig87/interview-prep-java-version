# Probleme LeetCode - Day 12: Two Pointers - Sumă Țintă

## 🎯 Problema Recomandată: Two Sum II - Input Array Is Sorted (LeetCode 167)

### 📖 Descrierea Problemei
Găsește doi indici (1-indexed) astfel încât suma elementelor la acești indici să fie egală cu target. Array-ul este sortat.

**Exemplu:**
- Input: `numbers = [2,7,11,15]`, `target = 9`
- Output: `[1,2]` (numbers[0] + numbers[1] = 2 + 7 = 9)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire două produse cu preț total fix**

Ai un magazin cu produse sortate după preț și vrei să găsești două produse care împreună costă exact o sumă țintă (de exemplu, 100 lei).

**Cum ai rezolva problema reală:**
1. Ai produsele sortate: [10, 20, 30, 50, 80]
2. Pui un deget la primul produs (cel mai ieftin) - pointer `left`
3. Pui alt deget la ultimul produs (cel mai scump) - pointer `right`
4. Calculezi suma: `preț[left] + preț[right]`
5. Dacă suma este mai mică decât ținta, mută `left` la dreapta (caută produs mai scump)
6. Dacă suma este mai mare decât ținta, mută `right` la stânga (caută produs mai ieftin)
7. Dacă suma este egală cu ținta, ai găsit răspunsul!

**Exemplu concret:**
- Prețuri: [10, 20, 30, 50, 80], țintă = 50
- left=0 (10), right=4 (80) → suma=90 > 50 → right--
- left=0 (10), right=3 (50) → suma=60 > 50 → right--
- left=0 (10), right=2 (30) → suma=40 < 50 → left++
- left=1 (20), right=2 (30) → suma=50 = 50 → găsit!

### 💡 Hinturi pentru Cod

1. **Folosește Two Pointers**:
   - `left = 0`, `right = n - 1`
   - Cât timp `left < right`:
     - `sum = numbers[left] + numbers[right]`
     - Dacă `sum == target`, returnează `[left+1, right+1]` (1-indexed)
     - Dacă `sum < target`, `left++`
     - Dacă `sum > target`, `right--`

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: 3Sum (LeetCode 15) - varianta simplificată

### 📖 Descrierea Problemei
Găsește toate tripletele unice din array care au suma 0.

**Exemplu:**
- Input: `nums = [-1,0,1,2,-1,-4]`
- Output: `[[-1,-1,2],[-1,0,1]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Formare echipe de trei cu skill total zero**

Ai jucători cu skill-uri pozitive și negative și vrei să formezi echipe de trei astfel încât suma skill-urilor să fie zero (echilibrată).

**Cum ai rezolva problema reală:**
1. Sortează jucătorii după skill
2. Pentru fiecare jucător `i`, folosește Two Pointers pentru a găsi perechea `j` și `k` astfel încât `skill[i] + skill[j] + skill[k] = 0`
3. Folosește logica Two Sum pentru a găsi `j` și `k` în restul listei

### 💡 Hinturi pentru Cod

1. **Sortează array-ul**
2. **Pentru fiecare `i` de la 0 la n-3**:
   - `left = i + 1`, `right = n - 1`
   - Folosește Two Pointers pentru a găsi `left` și `right` astfel încât `nums[i] + nums[left] + nums[right] == 0`
   - Evită duplicatele

**Complexitate:** O(n²) timp, O(1) spațiu (fără spațiu pentru rezultat)
