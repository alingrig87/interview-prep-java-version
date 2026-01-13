# Probleme LeetCode - Day 69: Hash Table - Subarray Sum

## 🎯 Problema Recomandată: Subarray Sum Equals K (LeetCode 560)

### 📖 Descrierea Problemei
Găsește numărul de subarray-uri cu suma egală cu k (folosind prefix sum și hash map).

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
4. Folosești hash map pentru a număra câte prefix sum-uri anterioare au valoarea necesară

**Exemplu concret:**
- Profituri: [1, 1, 1], k = 2
- Prefix sum: [0, 1, 2, 3]
- Pentru prefix[3] = 3, căutăm prefix[i] = 3 - 2 = 1 → găsit la index 1 → subarray [1, 2]
- Pentru prefix[2] = 2, căutăm prefix[i] = 2 - 2 = 0 → găsit la index 0 → subarray [0, 1]
- Total: 2 subarray-uri

### 💡 Hinturi pentru Cod

1. **Folosește Prefix Sum cu Hash Map**:
   - Calculează prefix sum pe măsură ce parcurgi
   - Pentru fiecare `prefix[j]`, caută dacă există `prefix[i] = prefix[j] - k`
   - Folosește hash map pentru a număra câte prefix sum-uri anterioare au valoarea necesară
   - Incrementează contorul cu numărul de apariții

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Continuous Subarray Sum (LeetCode 523)

### 📖 Descrierea Problemei
Verifică dacă există un subarray continuu cu suma multiplu de k.

**Exemplu:**
- Input: `nums = [23,2,4,6,7]`, `k = 6`
- Output: `true` (subarray [2,4] are suma 6, multiplu de 6)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire perioadă cu profit total multiplu de o sumă**

Ai un magazin și vrei să verifici dacă există o perioadă consecutivă cu profitul total multiplu de k.

**Cum ai rezolva problema reală:**
1. Similar cu Subarray Sum Equals K, dar verifici dacă `prefix[j] - prefix[i]` este multiplu de k
2. Folosești proprietatea: dacă `prefix[j] % k == prefix[i] % k`, atunci `prefix[j] - prefix[i]` este multiplu de k
3. Folosești hash map pentru a verifica dacă același rest modulo k a fost văzut anterior

### 💡 Hinturi pentru Cod

1. **Folosește Prefix Sum cu Hash Map pentru resturi modulo**:
   - Calculează prefix sum și restul modulo k
   - Dacă același rest a fost văzut anterior (cu distanță >= 2), există subarray valid

**Complexitate:** O(n) timp, O(n) spațiu
