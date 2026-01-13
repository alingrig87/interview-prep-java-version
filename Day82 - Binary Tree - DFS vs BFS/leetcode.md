# Probleme LeetCode - Day 82: Binary Tree - DFS vs BFS

## 🎯 Problema Recomandată: Symmetric Tree (LeetCode 101)

### 📖 Descrierea Problemei
Verifică dacă un arbore binar este simetric (oglindit față de centru).

**Exemplu:**
- Input: `root = [1,2,2,3,4,4,3]`
- Output: `true` (arborele este simetric)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă o clădire este simetrică**

Ai o clădire și vrei să verifici dacă partea stângă este oglindirea părții drepte.

**Cum ai rezolva problema reală:**
1. Compară partea stângă cu partea dreaptă
2. Folosești DFS pentru a parcurge simultan ambele părți:
   - Compară rădăcina stângă cu rădăcina dreaptă
   - Compară copilul stâng al stângii cu copilul drept al dreptei
   - Compară copilul drept al stângii cu copilul stâng al dreptei

**Exemplu concret:**
- Arbore: 1
         / \
        2   2
       / \ / \
      3  4 4  3
- Compară: 2 (stânga) cu 2 (dreapta) → OK
- Compară: 3 (stânga stângii) cu 3 (dreapta dreptei) → OK
- Compară: 4 (dreapta stângii) cu 4 (stânga dreptei) → OK
- Simetric!

### 💡 Hinturi pentru Cod

1. **Folosește DFS Recursiv**:
   - Funcție helper `isSymmetric(left, right)`:
     - Dacă ambele sunt NULL, returnează `true`
     - Dacă doar una este NULL, returnează `false`
     - Dacă valorile diferă, returnează `false`
     - Returnează `isSymmetric(left->left, right->right) && isSymmetric(left->right, right->left)`

**Complexitate:** O(n) timp, O(h) spațiu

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
   - Similar cu Level Order Traversal
   - Pentru niveluri impare, inversează lista de noduri înainte de a o adăuga la rezultat

**Complexitate:** O(n) timp, O(n) spațiu
