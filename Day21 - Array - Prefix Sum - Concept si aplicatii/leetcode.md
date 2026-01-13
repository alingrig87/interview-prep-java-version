# Probleme LeetCode - Day 21: Prefix Sum - Concept și Aplicații

## 🎯 Problema Recomandată: Range Sum Query - Immutable (LeetCode 303)

### 📖 Descrierea Problemei
Creează o structură de date care permite calcularea rapidă a sumei elementelor dintr-un interval [i, j].

**Exemplu:**
- Input: `nums = [-2, 0, 3, -5, 2, -1]`
- Query: `sumRange(0, 2)` → Output: `1` (suma de la index 0 la 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul rapid profit cumulativ într-un magazin**

Ai un magazin și înregistrezi profitul zilnic. Clienții întreabă des frecvent: "Cât profit ai făcut între ziua X și ziua Y?". În loc să aduni manual de fiecare dată, calculezi o dată sumele cumulative (prefix sum) și apoi răspunzi instant.

**Cum ai rezolva problema reală:**
1. Ai profituri zilnice: [-200, 0, 300, -500, 200, -100]
2. Calculezi sumele cumulative o singură dată: [0, -200, -200, 100, -400, -200, -300]
   - Suma până la ziua 0: -200
   - Suma până la ziua 1: -200 + 0 = -200
   - Suma până la ziua 2: -200 + 300 = 100
3. Când cineva întreabă profitul între zilele 0 și 2:
   - Profit = Suma până la ziua 2 - Suma până înainte de ziua 0
   - Profit = 100 - 0 = 100 (sau direct: -200 + 0 + 300 = 100)

**Exemplu concret:**
- Profituri: [-2, 0, 3, -5, 2, -1]
- Prefix sum: [-2, -2, 1, -4, -2, -3]
- Query sumRange(0, 2): prefix[2] - prefix[-1] = 1 - 0 = 1
- Query sumRange(2, 5): prefix[5] - prefix[1] = -3 - (-2) = -1

### 💡 Hinturi pentru Cod

1. **Construiește Prefix Sum Array**:
   - `prefix[0] = nums[0]`
   - `prefix[i] = prefix[i-1] + nums[i]` pentru i > 0
2. **Pentru query sumRange(i, j)**:
   - Dacă i == 0, returnează `prefix[j]`
   - Altfel, returnează `prefix[j] - prefix[i-1]`

**Complexitate:** O(n) timp pentru construcție, O(1) timp per query, O(n) spațiu

---

## 🎯 Problema Suplimentară: Subarray Sum Equals K (LeetCode 560)

### 📖 Descrierea Problemei
Găsește numărul de subarray-uri cu suma egală cu k (folosind prefix sum).

**Exemplu:**
- Input: `nums = [1,1,1]`, `k = 2`
- Output: `2` (subarray-urile [1,1] și [1,1])

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire perioade cu profit total fix**

Ai un magazin și vrei să găsești câte perioade consecutive au profitul total exact k. Folosești prefix sum pentru a calcula rapid sumele.

**Cum ai rezolva problema reală:**
1. Calculezi prefix sum pentru profituri
2. Pentru fiecare poziție, verifici dacă există o poziție anterioară unde prefix sum diferă cu exact k
3. Dacă `prefix[j] - prefix[i] = k`, atunci subarray-ul [i+1, j] are suma k

### 💡 Hinturi pentru Cod

1. **Folosește Prefix Sum cu Hash Map**:
   - Calculează prefix sum pe măsură ce parcurgi
   - Pentru fiecare `prefix[j]`, caută dacă există `prefix[i] = prefix[j] - k`
   - Folosește hash map pentru a număra câte prefix sum-uri anterioare au valoarea necesară

**Complexitate:** O(n) timp, O(n) spațiu
