# Probleme LeetCode - Day 109: Graph - Detectare Ciclu

## 🎯 Problema Recomandată: Course Schedule (LeetCode 207)

### 📖 Descrierea Problemei
Verifică dacă poți finaliza toate cursurile (detectare ciclu în graph direcționat).

**Exemplu:**
- Input: `numCourses = 2`, `prerequisites = [[1,0]]`
- Output: `true` (poți finaliza cursurile)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă poți finaliza toate cursurile**

Ai cursuri cu prerequisituri și vrei să verifici dacă poți finaliza toate cursurile (fără dependențe circulare).

**Cum ai rezolva problema reală:**
1. Construiește graph direcționat: curs → prerequisit
2. Verifică dacă există cicluri (folosind DFS cu colorare):
   - Alb (nevizitat): nodul nu a fost vizitat
   - Gri (în procesare): nodul este în procesare (am început DFS pentru el)
   - Negru (finalizat): nodul a fost complet procesat
3. Dacă găsești un nod gri în timpul DFS, există ciclu (dependență circulară)

**Exemplu concret:**
- Cursuri: 0, 1
- Prerequisituri: [1,0] (cursul 1 necesită cursul 0)
- Graph: 1 → 0 (fără ciclu) → poți finaliza
- Dacă ar fi: [1,0], [0,1] → ciclu → nu poți finaliza

### 💡 Hinturi pentru Cod

1. **Folosește DFS cu Colorare**:
   - `color[]`: array pentru culoarea fiecărui nod (0=alb, 1=gri, 2=negru)
   - Funcție `hasCycle(node)`:
     - Dacă `color[node] == 1` (gri), returnează `true` (ciclu)
     - Dacă `color[node] == 2` (negru), returnează `false` (deja procesat)
     - Setează `color[node] = 1` (gri)
     - Pentru fiecare vecin, apelează recursiv `hasCycle`
     - Setează `color[node] = 2` (negru)
     - Returnează `false`

**Complexitate:** O(n + m) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Course Schedule II (LeetCode 210)

### 📖 Descrierea Problemei
Găsește ordinea de finalizare a cursurilor (topological sort).

**Exemplu:**
- Input: `numCourses = 4`, `prerequisites = [[1,0],[2,0],[3,1],[3,2]]`
- Output: `[0,2,1,3]` (ordinea de finalizare)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire ordine de finalizare cursuri**

Similar cu problema anterioară, dar vrei să găsești ordinea în care trebuie finalizate cursurile.

**Cum ai rezolva problema reală:**
1. Folosești topological sort (DFS sau BFS):
   - Găsește nodurile fără prerequisituri (grad intrare 0)
   - Adaugă-le la rezultat
   - Elimină-le din graph și continuă

### 💡 Hinturi pentru Cod

1. **Folosește Topological Sort**:
   - Calculează gradele de intrare
   - BFS: adaugă nodurile cu grad 0 în coadă
   - Elimină nodurile și actualizează gradele
   - Continuă până când toate nodurile sunt procesate

**Complexitate:** O(n + m) timp, O(n) spațiu
