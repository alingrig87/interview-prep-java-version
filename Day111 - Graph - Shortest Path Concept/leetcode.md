# Probleme LeetCode - Day 111: Graph - Shortest Path Concept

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
2. Folosești algoritmul lui Dijkstra pentru a găsi distanțele minime de la sursă la toate nodurile
3. Timpul total = distanța maximă găsită (ultimul nod care primește mesajul)

**Exemplu concret:**
- Graph: 2 →(1) 1, 2 →(1) 3, 3 →(1) 4
- Sursă: 2
- Distanțe: 2→1: 1, 2→3: 1, 2→4: 2 (prin 3)
- Timp total: max(1,1,2) = 2

### 💡 Hinturi pentru Cod

1. **Folosește Dijkstra's Algorithm**:
   - `dist[]`: array pentru distanțe minime
   - `dist[k] = 0` (sursă)
   - Priority queue (min heap) pentru (distanță, nod)
   - Pentru fiecare nod, relaxează muchiile și actualizează distanțele
   - Returnează distanța maximă (sau -1 dacă există noduri inaccesibile)

**Complexitate:** O((n + m) log n) timp, O(n + m) spațiu

---

## 🎯 Problema Suplimentară: Cheapest Flights Within K Stops (LeetCode 787)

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

### 💡 Hinturi pentru Cod

1. **Folosește Dijkstra cu Limitare Opriri**:
   - Priority queue: (preț, nod, opriri)
   - Dacă opriri > k, sari peste
   - Când ajungi la destinație, returnează prețul

**Complexitate:** O((n + m) log n) timp, O(n + m) spațiu
