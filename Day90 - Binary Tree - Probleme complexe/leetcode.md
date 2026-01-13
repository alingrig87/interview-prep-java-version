# Probleme LeetCode - Day 90: Binary Tree - Probleme Complexe

## 🎯 Problema Recomandată: Serialize and Deserialize Binary Tree (LeetCode 297)

### 📖 Descrierea Problemei
Serializează și deserializează un arbore binar (convertește între structură și string).

**Exemplu:**
- Input: `root = [1,2,3,null,null,4,5]`
- Serialize: `"1,2,null,null,3,4,null,null,5,null,null"`
- Deserialize: `[1,2,3,null,null,4,5]`

### 🌍 Paralele cu Viața Reală

**Analogia: Salvare și încărcare structură ierarhică**

Ai o structură ierarhică (copac) și vrei să o salvezi într-un format text și apoi să o restaurezi.

**Cum ai rezolva problema reală:**
1. Serializare: parcurge arborele (de exemplu, preorder) și notează valorile și NULL-urile într-un string
2. Deserializare: citește string-ul și reconstruiește arborele în aceeași ordine

**Exemplu concret:**
- Arbore: 1
         / \
        2   3
           / \
          4   5
- Preorder: 1, 2, NULL, NULL, 3, 4, NULL, NULL, 5, NULL, NULL
- Serializat: "1,2,null,null,3,4,null,null,5,null,null"

### 💡 Hinturi pentru Cod

1. **Folosește Preorder Traversal**:
   - Serializare: parcurge în preorder, notează valorile și "null" pentru NULL
   - Deserializare: citește valorile în preorder și reconstruiește arborele

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Binary Tree Vertical Order Traversal (LeetCode 314)

### 📖 Descrierea Problemei
Parcurge un arbore binar pe coloane verticale (de la stânga la dreapta).

**Exemplu:**
- Input: `root = [3,9,20,null,null,15,7]`
- Output: `[[9],[3,15],[20],[7]]` (nodurile pe fiecare coloană verticală)

### 🌍 Paralele cu Viața Reală

**Analogia: Vizualizare clădire pe coloane verticale**

Ai o clădire și vrei să vezi camerele grupate pe coloane verticale (de la stânga la dreapta).

**Cum ai rezolva problema reală:**
1. Atribuie fiecărui nod o coloană: rădăcina = 0, stânga = -1, dreapta = +1
2. Folosești BFS pentru a parcurge și grupa nodurile pe coloane
3. Sortează coloanele și returnează nodurile pe fiecare coloană

### 💡 Hinturi pentru Cod

1. **Folosește BFS cu Map pentru Coloane**:
   - BFS cu coadă de (nod, coloană)
   - Grupează nodurile pe coloane într-un map
   - Sortează coloanele și returnează nodurile

**Complexitate:** O(n log n) timp, O(n) spațiu
