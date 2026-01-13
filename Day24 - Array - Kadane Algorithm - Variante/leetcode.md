# Probleme LeetCode - Day 24: Kadane's Algorithm - Variante

## 🎯 Problema Recomandată: Maximum Product Subarray (LeetCode 152)

### 📖 Descrierea Problemei
Găsește produsul maxim al unui subarray continuu (varianta Kadane pentru produs).

**Exemplu:**
- Input: `nums = [2,3,-2,4]`
- Output: `6` (subarray [2,3] are produsul maxim)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire perioadă cu multiplicator de profit maxim**

Ai un magazin și calculezi un "multiplicator de profit" zilnic (poate fi pozitiv sau negativ). Vrei să găsești perioada consecutivă cu multiplicatorul total maxim.

**Cum ai rezolva problema reală:**
1. Ai multiplicatori: [2, 3, -2, 4]
2. Similar cu Kadane, dar pentru produs:
   - Dacă un număr negativ apare, poate transforma un produs mic negativ într-unul mare pozitiv
   - Trebuie să ții minte atât produsul maxim, cât și minim (pentru numere negative)
3. Pentru fiecare element:
   - Calculează produsul maxim și minim până acum
   - Actualizează produsul maxim global

**Exemplu concret:**
- Array: [2, 3, -2, 4]
- Produs maxim până la index 0: 2, minim: 2
- Produs maxim până la index 1: 6, minim: 6
- Produs maxim până la index 2: -12 (dar minim devine -12, maxim rămâne 6)
- Produs maxim până la index 3: 48 (minim * -2 * 4 = 48), maxim = 48

### 💡 Hinturi pentru Cod

1. **Folosește Kadane modificat pentru produs**:
   - `maxProd = nums[0]`, `minProd = nums[0]`, `result = nums[0]`
   - Pentru fiecare element:
     - Dacă elementul este negativ, schimbă `maxProd` cu `minProd`
     - `maxProd = max(nums[i], maxProd * nums[i])`
     - `minProd = min(nums[i], minProd * nums[i])`
     - `result = max(result, maxProd)`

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
   - Returnează maximul dintre cele două (dar atenție la cazul când toate numerele sunt negative)

**Complexitate:** O(n) timp, O(1) spațiu
