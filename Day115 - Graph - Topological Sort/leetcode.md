# Probleme LeetCode - Day 115: Graph - Topological Sort

## 🎯 Problema Recomandată: Course Schedule II (LeetCode 210)

### 📖 Descrierea Problemei
Găsește ordinea de finalizare a cursurilor (topological sort).

**Exemplu:**
- Input: `numCourses = 4`, `prerequisites = [[1,0],[2,0],[3,1],[3,2]]`
- Output: `[0,2,1,3]` (ordinea de finalizare)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire ordine de finalizare cursuri**

Ai cursuri cu prerequisituri și vrei să găsești ordinea în care trebuie finalizate cursurile (fără să încalci prerequisiturile).

**Cum ai rezolva problema reală:**
1. Construiește graph direcționat: prerequisit → curs
2. Folosești topological sort (BFS cu grade de intrare):
   - Calculează gradele de intrare pentru fiecare nod
   - Găsește nodurile fără prerequisituri (grad intrare 0)
   - Adaugă-le la rezultat și elimină-le din graph
   - Actualizează gradele de intrare ale vecinilor
   - Continuă până când toate nodurile sunt procesate

**Exemplu concret:**
- Cursuri: 0, 1, 2, 3
- Prerequisituri: 1→0, 2→0, 3→1, 3→2
- Grade intrare: 0:0, 1:1, 2:1, 3:2
- Topological sort: 0 (grad 0) → 1,2 (grade 0 după eliminarea lui 0) → 3 (grad 0 după eliminarea lui 1,2)
- Rezultat: [0, 1, 2, 3] sau [0, 2, 1, 3]

### 💡 Hinturi pentru Cod

1. **Folosește Topological Sort (BFS cu Grade)**:
   - Calculează `inDegree[]` pentru fiecare nod
   - Queue pentru noduri cu `inDegree == 0`
   - Cât timp queue nu este gol:
     - Dequeue nod, adaugă-l la rezultat
     - Pentru fiecare vecin, decrementează `inDegree`
     - Dacă `inDegree[vecin] == 0`, adaugă-l în queue
   - Dacă rezultatul are n elemente, returnează-l; altfel, există ciclu

**Complexitate:** O(n + m) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Alien Dictionary (LeetCode 269)

### 📖 Descrierea Problemei
Găsește ordinea alfabetică a unui alfabet necunoscut (topological sort).

**Exemplu:**
- Input: `words = ["wrt","wrf","er","ett","rftt"]`
- Output: `"wertf"` (ordinea alfabetică)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire ordine alfabetică dintr-un dicționar străin**

Ai un dicționar într-o limbă necunoscută și vrei să deduci ordinea alfabetică a literelor.

**Cum ai rezolva problema reală:**
1. Compară cuvinte consecutive și găsește prima literă diferită
2. Construiește graph: litera din primul cuvânt → litera din al doilea cuvânt
3. Folosești topological sort pentru a găsi ordinea

### 💡 Hinturi pentru Cod

1. **Construiește Graph și Topological Sort**:
   - Compară cuvinte consecutive pentru a găsi relații de ordine
   - Construiește graph direcționat
   - Aplică topological sort

**Complexitate:** O(n*m) timp, O(1) spațiu (pentru alfabet fix)
