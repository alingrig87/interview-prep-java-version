# Probleme LeetCode - Day 86: Binary Tree - Validare BST

## 🎯 Problema Recomandată: Validate Binary Search Tree (LeetCode 98)

### 📖 Descrierea Problemei
Verifică dacă un arbore binar este un BST valid.

**Exemplu:**
- Input: `root = [2,1,3]`
- Output: `true` (este BST valid)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă o bibliotecă este sortată corect**

Ai o bibliotecă organizată ierarhic și vrei să verifici dacă cărțile sunt sortate corect (toate cărțile din stânga sunt mai mici, toate din dreapta sunt mai mari).

**Cum ai rezolva problema reală:**
1. Pentru fiecare nod, verifică dacă:
   - Toate nodurile din subarborele stâng sunt < nodul curent
   - Toate nodurile din subarborele drept sunt > nodul curent
2. Folosești limite min/max pentru a verifica aceste condiții

**Exemplu concret:**
- Arbore: 2
         / \
        1   3
- Nod 2: verifică dacă 1 < 2 și 3 > 2 → OK
- Nod 1: verifică dacă NULL < 1 → OK
- Nod 3: verifică dacă NULL > 3 → OK
- BST valid!

### 💡 Hinturi pentru Cod

1. **Folosește Recursie cu Limite**:
   - Funcție helper `isValidBST(root, min, max)`:
     - Dacă `root == NULL`, returnează `true`
     - Dacă `root->val <= min` sau `root->val >= max`, returnează `false`
     - Returnează `isValidBST(root->left, min, root->val) && isValidBST(root->right, root->val, max)`
   - Apelează cu `isValidBST(root, LONG_MIN, LONG_MAX)`

**Complexitate:** O(n) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Recover Binary Search Tree (LeetCode 99)

### 📖 Descrierea Problemei
Corectează un BST unde două noduri au fost schimbate greșit.

**Exemplu:**
- Input: `root = [1,3,null,null,2]`
- Output: `[3,1,null,null,2]` (nodurile 1 și 3 au fost schimbate)

### 🌍 Paralele cu Viața Reală

**Analogia: Corectare bibliotecă cu două cărți în locuri greșite**

Ai o bibliotecă organizată ierarhic, dar două cărți sunt în locuri greșite. Vrei să le corectezi.

**Cum ai rezolva problema reală:**
1. Parcurge BST în inorder (elementele ar trebui să fie sortate)
2. Găsește primele două poziții unde ordinea este greșită
3. Schimbă valorile acestor noduri

### 💡 Hinturi pentru Cod

1. **Folosește Inorder Traversal**:
   - Parcurge BST în inorder
   - Găsește nodurile unde ordinea este greșită
   - Schimbă valorile acestor noduri

**Complexitate:** O(n) timp, O(h) spațiu
