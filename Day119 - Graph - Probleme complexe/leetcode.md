# Probleme LeetCode - Day 119: Graph - Probleme Complexe

## 🎯 Problema Recomandată: Critical Connections in a Network (LeetCode 1192)

### 📖 Descrierea Problemei
Găsește toate muchiile critice (bridge-uri) într-un graph neorientat.

**Exemplu:**
- Input: `n = 4`, `connections = [[0,1],[1,2],[2,0],[1,3]]`
- Output: `[[1,3]]` (muchia [1,3] este critică)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire legături critice într-o rețea**

Ai o rețea de comunicare și vrei să găsești legăturile critice (dacă se întrerup, rețeaua se împarte în două părți).

**Cum ai rezolva problema reală:**
1. O muchie este critică dacă, după eliminarea ei, graph-ul se împarte în două componente conexe
2. Folosești algoritmul lui Tarjan pentru a găsi bridge-uri:
   - Parcurge graph-ul cu DFS
   - Calculează `low[]` și `disc[]` pentru fiecare nod
   - O muchie (u, v) este bridge dacă `low[v] > disc[u]`

**Exemplu concret:**
- Graph: 0 — 1 — 3
         \ /
          2
- Muchia [1,3]: dacă o elimini, nodul 3 devine izolat → critică!

### 💡 Hinturi pentru Cod

1. **Folosește Algoritmul lui Tarjan**:
   - `disc[]`: timpul de descoperire
   - `low[]`: cel mai mic timp de descoperire accesibil
   - DFS: dacă `low[v] > disc[u]`, muchia (u, v) este bridge

**Complexitate:** O(n + m) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Redundant Connection (LeetCode 684)

### 📖 Descrierea Problemei
Găsește prima muchie redundantă care creează un ciclu într-un graph neorientat.

**Exemplu:**
- Input: `edges = [[1,2],[1,3],[2,3]]`
- Output: `[2,3]` (muchia [2,3] creează ciclu)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire legătură redundantă într-o rețea**

Ai o rețea și vrei să găsești prima legătură care creează un ciclu (redundantă).

**Cum ai rezolva problema reală:**
1. Folosești Union-Find (Disjoint Set) pentru a detecta cicluri:
   - Pentru fiecare muchie, verifici dacă nodurile sunt deja în același set
   - Dacă da, muchia creează ciclu (redundantă)
   - Dacă nu, unești seturile

### 💡 Hinturi pentru Cod

1. **Folosește Union-Find**:
   - Pentru fiecare muchie, dacă nodurile sunt în același set, muchia este redundantă
   - Altfel, unește seturile

**Complexitate:** O(n) timp cu Union-Find optimizat, O(n) spațiu
