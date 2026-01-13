# Probleme LeetCode - Day 10: Căutare Binară

## 🎯 Problema Recomandată: Binary Search (LeetCode 704)

### 📖 Descrierea Problemei
Caută un element într-un array sortat folosind căutare binară. Returnează indexul dacă există, altfel -1.

**Exemplu:**
- Input: `nums = [-1,0,3,5,9,12]`, `target = 9`
- Output: `4` (elementul 9 este la index 4)

### 🌍 Paralele cu Viața Reală

**Analogia: Căutare cuvânt în dicționar**

Ai un dicționar sortat alfabetic și vrei să găsești un cuvânt. Nu începi de la început și nu cauți liniar - deschizi dicționarul la mijloc!

**Cum ai rezolva problema reală:**
1. Deschizi dicționarul la mijloc (la litera M, de exemplu)
2. Dacă cuvântul tău este înainte de M, știi că este în prima jumătate
3. Dacă cuvântul tău este după M, știi că este în a doua jumătate
4. Repeti procesul pe jumătatea corectă
5. Continuă până găsești cuvântul sau confirmi că nu există

**Exemplu concret:**
- Cuvânt căutat: "ZEBRA"
- Deschizi la M → "ZEBRA" este după M → caută în a doua jumătate
- Deschizi la S → "ZEBRA" este după S → caută în ultimul sfert
- Găsești "ZEBRA"!

### 💡 Hinturi pentru Cod

1. **Folosește Binary Search**:
   - `left = 0`, `right = n - 1`
   - Cât timp `left <= right`:
     - `mid = (left + right) / 2`
     - Dacă `nums[mid] == target`, returnează `mid`
     - Dacă `nums[mid] < target`, `left = mid + 1`
     - Dacă `nums[mid] > target`, `right = mid - 1`
   - Dacă iese din loop, returnează -1

**Complexitate:** O(log n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Search Insert Position (LeetCode 35)

### 📖 Descrierea Problemei
Găsește poziția unde ar trebui inserat un element într-un array sortat (folosind binary search).

**Exemplu:**
- Input: `nums = [1,3,5,6]`, `target = 5`
- Output: `2` (elementul există la index 2)
- Input: `nums = [1,3,5,6]`, `target = 2`
- Output: `1` (ar trebui inserat la index 1)

### 🌍 Paralele cu Viața Reală

**Analogia: Inserare carte în bibliotecă sortată (eficient)**

Ai o bibliotecă cu cărți sortate și vrei să găsești rapid poziția unde să inserezi o carte nouă. Nu parcurgi toate cărțile - folosești binary search!

**Cum ai rezolva problema reală:**
1. Deschizi biblioteca la mijloc
2. Compară titlul cărții noi cu cartea de la mijloc
3. Dacă cartea ta vine înainte, caută în prima jumătate
4. Dacă cartea ta vine după, caută în a doua jumătate
5. Continuă până găsești poziția exactă

### 💡 Hinturi pentru Cod

1. **Folosește Binary Search modificat**:
   - Similar cu binary search normal
   - Când `left > right`, `left` este poziția de inserare
   - Sau returnează `left` direct când iese din loop

**Complexitate:** O(log n) timp, O(1) spațiu
