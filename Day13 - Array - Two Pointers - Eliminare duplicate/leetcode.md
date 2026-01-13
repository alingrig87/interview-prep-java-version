# Probleme LeetCode - Day 13: Two Pointers - Eliminare Duplicate

## 🎯 Problema Recomandată: Remove Duplicates from Sorted Array (LeetCode 26)

### 📖 Descrierea Problemei
Șterge duplicatele dintr-un array sortat, păstrând doar o singură copie a fiecărui element unic. Returnează numărul de elemente unice.

**Exemplu:**
- Input: `nums = [1,1,2]`
- Output: `2`, `nums = [1,2,_]`

### 🌍 Paralele cu Viața Reală

**Analogia: Curățare listă de contacte duplicate**

Ai o listă de contacte sortate alfabetic, dar unele sunt duplicate. Vrei să păstrezi doar o singură copie a fiecărui contact.

**Cum ai rezolva problema reală:**
1. Ai lista sortată: [Ana, Ana, Bogdan, Cristian, Cristian, Cristian]
2. Folosești un pointer `slow` care indică poziția unde pui următorul element unic
3. Folosești un pointer `fast` care parcurge lista
4. Când `fast` găsește un element diferit de cel de la `slow`, mută elementul la `slow+1`
5. Continuă până când `fast` ajunge la sfârșit

**Exemplu concret:**
- Lista: [Ana, Ana, Bogdan, Cristian, Cristian]
- slow=0 (Ana), fast=1 (Ana) → duplicat, continuă
- slow=0 (Ana), fast=2 (Bogdan) → diferit, mută Bogdan la slow+1
- Rezultat: [Ana, Bogdan, Cristian, _, _]

### 💡 Hinturi pentru Cod

1. **Folosește Two Pointers**:
   - `slow = 0` (poziția următorului element unic)
   - `fast = 1` (parcurge array-ul)
   - Cât timp `fast < n`:
     - Dacă `nums[fast] != nums[slow]`, incrementează `slow` și pune `nums[fast]` la `nums[slow]`
     - `fast++`
   - Returnează `slow + 1` (numărul de elemente unice)

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Move Zeroes (LeetCode 283)

### 📖 Descrierea Problemei
Mută toate zerourile la sfârșitul array-ului, păstrând ordinea elementelor non-zero.

**Exemplu:**
- Input: `nums = [0,1,0,3,12]`
- Output: `[1,3,12,0,0]`

### 🌍 Paralele cu Viața Reală

**Analogia: Organizare produse în depozit**

Ai un depozit cu produse și cutii goale (zero-uri). Vrei să muți toate cutiile goale la sfârșit, păstrând produsele în ordinea lor la început.

**Cum ai rezolva problema reală:**
1. Folosești un pointer `slow` care indică poziția unde pui următorul produs non-zero
2. Folosești un pointer `fast` care parcurge depozitul
3. Când `fast` găsește un produs non-zero, îl muți la poziția `slow`
4. După ce ai mutat toate produsele, umple restul cu zero-uri

### 💡 Hinturi pentru Cod

1. **Folosește Two Pointers**:
   - `slow = 0` (poziția următorului element non-zero)
   - `fast = 0` (parcurge array-ul)
   - Cât timp `fast < n`:
     - Dacă `nums[fast] != 0`, pune `nums[fast]` la `nums[slow]` și `slow++`
     - `fast++`
   - Umple restul (de la `slow` la `n-1`) cu zero-uri

**Complexitate:** O(n) timp, O(1) spațiu
