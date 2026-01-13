# Probleme LeetCode - Day 79: Binary Tree - Parcurgere Inorder

## 🎯 Problema Recomandată: Binary Tree Inorder Traversal (LeetCode 94)

### 📖 Descrierea Problemei
Parcurge un arbore binar în ordine inorder (stânga, rădăcină, dreapta).

**Exemplu:**
- Input: `root = [1,null,2,3]`
- Output: `[1,3,2]`

### 🌍 Paralele cu Viața Reală

**Analogia: Vizitare copac de la stânga la dreapta**

Ai un copac și vrei să-l vizitezi de la stânga la dreapta: mai întâi subarborele stâng complet, apoi rădăcina, apoi subarborele drept complet.

**Cum ai rezolva problema reală:**
1. Ai copacul: stânga, apoi rădăcină, apoi dreapta
2. Vizitezi recursiv subarborele stâng (inorder)
3. Vizitezi rădăcina (notezi valoarea)
4. Vizitezi recursiv subarborele drept (inorder)

**Exemplu concret:**
- Arbore: 1
           \
            2
           /
          3
- Inorder: 1 (stânga lui 2, dar 2 nu are stânga, deci rădăcina 1) → 3 (stânga lui 2) → 2 (rădăcina)

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Dacă `root == NULL`, returnează
   - Apelează recursiv pentru `root->left`
   - Adaugă `root->val` la rezultat
   - Apelează recursiv pentru `root->right`

**Complexitate:** O(n) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Validate Binary Search Tree (LeetCode 98)

### 📖 Descrierea Problemei
Verifică dacă un arbore binar este un BST valid (folosind inorder).

**Exemplu:**
- Input: `root = [2,1,3]`
- Output: `true` (este BST valid)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă o bibliotecă este sortată corect**

Ai o bibliotecă organizată ierarhic și vrei să verifici dacă cărțile sunt sortate corect (toate cărțile din stânga sunt mai mici, toate din dreapta sunt mai mari).

**Cum ai rezolva problema reală:**
1. Parcurge arborele în inorder
2. Dacă elementele sunt în ordine crescătoare, este BST valid
3. Altfel, nu este valid

### 💡 Hinturi pentru Cod

1. **Folosește Inorder**:
   - Parcurge arborele în inorder
   - Verifică dacă fiecare element este mai mare decât precedentul
   - Sau folosește recursie cu limite min/max pentru fiecare nod

**Complexitate:** O(n) timp, O(h) spațiu
