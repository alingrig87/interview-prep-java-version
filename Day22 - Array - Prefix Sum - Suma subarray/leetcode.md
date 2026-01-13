# Probleme LeetCode - Day 22: Prefix Sum - Sumă Subarray

## 🎯 Problema Recomandată: Contiguous Array (LeetCode 525)

### 📖 Descrierea Problemei
Găsește lungimea maximă a unui subarray continuu cu număr egal de 0 și 1.

**Exemplu:**
- Input: `nums = [0,1,0]`
- Output: `2` (subarray [0,1] sau [1,0] are lungimea 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire secvență echilibrată de răspunsuri**

Ai un test cu răspunsuri corecte (1) și greșite (0). Vrei să găsești cea mai lungă secvență consecutivă cu număr egal de răspunsuri corecte și greșite.

**Cum ai rezolva problema reală:**
1. Transformă 0 în -1 și 1 în +1 (sau invers)
2. Calculează prefix sum
3. Dacă prefix sum la două poziții diferite este același, înseamnă că între ele suma este 0 (număr egal de 0 și 1)
4. Găsești distanța maximă între poziții cu același prefix sum

**Exemplu concret:**
- Array: [0, 1, 0]
- Transformat: [-1, 1, -1]
- Prefix sum: [-1, 0, -1]
- Prefix sum -1 apare la indici 0 și 2 → distanța = 2 - 0 = 2

### 💡 Hinturi pentru Cod

1. **Folosește Prefix Sum cu Hash Map**:
   - Transformă 0 în -1, 1 rămâne 1
   - Calculează prefix sum
   - Folosește hash map pentru a ține prima apariție a fiecărui prefix sum
   - Dacă găsești un prefix sum văzut anterior, actualizează lungimea maximă

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Maximum Size Subarray Sum Equals k (LeetCode 325)

### 📖 Descrierea Problemei
Găsește lungimea maximă a unui subarray cu suma egală cu k.

**Exemplu:**
- Input: `nums = [1,-1,5,-2,3]`, `k = 3`
- Output: `4` (subarray [1,-1,5,-2] are suma 3 și lungimea 4)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire perioadă cu profit total fix și cea mai lungă durată**

Ai un magazin și vrei să găsești cea mai lungă perioadă consecutivă cu profitul total exact k.

**Cum ai rezolva problema reală:**
1. Calculează prefix sum
2. Pentru fiecare poziție j, caută prima poziție i unde `prefix[i] = prefix[j] - k`
3. Lungimea subarray-ului = j - i
4. Găsești lungimea maximă

### 💡 Hinturi pentru Cod

1. **Folosește Prefix Sum cu Hash Map**:
   - Calculează prefix sum
   - Pentru fiecare `prefix[j]`, caută `prefix[i] = prefix[j] - k` în hash map
   - Dacă există, actualizează lungimea maximă cu `j - i`
   - Păstrează doar prima apariție a fiecărui prefix sum în hash map

**Complexitate:** O(n) timp, O(n) spațiu
