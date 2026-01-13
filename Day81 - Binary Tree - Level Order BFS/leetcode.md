# Probleme LeetCode - Day 81: Binary Tree - Level Order BFS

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

## 🎯 Problema Suplimentară: Binary Tree Right Side View (LeetCode 199)

### 📖 Descrierea Problemei
Găsește nodurile vizibile din partea dreaptă a unui arbore binar (BFS).

**Exemplu:**
- Input: `root = [1,2,3,null,5,null,4]`
- Output: `[1,3,4]` (nodurile din dreapta la fiecare nivel)

### 🌍 Paralele cu Viața Reală

**Analogia: Vizualizare clădire din partea dreaptă**

Ai o clădire și vrei să vezi doar camerele din partea dreaptă la fiecare etaj.

**Cum ai rezolva problema reală:**
1. Folosești BFS pentru a parcurge nivel cu nivel
2. Pentru fiecare nivel, păstrezi doar ultimul nod (cel din dreapta)

### 💡 Hinturi pentru Cod

1. **Folosește BFS**:
   - Similar cu Level Order Traversal
   - Pentru fiecare nivel, păstrează doar ultimul element

**Complexitate:** O(n) timp, O(n) spațiu
