# Probleme LeetCode - Day 78: Binary Tree - Parcurgere Preorder

## 🎯 Problema Recomandată: Binary Tree Preorder Traversal (LeetCode 144)

### 📖 Descrierea Problemei
Parcurge un arbore binar în ordine preorder (rădăcină, stânga, dreapta).

**Exemplu:**
- Input: `root = [1,null,2,3]`
- Output: `[1,2,3]`

### 🌍 Paralele cu Viața Reală

**Analogia: Vizitare copac de sus în jos**

Ai un copac și vrei să-l vizitezi de sus în jos: mai întâi rădăcina, apoi subarborele stâng complet, apoi subarborele drept complet.

**Cum ai rezolva problema reală:**
1. Ai copacul: rădăcină, apoi stânga, apoi dreapta
2. Vizitezi rădăcina (notezi valoarea)
3. Vizitezi recursiv subarborele stâng (preorder)
4. Vizitezi recursiv subarborele drept (preorder)

**Exemplu concret:**
- Arbore: 1
           \
            2
           /
          3
- Preorder: 1 (rădăcină) → 2 (stânga) → 3 (stânga lui 2)

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Dacă `root == NULL`, returnează
   - Adaugă `root->val` la rezultat
   - Apelează recursiv pentru `root->left`
   - Apelează recursiv pentru `root->right`

**Complexitate:** O(n) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Flatten Binary Tree to Linked List (LeetCode 114)

### 📖 Descrierea Problemei
Aplatizează un arbore binar într-o listă înlănțuită folosind preorder.

**Exemplu:**
- Input: `root = [1,2,5,3,4,null,6]`
- Output: `[1,null,2,null,3,null,4,null,5,null,6]`

### 🌍 Paralele cu Viața Reală

**Analogia: Aplatizare structură ierarhică într-o listă liniară**

Ai o structură ierarhică și vrei să o aplatizezi într-o listă liniară, păstrând ordinea preorder.

**Cum ai rezolva problema reală:**
1. Folosești preorder pentru a parcurge arborele
2. Reconstruiești arborele astfel încât toate nodurile să fie în subarborele drept, în ordinea preorder

### 💡 Hinturi pentru Cod

1. **Folosește Recursie cu Preorder**:
   - Parcurge arborele în preorder
   - Reconstruiești legăturile astfel încât fiecare nod să aibă doar copil drept

**Complexitate:** O(n) timp, O(h) spațiu
