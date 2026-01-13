# Probleme LeetCode - Day 190: Probleme Mixte - Interviuri Reale

## 🎯 Problema Recomandată: Two Sum (LeetCode 1)

### 📖 Descrierea Problemei
Găsește doi indici ai căror elemente sumă la target (problemă clasică de interviu).

**Exemplu:**
- Input: `nums = [2,7,11,15]`, `target = 9`
- Output: `[0,1]` (nums[0] + nums[1] = 2 + 7 = 9)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire două produse cu preț total fix**

Ai un magazin cu produse și vrei să găsești două produse care împreună costă exact o sumă țintă.

**Cum ai rezolva problema reală:**
1. Folosești Hash Map pentru acces rapid:
   - Parcurge array-ul o singură dată
   - Pentru fiecare element, calculează complementul: `complement = target - nums[i]`
   - Verifică dacă complementul este în hash map
   - Dacă da, ai găsit perechea
   - Dacă nu, adaugă elementul curent în hash map

**Exemplu concret:**
- nums = [2, 7, 11, 15], target = 9
- i=0: complement = 9-2 = 7, 7 nu este în map → adaugă {2: 0}
- i=1: complement = 9-7 = 2, 2 este în map → găsit! [0, 1]

### 💡 Hinturi pentru Cod

1. **Folosește Hash Map**:
   - `map`: hash map pentru `{num: index}`
   - Pentru `i` de la 0 la n-1:
     - `complement = target - nums[i]`
     - Dacă `complement` este în map, returnează `[map[complement], i]`
     - Altfel, `map[nums[i]] = i`
   - Returnează `[]` dacă nu găsește

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Three Sum (LeetCode 15)

### 📖 Descrierea Problemei
Găsește toate tripletele unice care sumă la 0 (varianta Three Sum).

**Exemplu:**
- Input: `nums = [-1,0,1,2,-1,-4]`
- Output: `[[-1,-1,2],[-1,0,1]]`

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire trei produse cu preț total zero**

Similar cu Two Sum, dar pentru trei elemente.

**Cum ai rezolva problema reală:**
1. Sortează array-ul
2. Pentru fiecare element, folosește Two Pointers pentru a găsi perechea care sumă la -element

### 💡 Hinturi pentru Cod

1. **Folosește Sortare + Two Pointers**:
   - Sortează nums
   - Pentru fiecare `i`, folosește Two Pointers pentru `i+1` și `n-1`

**Complexitate:** O(n²) timp, O(1) spațiu
