# Probleme LeetCode - Day 114: Graph - Probleme Shortest Path

## 🎯 Problema Recomandată: Cheapest Flights Within K Stops (LeetCode 787)

### 📖 Descrierea Problemei
Găsește prețul minim pentru un zbor cu cel mult k opriri (varianta Dijkstra cu limitare).

**Exemplu:**
- Input: `n = 3`, `flights = [[0,1,100],[1,2,100],[0,2,500]]`, `src = 0`, `dst = 2`, `k = 1`
- Output: `200` (prețul minim cu cel mult 1 oprire)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire zbor cel mai ieftin cu limitare opriri**

Ai o rețea de zboruri și vrei să găsești zborul cel mai ieftin cu cel mult k opriri.

**Cum ai rezolva problema reală:**
1. Similar cu Dijkstra, dar ții minte și numărul de opriri
2. Priority queue: (preț, nod, opriri)
3. Nu explorezi căi cu mai mult de k opriri
4. Când ajungi la destinație, returnează prețul

**Exemplu concret:**
- Zboruri: 0 →(100) 1, 1 →(100) 2, 0 →(500) 2
- Sursă: 0, Destinație: 2, k = 1
- Calea 1: 0 → 2 (direct, 500, 0 opriri) → valid
- Calea 2: 0 → 1 → 2 (200, 1 oprire) → valid, mai ieftin!
- Rezultat: 200

### 💡 Hinturi pentru Cod

1. **Folosește Dijkstra cu Limitare Opriri**:
   - Priority queue: (preț, nod, opriri)
   - Dacă opriri > k, sari peste
   - Când ajungi la destinație, returnează prețul
   - Relaxează: dacă găsești o cale mai ieftină cu același număr de opriri sau mai puține

**Complexitate:** O((n + m) log n) timp, O(n + m) spațiu

---

## 🎯 Problema Suplimentară: Path With Minimum Effort (LeetCode 1631)

### 📖 Descrierea Problemei
Găsește calea cu efort minim într-un grid (diferența maximă de înălțimi pe cale este minimă).

**Exemplu:**
- Input: `heights = [[1,2,2],[3,8,2],[5,3,5]]`
- Output: `2` (efortul minim)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cale cu diferență minimă de înălțimi**

Ai un teren cu înălțimi diferite și vrei să găsești calea unde diferența maximă de înălțimi este minimă.

**Cum ai rezolva problema reală:**
1. Similar cu Dijkstra, dar minimizezi diferența maximă de înălțimi pe cale
2. Priority queue: (diferență_maximă, row, col)
3. Relaxează muchiile: `effort[vecin] = min(effort[vecin], max(effort[nod], abs(heights[nod] - heights[vecin])))`

### 💡 Hinturi pentru Cod

1. **Folosește Dijkstra Modificat**:
   - Priority queue: (efort_maxim, row, col)
   - Efort = diferența maximă de înălțimi pe cale
   - Relaxează: `effort[vecin] = min(effort[vecin], max(effort[nod], abs(heights[nod] - heights[vecin])))`

**Complexitate:** O(m*n log(m*n)) timp, O(m*n) spațiu
