# Probleme LeetCode - Day 92: BST - Inserare

## 🎯 Problema Recomandată: Insert into a Binary Search Tree (LeetCode 701)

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
2. Dacă valoarea < rădăcină, inserează în subarborele stâng (toate sunt mai mici)
3. Dacă valoarea > rădăcină, inserează în subarborele drept (toate sunt mai mari)
4. Continuă recursiv până găsești un loc gol (NULL)
5. Creează nod nou la poziția găsită

**Exemplu concret:**
- BST: 4
       / \
      2   7
     / \
    1   3
- Inserează 5: 5 > 4 → merge în dreapta
- 5 < 7 → merge în stânga lui 7
- NULL → creează nod 5

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Dacă `root == NULL`, creează nod nou cu valoarea
   - Dacă `val < root->val`, inserează în `root->left`
   - Dacă `val > root->val`, inserează în `root->right`
   - Returnează `root`

**Complexitate:** O(h) timp, O(h) spațiu, unde h = înălțimea arborelui

---

## 🎯 Problema Suplimentară: Convert Sorted Array to Binary Search Tree (LeetCode 108)

### 📖 Descrierea Problemei
Construiește un BST balansat dintr-un array sortat.

**Exemplu:**
- Input: `nums = [-10,-3,0,5,9]`
- Output: `[0,-3,9,-10,null,5]` (BST balansat)

### 🌍 Paralele cu Viața Reală

**Analogia: Construire bibliotecă echilibrată dintr-o listă sortată**

Ai o listă de cărți sortată și vrei să construiești o bibliotecă echilibrată (BST balansat).

**Cum ai rezolva problema reală:**
1. Alege elementul de la mijloc ca rădăcină (pentru echilibru)
2. Construiește recursiv subarborele stâng din prima jumătate
3. Construiește recursiv subarborele drept din a doua jumătate

### 💡 Hinturi pentru Cod

1. **Folosește Divide and Conquer**:
   - Alege elementul de la mijloc ca rădăcină
   - Construiește recursiv subarborii din jumătățile stângă și dreaptă

**Complexitate:** O(n) timp, O(n) spațiu

