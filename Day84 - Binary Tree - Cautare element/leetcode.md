# Probleme LeetCode - Day 84: Binary Tree - Căutare Element

## 🎯 Problema Recomandată: Search in a Binary Search Tree (LeetCode 700)

### 📖 Descrierea Problemei
Caută un nod cu o valoare dată într-un BST.

**Exemplu:**
- Input: `root = [4,2,7,1,3]`, `val = 2`
- Output: `[2,1,3]` (subarborele cu rădăcina 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Căutare carte în bibliotecă sortată**

Ai o bibliotecă organizată ierarhic (BST) și vrei să găsești o carte specifică.

**Cum ai rezolva problema reală:**
1. Compară valoarea cu rădăcina
2. Dacă valoarea == rădăcină, ai găsit!
3. Dacă valoarea < rădăcină, caută în subarborele stâng
4. Dacă valoarea > rădăcină, caută în subarborele drept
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

1. **Folosește Recursie**:
   - Dacă `root == NULL`, returnează NULL
   - Dacă `val == root->val`, returnează `root`
   - Dacă `val < root->val`, caută în `root->left`
   - Dacă `val > root->val`, caută în `root->right`

**Complexitate:** O(h) timp, O(h) spațiu, unde h = înălțimea arborelui

---

## 🎯 Problema Suplimentară: Find Mode in Binary Search Tree (LeetCode 501)

### 📖 Descrierea Problemei
Găsește modul (elementul/elementele cu frecvența maximă) într-un BST.

**Exemplu:**
- Input: `root = [1,null,2,2]`
- Output: `[2]` (2 apare de 2 ori, mai mult decât 1)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cea mai frecventă carte într-o bibliotecă**

Ai o bibliotecă organizată ierarhic și vrei să găsești cartea/cărțile care apar cel mai des.

**Cum ai rezolva problema reală:**
1. Parcurge BST în inorder (elementele sunt sortate)
2. Numără frecvența fiecărui element
3. Găsește elementul/elementele cu frecvența maximă

### 💡 Hinturi pentru Cod

1. **Folosește Inorder Traversal**:
   - Parcurge BST în inorder
   - Numără frecvențele elementelor
   - Găsește elementele cu frecvența maximă

**Complexitate:** O(n) timp, O(1) spațiu (dacă nu numărăm spațiul pentru rezultat)
