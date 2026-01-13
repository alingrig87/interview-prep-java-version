# Probleme LeetCode - Day 93: BST - Căutare

## 🎯 Problema Recomandată: Search in a Binary Search Tree (LeetCode 700)

### 📖 Descrierea Problemei
Caută un nod cu o valoare dată într-un BST.

**Exemplu:**
- Input: `root = [4,2,7,1,3]`, `val = 2`
- Output: `[2,1,3]` (subarborele cu rădăcina 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Căutare carte în bibliotecă sortată**

Ai o bibliotecă organizată ierarhic (BST) și vrei să găsești o carte specifică rapid.

**Cum ai rezolva problema reală:**
1. Compară valoarea cu rădăcina
2. Dacă valoarea == rădăcină, ai găsit!
3. Dacă valoarea < rădăcină, caută în subarborele stâng (toate sunt mai mici, deci poți elimina jumătate)
4. Dacă valoarea > rădăcină, caută în subarborele drept (toate sunt mai mari, deci poți elimina jumătate)
5. Continuă recursiv până găsești sau ajungi la NULL

**Exemplu concret:**
- BST: 4
       / \
      2   7
     / \
    1   3
- Caută 2: 2 < 4 → caută în stânga (elimină jumătate!)
- 2 == 2 → găsit!

### 💡 Hinturi pentru Cod

1. **Folosește Proprietățile BST pentru Căutare Eficientă**:
   - Dacă `root == NULL`, returnează NULL
   - Dacă `val == root->val`, returnează `root`
   - Dacă `val < root->val`, caută în `root->left` (elimină jumătate din spațiu de căutare)
   - Dacă `val > root->val`, caută în `root->right` (elimină jumătate din spațiu de căutare)

**Complexitate:** O(h) timp, O(h) spațiu, unde h = înălțimea arborelui (O(log n) pentru BST balansat)

---

## 🎯 Problema Suplimentară: Lowest Common Ancestor of a Binary Search Tree (LeetCode 235)

### 📖 Descrierea Problemei
Găsește strămoșul comun cel mai apropiat (LCA) a două noduri într-un BST.

**Exemplu:**
- Input: `root = [6,2,8,0,4,7,9,null,null,3,5]`, `p = 2`, `q = 8`
- Output: `6` (LCA al lui 2 și 8 este 6)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire strămoș comun într-un arbore genealogic sortat**

Ai un arbore genealogic sortat și vrei să găsești strămoșul comun cel mai apropiat a două persoane.

**Cum ai rezolva problema reală:**
1. Dacă ambele noduri sunt mai mici decât rădăcina, LCA este în subarborele stâng
2. Dacă ambele noduri sunt mai mari decât rădăcina, LCA este în subarborele drept
3. Dacă unul este mai mic și altul mai mare, rădăcina este LCA

### 💡 Hinturi pentru Cod

1. **Folosește Proprietățile BST**:
   - Dacă `p->val < root->val && q->val < root->val`, LCA este în stânga
   - Dacă `p->val > root->val && q->val > root->val`, LCA este în dreapta
   - Altfel, rădăcina este LCA

**Complexitate:** O(h) timp, O(h) spațiu

