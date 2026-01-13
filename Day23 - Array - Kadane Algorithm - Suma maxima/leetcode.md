# Probleme LeetCode - Day 23: Kadane's Algorithm - Sumă Maximă

## 🎯 Problema Recomandată: Maximum Subarray (LeetCode 53)

### 📖 Descrierea Problemei
Găsește suma maximă a unui subarray continuu folosind Kadane's Algorithm.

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
5. Când găsești o perioadă cu profit pozitiv mai mare, actualizează maximul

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

## 🎯 Problema Suplimentară: Best Time to Buy and Sell Stock (LeetCode 121)

### 📖 Descrierea Problemei
Găsește profitul maxim dintr-o tranzacție (cumpără o dată, vinde o dată).

**Exemplu:**
- Input: `prices = [7,1,5,3,6,4]`
- Output: `5` (cumpără la 1, vinde la 6, profit = 5)

### 🌍 Paralele cu Viața Reală

**Analogia: Trading acțiuni pentru profit maxim**

Ai prețurile zilnice ale unei acțiuni și vrei să găsești cea mai bună zi pentru cumpărare și cea mai bună zi pentru vânzare (cumpără înainte de vânzare) pentru profit maxim.

**Cum ai rezolva problema reală:**
1. Ai prețuri zilnice: [7, 1, 5, 3, 6, 4]
2. Pentru fiecare zi de vânzare, calculezi profitul dacă ai cumpărat la prețul minim anterior
3. Ții minte prețul minim văzut până acum
4. Profit maxim = max(profit maxim, preț curent - preț minim)

### 💡 Hinturi pentru Cod

1. **Folosește o variantă de Kadane**:
   - `minPrice = prices[0]`, `maxProfit = 0`
   - Pentru fiecare preț:
     - `maxProfit = max(maxProfit, price - minPrice)`
     - `minPrice = min(minPrice, price)`

**Complexitate:** O(n) timp, O(1) spațiu
