# Probleme LeetCode - Day 101: Graph - Introducere Reprezentări

## 🎯 Problema Recomandată: Find the Town Judge (LeetCode 997)

### 📖 Descrierea Problemei
Găsește "judecătorul" într-un oraș: toată lumea îl crede, dar el nu crede pe nimeni.

**Exemplu:**
- Input: `n = 2`, `trust = [[1,2]]`
- Output: `2` (persoana 2 este judecătorul)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire persoană de încredere într-un grup**

Ai un grup de persoane și relații de încredere. Vrei să găsești persoana pe care toți o cred, dar care nu crede pe nimeni.

**Cum ai rezolva problema reală:**
1. Ai un graph direcționat: persoana A crede persoana B (muchie de la A la B)
2. Judecătorul: are n-1 muchii care intră (toți îl cred), 0 muchii care ies (nu crede pe nimeni)
3. Folosești un array pentru a număra muchiile care intră și ies pentru fiecare persoană
4. Judecătorul: `inDegree == n-1` și `outDegree == 0`

**Exemplu concret:**
- Persoane: 1, 2
- Relații: 1 crede 2
- Persoana 1: inDegree = 0, outDegree = 1
- Persoana 2: inDegree = 1, outDegree = 0 → judecător!

### 💡 Hinturi pentru Cod

1. **Folosește Array pentru Grade**:
   - `inDegree[i]`: numărul de persoane care cred persoana i
   - `outDegree[i]`: numărul de persoane pe care le crede persoana i
   - Parcurge `trust` și actualizează gradele
   - Găsește persoana cu `inDegree == n-1` și `outDegree == 0`

**Complexitate:** O(n + m) timp, O(n) spațiu, unde m = numărul de muchii

---

## 🎯 Problema Suplimentară: Find Center of Star Graph (LeetCode 1791)

### 📖 Descrierea Problemei
Găsește centrul unui graph stea (un nod conectat la toate celelalte).

**Exemplu:**
- Input: `edges = [[1,2],[2,3],[4,2]]`
- Output: `2` (nodul 2 este centrul)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire hub într-o rețea**

Ai o rețea în formă de stea (un hub central conectat la toate nodurile) și vrei să găsești hub-ul.

**Cum ai rezolva problema reală:**
1. Într-un graph stea, centrul apare în toate muchiile
2. Compară primele două muchii și găsește nodul comun

### 💡 Hinturi pentru Cod

1. **Folosește Logică Simplă**:
   - Centrul apare în toate muchiile
   - Compară primele două muchii și găsește nodul comun

**Complexitate:** O(1) timp, O(1) spațiu
