# Probleme LeetCode - Day 173: Greedy - Greedy pe Arrays

## 🎯 Problema Recomandată: Jump Game (LeetCode 55)

### 📖 Descrierea Problemei
Verifică dacă poți ajunge la ultimul index (fiecare element indică distanța maximă de salt).

**Exemplu:**
- Input: `nums = [2,3,1,1,4]`
- Output: `true` (poți ajunge: 0→1→4)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă poți ajunge la destinație**

Ai o serie de platforme și fiecare platformă îți spune cât de departe poți sări. Vrei să verifici dacă poți ajunge la ultima platformă.

**Cum ai rezolva problema reală:**
1. Strategie greedy: ții minte cea mai departe poziție accesibilă
2. Pentru fiecare poziție, actualizezi distanța maximă: `maxReach = max(maxReach, i + nums[i])`
3. Dacă `i > maxReach`, nu poți ajunge la poziția i → returnează false
4. Dacă `maxReach >= n-1`, poți ajunge la destinație → returnează true

**Exemplu concret:**
- nums = [2, 3, 1, 1, 4]
- i=0: maxReach = max(0, 0+2) = 2
- i=1: maxReach = max(2, 1+3) = 4 (poți ajunge la destinație!)
- Rezultat: true

### 💡 Hinturi pentru Cod

1. **Folosește Greedy**:
   - `maxReach = 0`
   - Pentru `i` de la 0 la n-1:
     - Dacă `i > maxReach`, returnează false
     - `maxReach = max(maxReach, i + nums[i])`
     - Dacă `maxReach >= n-1`, returnează true
   - Returnează true

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Jump Game II (LeetCode 45)

### 📖 Descrierea Problemei
Găsește numărul minim de salturi pentru a ajunge la ultimul index.

**Exemplu:**
- Input: `nums = [2,3,1,1,4]`
- Output: `2` (2 salturi: 0→1→4)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire număr minim de salturi**

Similar cu Jump Game, dar vrei să minimizezi numărul de salturi.

**Cum ai rezolva problema reală:**
1. Strategie greedy: la fiecare pas, alege saltul care te duce cel mai departe
2. `jumps = 0`, `currentEnd = 0`, `farthest = 0`
3. Pentru fiecare poziție, actualizezi `farthest`
4. Când ajungi la `currentEnd`, faci un salt și actualizezi `currentEnd = farthest`

### 💡 Hinturi pentru Cod

1. **Folosește Greedy**:
   - `jumps = 0`, `currentEnd = 0`, `farthest = 0`
   - Pentru `i` de la 0 la n-2:
     - `farthest = max(farthest, i + nums[i])`
     - Dacă `i == currentEnd`: `jumps++`, `currentEnd = farthest`
   - Returnează `jumps`

**Complexitate:** O(n) timp, O(1) spațiu
