# Probleme LeetCode - Day 77: Binary Tree - Creare și Inserare

## 🎯 Problema Recomandată: Construct Binary Tree from Preorder and Inorder Traversal (LeetCode 105)

### 📖 Descrierea Problemei
Construiește un arbore binar din parcurgerile preorder și inorder.

**Exemplu:**
- Input: `preorder = [3,9,20,15,7]`, `inorder = [9,3,15,20,7]`
- Output: `[3,9,20,null,null,15,7]`

### 🌍 Paralele cu Viața Reală

**Analogia: Reconstruire copac din două liste de vizitare**

Ai două liste care descriu cum ai vizitat un copac în două moduri diferite și vrei să reconstruiești copacul original.

**Cum ai rezolva problema reală:**
1. Ai parcurgerea preorder: [3, 9, 20, 15, 7] (rădăcină, apoi stânga, apoi dreapta)
2. Ai parcurgerea inorder: [9, 3, 15, 20, 7] (stânga, apoi rădăcină, apoi dreapta)
3. Primul element din preorder este rădăcina (3)
4. Găsești rădăcina în inorder: [9] (stânga), [3] (rădăcină), [15, 20, 7] (dreapta)
5. Construiești recursiv subarborii stâng și drept

**Exemplu concret:**
- Preorder: [3, 9, 20, 15, 7]
- Inorder: [9, 3, 15, 20, 7]
- Rădăcină: 3
- Stânga: preorder [9], inorder [9] → nod 9
- Dreapta: preorder [20, 15, 7], inorder [15, 20, 7] → nod 20 cu copii 15 și 7

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Primul element din preorder este rădăcina
   - Găsește rădăcina în inorder pentru a determina subarborii
   - Construiește recursiv subarborii stâng și drept

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Insert into a Binary Search Tree (LeetCode 701)

### 📖 Descrierea Problemei
Inserează un nod într-un BST păstrând proprietățile BST.

**Exemplu:**
- Input: `root = [4,2,7,1,3]`, `val = 5`
- Output: `[4,2,7,1,3,5]` (5 este inserat în BST)

### 🌍 Paralele cu Viața Reală

**Analogia: Inserare carte în bibliotecă sortată**

Ai o bibliotecă organizată ierarhic (BST) și vrei să adaugi o carte nouă în poziția corectă pentru a menține ordinea.

**Cum ai rezolva problema reală:**
1. Compară valoarea cu rădăcina
2. Dacă valoarea < rădăcină, inserează în subarborele stâng
3. Dacă valoarea > rădăcină, inserează în subarborele drept
4. Continuă recursiv până găsești un loc gol (NULL)

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Dacă `root == NULL`, creează nod nou
   - Dacă `val < root->val`, inserează în `root->left`
   - Dacă `val > root->val`, inserează în `root->right`
   - Returnează `root`

**Complexitate:** O(h) timp, O(h) spațiu, unde h = înălțimea arborelui
