# Probleme LeetCode - Day 17: Sliding Window - Sumă Maximă Subarray

## 🎯 Problema Recomandată: Maximum Subarray (LeetCode 53) - Kadane's Algorithm

### 📖 Descrierea Problemei
Găsește suma maximă a unui subarray continuu.

**Exemplu:**
- Input: `nums = [-2,1,-3,4,-1,2,1,-5,4]`
- Output: `6` (subarray [4,-1,2,1] are suma maximă)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire perioadă cu profit net maxim**

Ai un magazin și înregistrezi profitul/pierderea zilnică. Vrei să găsești perioada consecutivă cu profitul net maxim (poate include și zile cu pierderi, dacă următoarele zile compensează).

**Cum ai rezolva problema reală:**
1. Ai profituri/pierderi zilnice: [-200, 100, -300, 400, -100, 200, 100, -500, 400]
2. Parcurgi zilele și calculezi profitul cumulativ
3. Dacă profitul cumulativ devine negativ, "resetezi" și începi o nouă perioadă (nu are sens să continui cu o pierdere)
4. Ții minte profitul maxim găsit până acum
5. Când găsești o perioadă cu profit pozitiv mai mare, actualizezi maximul

**Exemplu concret:**
- Zile: [-2, 1, -3, 4, -1, 2, 1, -5, 4]
- Profit cumulativ: -2 → -1 → -4 → 0 (reset) → 4 → 3 → 5 → 6 → 1
- Profit maxim: 6 (perioada [4, -1, 2, 1])

### 💡 Hinturi pentru Cod

1. **Folosește Kadane's Algorithm**:
   - `currentSum = 0`, `maxSum = nums[0]`
   - Pentru fiecare element:
     - `currentSum = max(nums[i], currentSum + nums[i])`
     - Dacă `currentSum` devine negativ, resetează-l la 0 (sau la `nums[i]`)
     - `maxSum = max(maxSum, currentSum)`
2. **Logica**: Dacă suma curentă devine negativă, nu are sens să continui cu acea perioadă

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Maximum Sum Circular Subarray (LeetCode 918)

### 📖 Descrierea Problemei
Găsește suma maximă a unui subarray într-un array circular.

**Exemplu:**
- Input: `nums = [5,-3,5]`
- Output: `10` (subarray [5,5] care include și elementul de la sfârșit și început)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire perioadă cu profit maxim într-un an circular**

Ai un magazin și profiturile se repetă anual (circular). Vrei să găsești perioada de 12 luni consecutive cu profit maxim, dar poți începe de la orice lună (inclusiv decembrie și continuând în ianuarie).

**Cum ai rezolva problema reală:**
1. Ai două cazuri:
   - Subarray-ul maxim este în interiorul array-ului (folosești Kadane normal)
   - Subarray-ul maxim "înconjoară" array-ul (de la sfârșit la început)
2. Pentru al doilea caz, calculezi suma totală minus suma minimă a subarray-ului

### 💡 Hinturi pentru Cod

1. **Folosește Kadane pentru ambele cazuri**:
   - Cazul 1: Kadane normal pentru suma maximă
   - Cazul 2: Kadane pentru suma minimă, apoi `totalSum - minSum`
   - Returnează maximul dintre cele două

**Complexitate:** O(n) timp, O(1) spațiu
