# Probleme LeetCode - Day 120: Recapitulare Graph

## 🎯 Problema Recomandată: Clone Graph (LeetCode 133)

### 📖 Descrierea Problemei
Clonează un graph neorientat (creează o copie completă).

**Exemplu:**
- Input: `adjList = [[2,4],[1,3],[2,4],[1,3]]`
- Output: o copie nouă a graph-ului

### 🌍 Paralele cu Viața Reală

**Analogia: Copiere rețea de prieteni**

Ai o rețea de prieteni (graph) și vrei să creezi o copie completă a rețelei.

**Cum ai rezolva problema reală:**
1. Folosești DFS pentru a parcurge graph-ul original
2. Pentru fiecare nod, creezi un nod nou și îl păstrezi într-un hash map (original → copie)
3. Când găsești un nod deja clonat, folosești copia din hash map
4. Construiește legăturile între nodurile clonate

**Exemplu concret:**
- Graph: 1 → [2, 4], 2 → [1, 3], 3 → [2, 4], 4 → [1, 3]
- Clonează: creează noduri noi 1', 2', 3', 4' cu aceleași legături

### 💡 Hinturi pentru Cod

1. **Folosește DFS cu Hash Map**:
   - `map`: hash map pentru mapare nod original → nod clonat
   - Funcție `cloneNode(node)`:
     - Dacă nodul este deja clonat, returnează copia din map
     - Altfel, creează nod nou, adaugă-l în map
     - Clonează recursiv toți vecinii
     - Returnează nodul clonat

**Complexitate:** O(n + m) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Is Graph Bipartite? (LeetCode 785)

### 📖 Descrierea Problemei
Verifică dacă un graph neorientat este bipartit (poate fi colorat cu 2 culori).

**Exemplu:**
- Input: `graph = [[1,2,3],[0,2],[0,1,3],[0,2]]`
- Output: `false` (nu este bipartit)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă poți împărți un grup în două echipe**

Ai un grup de persoane și relații de prietenie. Vrei să verifici dacă poți împărți grupul în două echipe astfel încât prietenii să fie în echipe diferite.

**Cum ai rezolva problema reală:**
1. Folosești BFS sau DFS cu colorare:
   - Colorează nodul de start cu culoarea 0
   - Pentru fiecare vecin, colorează-l cu culoarea opusă (1)
   - Dacă găsești un vecin cu aceeași culoare, graph-ul nu este bipartit

### 💡 Hinturi pentru Cod

1. **Folosește BFS/DFS cu Colorare**:
   - `color[]`: array pentru culoarea fiecărui nod (0 sau 1)
   - Pentru fiecare componentă conexă, colorează nodurile alternativ
   - Dacă găsești conflict (vecini cu aceeași culoare), returnează `false`

**Complexitate:** O(n + m) timp, O(n) spațiu
