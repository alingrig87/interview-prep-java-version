# Probleme LeetCode - Day 16: Sliding Window - Introducere

## 🎯 Problema Recomandată: Maximum Average Subarray I (LeetCode 643)

### 📖 Descrierea Problemei
Găsește subarray-ul de lungime `k` cu media maximă.

**Exemplu:**
- Input: `nums = [1,12,-5,-6,50,3]`, `k = 4`
- Output: `12.75` (subarray [12,-5,-6,50] are media maximă)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire perioadă cu profit mediu maxim**

Ai un magazin și înregistrezi profitul zilnic. Vrei să găsești perioada de k zile consecutive cu profitul mediu maxim.

**Cum ai rezolva problema reală:**
1. Ai profituri zilnice: [100, 1200, -500, -600, 5000, 300]
2. Calculezi profitul pentru primele k zile (de exemplu, 4 zile): 100+1200-500-600 = 200
3. "Glisezi" fereastra cu o zi: scazi prima zi (100) și adaugi următoarea (5000)
4. Noua sumă: 200 - 100 + 5000 = 5100 (mai mare!)
5. Continuă până când ai parcurs toate ferestrele posibile
6. Media maximă = suma maximă / k

**Exemplu concret:**
- Zile: [1, 12, -5, -6, 50, 3], k = 4
- Fereastra 1: [1,12,-5,-6] → suma = 2, media = 0.5
- Fereastra 2: [12,-5,-6,50] → suma = 51, media = 12.75 (maxim!)

### 💡 Hinturi pentru Cod

1. **Folosește Sliding Window**:
   - Calculează suma primei ferestre de lungime k
   - `maxSum = windowSum`
   - Pentru fiecare următor element:
     - `windowSum = windowSum - nums[i-k] + nums[i]` (scade primul, adaugă noul)
     - `maxSum = max(maxSum, windowSum)`
   - Returnează `maxSum / k`

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Subarray Sum Equals K (LeetCode 560) - varianta cu sliding window

### 📖 Descrierea Problemei
Găsește numărul de subarray-uri cu suma egală cu k.

**Exemplu:**
- Input: `nums = [1,1,1]`, `k = 2`
- Output: `2` (subarray-urile [1,1] și [1,1])

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire perioade cu profit total fix**

Ai un magazin și vrei să găsești câte perioade consecutive au profitul total exact k.

**Cum ai rezolva problema reală:**
1. Parcurgi profiturile zilnice
2. Pentru fiecare poziție de start, calculezi sumele tuturor subarray-urilor care încep acolo
3. Când suma devine k, incrementezi contorul
4. Continuă până când ai parcurs toate posibilitățile

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Sliding Window** (pentru array-uri cu numere pozitive):
   - Pentru fiecare poziție de start, extinde fereastra până când suma >= k
   - Dacă suma == k, incrementează contorul
2. **Metoda 2 - Prefix Sum** (mai eficient, vei învăța mai târziu):
   - Folosește hash map pentru a număra sumele prefix

**Complexitate:** O(n²) timp cu sliding window, O(n) cu prefix sum
