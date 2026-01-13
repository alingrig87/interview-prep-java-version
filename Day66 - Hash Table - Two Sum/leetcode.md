# Probleme LeetCode - Day 66: Hash Table - Two Sum

## 🎯 Problema Recomandată: Two Sum (LeetCode 1)

### 📖 Descrierea Problemei
Găsește doi indici astfel încât suma elementelor la acești indici să fie egală cu target.

**Exemplu:**
- Input: `nums = [2,7,11,15]`, `target = 9`
- Output: `[0,1]` (nums[0] + nums[1] = 2 + 7 = 9)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire două produse cu preț total fix**

Ai un magazin cu produse la prețuri diferite și vrei să găsești două produse care împreună costă exact o sumă țintă.

**Cum ai rezolva problema reală:**
1. Ai produsele cu prețuri: [20, 70, 110, 150], țintă = 90
2. Folosești un hash map pentru a ține minte prețurile văzute:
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

## 🎯 Problema Suplimentară: Two Sum II - Input Array Is Sorted (LeetCode 167)

### 📖 Descrierea Problemei
Găsește doi indici (1-indexed) astfel încât suma elementelor la acești indici să fie egală cu target. Array-ul este sortat.

**Exemplu:**
- Input: `numbers = [2,7,11,15]`, `target = 9`
- Output: `[1,2]` (numbers[0] + numbers[1] = 2 + 7 = 9)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire două produse cu preț total fix (produse sortate)**

Similar cu Two Sum, dar produsele sunt sortate după preț, deci poți folosi Two Pointers (mai eficient) sau hash map.

**Cum ai rezolva problema reală:**
1. Metoda 1 - Hash Map: similar cu Two Sum
2. Metoda 2 - Two Pointers: folosești doi pointeri (unul la început, unul la sfârșit) și ajustezi în funcție de sumă

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Hash Map**: similar cu Two Sum
2. **Metoda 2 - Two Pointers** (mai eficient pentru array sortat):
   - `left = 0`, `right = n - 1`
   - Cât timp `left < right`:
     - `sum = numbers[left] + numbers[right]`
     - Dacă `sum == target`, returnează `[left+1, right+1]`
     - Dacă `sum < target`, `left++`
     - Dacă `sum > target`, `right--`

**Complexitate:** O(n) timp cu ambele metode, O(1) spațiu cu Two Pointers
