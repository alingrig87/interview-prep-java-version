# Probleme LeetCode - Day 91: BST - Introducere și Proprietăți

## 🎯 Problema Recomandată: Search in a Binary Search Tree (LeetCode 700)

### 📖 Descrierea Problemei
Caută un nod cu o valoare dată într-un BST.

**Exemplu:**
- Input: `root = [4,2,7,1,3]`, `val = 2`
- Output: `[2,1,3]` (subarborele cu rădăcina 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Căutare carte în bibliotecă sortată**

Ai o bibliotecă organizată ierarhic (BST) unde toate cărțile din stânga sunt mai mici și toate din dreapta sunt mai mari. Vrei să găsești o carte specifică.

**Cum ai rezolva problema reală:**
1. Compară valoarea cu rădăcina
2. Dacă valoarea == rădăcină, ai găsit!
3. Dacă valoarea < rădăcină, caută în subarborele stâng (toate sunt mai mici)
4. Dacă valoarea > rădăcină, caută în subarborele drept (toate sunt mai mari)
5. Continuă recursiv până găsești sau ajungi la NULL

**Exemplu concret:**
- BST: 4
       / \
      2   7
     / \
    1   3
- Caută 2: 2 < 4 → caută în stânga
- 2 == 2 → găsit!

### 💡 Hinturi pentru Cod

1. **Folosește Proprietățile BST**:
   - Dacă `root == NULL`, returnează NULL
   - Dacă `val == root->val`, returnează `root`
   - Dacă `val < root->val`, caută în `root->left` (toate sunt mai mici)
   - Dacă `val > root->val`, caută în `root->right` (toate sunt mai mari)

**Complexitate:** O(h) timp, O(h) spațiu, unde h = înălțimea arborelui

---

## 🎯 Problema Suplimentară: Validate Binary Search Tree (LeetCode 98)

### 📖 Descrierea Problemei
Verifică dacă un arbore binar este un BST valid.

**Exemplu:**
- Input: `root = [2,1,3]`
- Output: `true` (este BST valid)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă o bibliotecă este sortată corect**

Ai o bibliotecă și vrei să verifici dacă toate cărțile din stânga sunt mai mici și toate din dreapta sunt mai mari.

**Cum ai rezolva problema reală:**
1. Pentru fiecare nod, verifică dacă:
   - Toate nodurile din subarborele stâng sunt < nodul curent
   - Toate nodurile din subarborele drept sunt > nodul curent
2. Folosești limite min/max pentru a verifica aceste condiții

### 💡 Hinturi pentru Cod

1. **Folosește Recursie cu Limite**:
   - Funcție helper `isValidBST(root, min, max)`:
     - Dacă `root == NULL`, returnează `true`
     - Dacă `root->val <= min` sau `root->val >= max`, returnează `false`
     - Returnează `isValidBST(root->left, min, root->val) && isValidBST(root->right, root->val, max)`

**Complexitate:** O(n) timp, O(h) spațiu
