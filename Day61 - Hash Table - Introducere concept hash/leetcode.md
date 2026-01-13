# Probleme LeetCode - Day 61: Hash Table - Introducere Concept Hash

## 🎯 Problema Recomandată: Two Sum (LeetCode 1)

### 📖 Descrierea Problemei
Găsește doi indici astfel încât suma elementelor la acești indici să fie egală cu target.

**Exemplu:**
- Input: `nums = [2,7,11,15]`, `target = 9`
- Output: `[0,1]` (nums[0] + nums[1] = 2 + 7 = 9)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire două produse cu preț total fix**

Ai un magazin cu produse la prețuri diferite și vrei să găsești două produse care împreună costă exact o sumă țintă (de exemplu, 100 lei).

**Cum ai rezolva problema reală:**
1. Ai produsele cu prețuri: [20, 70, 110, 150], țintă = 90
2. Folosești un hash map (dicționar) pentru a ține minte prețurile văzute:
   - Pentru fiecare preț, calculezi prețul complementar necesar: `complement = țintă - preț_curent`
   - Verifici dacă complementul a fost văzut deja în hash map
   - Dacă da, ai găsit perechea!
   - Dacă nu, adaugi prețul curent în hash map cu indexul său
3. Rezultat: [0, 1] (produsele la indici 0 și 1)

**Exemplu concret:**
- Prețuri: [2, 7, 11, 15], țintă = 9
- Preț 2: complement = 9 - 2 = 7, nu e în map → adaugă {2: 0}
- Preț 7: complement = 9 - 7 = 2, este în map la index 0 → găsit! [0, 1]

### 💡 Hinturi pentru Cod

1. **Folosește Hash Map**:
   - `map`: hash map care mapează valoare → index
   - Pentru fiecare element `nums[i]`:
     - `complement = target - nums[i]`
     - Dacă `complement` este în map, returnează `[map[complement], i]`
     - Altfel, `map[nums[i]] = i`

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Contains Duplicate (LeetCode 217)

### 📖 Descrierea Problemei
Verifică dacă un array conține duplicate.

**Exemplu:**
- Input: `nums = [1,2,3,1]`
- Output: `true` (1 apare de două ori)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare duplicate într-o listă de contacte**

Ai o listă de contacte și vrei să verifici rapid dacă există duplicate (același nume de două ori).

**Cum ai rezolva problema reală:**
1. Folosești un hash set pentru a ține minte contactele văzute
2. Pentru fiecare contact, verifici dacă este deja în set
3. Dacă da, există duplicate
4. Dacă nu, adaugi contactul în set

### 💡 Hinturi pentru Cod

1. **Folosește Hash Set**:
   - `set`: hash set pentru elemente văzute
   - Pentru fiecare element, dacă este în set, returnează `true`
   - Altfel, adaugă-l în set
   - Dacă ajungi la sfârșit, returnează `false`

**Complexitate:** O(n) timp, O(n) spațiu
