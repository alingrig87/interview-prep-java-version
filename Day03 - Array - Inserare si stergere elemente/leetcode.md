# Probleme LeetCode - Day 03: Inserare și Ștergere Elemente

## 🎯 Problema Recomandată: Remove Element (LeetCode 27)

### 📖 Descrierea Problemei
Șterge toate aparițiile unui element dintr-un array și returnează noua lungime. Elementele rămase pot fi în orice ordine.

**Exemplu:**
- Input: `nums = [3,2,2,3]`, `val = 3`
- Output: `2`, `nums = [2,2,_,_]` (elementele 3 au fost șterse)

### 🌍 Paralele cu Viața Reală

**Analogia: Curățare dulap de haine**

Ai un dulap plin cu haine și vrei să scapi de toate tricourile roșii. Parcurgi hainele, păstrezi doar cele care NU sunt tricouri roșii, și le aranjezi la începutul dulapului.

**Cum ai rezolva problema reală:**
1. Ai un dulap (array) cu haine (elemente)
2. Vrei să elimini toate tricourile roșii (valoarea `val`)
3. Parcurgi hainele de la început
4. Când găsești o haină care NU este tricou roșu, o pui la începutul zonei "curate"
5. Continuă până când ai parcurs toate hainele
6. Rezultatul este numărul de haine păstrate

**Exemplu concret:**
- Dulap: [tricou roșu, pantaloni, tricou roșu, bluză]
- Elimini tricourile roșii
- Rezultat: [pantaloni, bluză, _, _] → 2 haine păstrate

### 💡 Hinturi pentru Cod

1. **Folosește un pointer `k`** care indică poziția unde pui următorul element valid
2. **Parcurge array-ul** cu un loop de la 0 la n-1
3. **Pentru fiecare element `nums[i]`**:
   - Dacă `nums[i] != val`, pune-l la poziția `k` și incrementează `k`
   - Dacă `nums[i] == val`, continuă (îl sari)
4. **Returnează `k`** (noua lungime)

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Remove Duplicates from Sorted Array (LeetCode 26)

### 📖 Descrierea Problemei
Șterge duplicatele dintr-un array sortat, păstrând doar o singură copie a fiecărui element unic. Returnează numărul de elemente unice.

**Exemplu:**
- Input: `nums = [1,1,2]`
- Output: `2`, `nums = [1,2,_]`

### 🌍 Paralele cu Viața Reală

**Analogia: Organizare fotografii duplicate**

Ai o galerie de fotografii sortate cronologic, dar unele sunt duplicate. Vrei să păstrezi doar o singură copie a fiecărei fotografii unice.

**Cum ai rezolva problema reală:**
1. Parcurgi fotografiile de la început
2. Prima fotografie o păstrezi întotdeauna
3. Pentru fiecare fotografie următoare: dacă este diferită de cea anterioară, o păstrezi
4. Dacă este identică cu cea anterioară, o sari (este duplicat)

### 💡 Hinturi pentru Cod

1. **Folosește un pointer `k`** pentru poziția următorului element unic
2. **Primul element** este întotdeauna unic, deci îl păstrezi (`k = 1`)
3. **Parcurge de la index 1** până la n-1
4. **Dacă `nums[i] != nums[i-1]`**: element nou, pune-l la `k` și incrementează `k`
5. **Dacă `nums[i] == nums[i-1]`**: duplicat, continuă

**Complexitate:** O(n) timp, O(1) spațiu
