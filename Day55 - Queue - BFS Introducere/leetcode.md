# Probleme LeetCode - Day 55: Queue - BFS Introducere

## 🎯 Problema Recomandată: Binary Tree Level Order Traversal (LeetCode 102)

### 📖 Descrierea Problemei
Parcurge un arbore binar în ordine pe niveluri (BFS).

**Exemplu:**
- Input: `root = [3,9,20,null,null,15,7]`
- Output: `[[3],[9,20],[15,7]]` (fiecare listă reprezintă un nivel)

### 🌍 Paralele cu Viața Reală

**Analogia: Parcurgere clădire pe etaje**

Ai o clădire cu etaje și vrei să vizitezi toate camerele, etaj cu etaj, de la parter în sus.

**Cum ai rezolva problema reală:**
1. Ai clădirea: Etaj 0 (rădăcină), Etaj 1 (copii), Etaj 2 (nepoți), etc.
2. Folosești o coadă pentru a păstra camerele de vizitat:
   - Începi cu camera de la parter (rădăcină)
   - Pentru fiecare cameră din coadă:
     - O vizitezi și o notezi
     - Adaugi camerele adiacente (copii) în coadă
3. Rezultat: lista de camere grupate pe etaje

**Exemplu concret:**
- Arbore: 3 (rădăcină)
         / \
        9   20
           /  \
          15   7
- Nivel 0: [3]
- Nivel 1: [9, 20]
- Nivel 2: [15, 7]

### 💡 Hinturi pentru Cod

1. **Folosește BFS cu Queue**:
   - `queue`: coadă pentru noduri
   - `queue.enqueue(root)`
   - Cât timp `queue` nu este gol:
     - `levelSize = queue.size()`
     - Pentru fiecare nod din nivelul curent:
       - Dequeue nod, adaugă-l la nivelul curent
       - Enqueue copiii nodului
     - Adaugă nivelul curent la rezultat

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Binary Tree Zigzag Level Order Traversal (LeetCode 103)

### 📖 Descrierea Problemei
Parcurge un arbore binar în zigzag pe niveluri (alternând stânga-dreapta și dreapta-stânga).

**Exemplu:**
- Input: `root = [3,9,20,null,null,15,7]`
- Output: `[[3],[20,9],[15,7]]` (nivel 0: stânga-dreapta, nivel 1: dreapta-stânga)

### 🌍 Paralele cu Viața Reală

**Analogia: Parcurgere clădire pe etaje în zigzag**

Ai o clădire și vrei să vizitezi camerele pe fiecare etaj, alternând direcția: etaj 0 de la stânga la dreapta, etaj 1 de la dreapta la stânga, etc.

**Cum ai rezolva problema reală:**
1. Similar cu BFS normal, dar inversezi ordinea elementelor pe niveluri pare/impare
2. Folosești un flag pentru a alterna direcția

### 💡 Hinturi pentru Cod

1. **Folosește BFS cu inversare**:
   - Similar cu BFS normal
   - Pentru niveluri impare, inversează lista de noduri înainte de a o adăuga la rezultat

**Complexitate:** O(n) timp, O(n) spațiu
