# Probleme LeetCode - Day 113: Graph - Dijkstra Teorie

## 🎯 Problema Recomandată: Network Delay Time (LeetCode 743)

### 📖 Descrierea Problemei
Găsește timpul minim pentru ca toate nodurile să primească semnalul de la un nod sursă (Dijkstra pentru graph ponderat).

**Exemplu:**
- Input: `times = [[2,1,1],[2,3,1],[3,4,1]]`, `n = 4`, `k = 2`
- Output: `2` (timpul minim pentru ca toate nodurile să primească semnalul)

### 🌍 Paralele cu Viața Reală

**Analogia: Răspândire mesaj în rețea cu timpi de transmisie**

Ai o rețea de calculatoare și vrei să știi cât timp durează până toate calculatoarele primesc un mesaj de la un calculator sursă.

**Cum ai rezolva problema reală:**
1. Ai un graph ponderat: fiecare muchie are un timp de transmisie
2. Folosești algoritmul lui Dijkstra pentru a găsi distanțele minime de la sursă la toate nodurile:
   - Începi cu sursa (distanță 0)
   - Pentru fiecare iterație, alege nodul cu distanța minimă nevizitat
   - Relaxează muchiile (actualizează distanțele vecinilor dacă găsești o cale mai scurtă)
   - Continuă până când toate nodurile sunt procesate
3. Timpul total = distanța maximă găsită (ultimul nod care primește mesajul)

**Exemplu concret:**
- Graph: 2 →(1) 1, 2 →(1) 3, 3 →(1) 4
- Sursă: 2
- Dijkstra: dist[2]=0 → relaxează: dist[1]=1, dist[3]=1 → relaxează: dist[4]=2
- Timp total: max(1,1,2) = 2

### 💡 Hinturi pentru Cod

1. **Folosește Dijkstra's Algorithm**:
   - `dist[]`: array pentru distanțe minime, inițializat cu infinit
   - `dist[k] = 0` (sursă)
   - Priority queue (min heap) pentru (distanță, nod)
   - Pentru fiecare nod din queue:
     - Dacă este deja procesat, continuă
     - Pentru fiecare vecin, relaxează muchia: `dist[vecin] = min(dist[vecin], dist[nod] + weight)`
     - Adaugă vecinul în queue
   - Returnează distanța maximă (sau -1 dacă există noduri inaccesibile)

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
