# Probleme LeetCode - Day 94: BST - Ștergere

## 🎯 Problema Recomandată: Delete Node in a BST (LeetCode 450)

### 📖 Descrierea Problemei
Șterge un nod dintr-un BST păstrând proprietățile BST.

**Exemplu:**
- Input: `root = [5,3,6,2,4,null,7]`, `key = 3`
- Output: `[5,4,6,2,null,null,7]` (nodul 3 este șters)

### 🌍 Paralele cu Viața Reală

**Analogia: Ștergere carte din bibliotecă sortată**

Ai o bibliotecă organizată ierarhic (BST) și vrei să ștergi o carte, păstrând ordinea.

**Cum ai rezolva problema reală:**
1. Găsește nodul de șters
2. Dacă nodul nu are copii, șterge-l direct
3. Dacă nodul are doar un copil, înlocuiește-l cu copilul
4. Dacă nodul are doi copii, înlocuiește-l cu succesorul inorder (cel mai mic din subarborele drept) pentru a păstra proprietățile BST

**Exemplu concret:**
- BST: 5
       / \
      3   6
     / \   \
    2   4   7
- Șterge 3: are doi copii (2 și 4)
- Succesorul inorder (cel mai mic din dreapta) = 4
- Înlocuiește 3 cu 4: 5
                     / \
                    4   6
                   /     \
                  2       7

### 💡 Hinturi pentru Cod

1. **Folosește Recursie cu Cazuri**:
   - Găsește nodul de șters
   - Dacă nu are copii, returnează NULL
   - Dacă are doar un copil, returnează copilul
   - Dacă are doi copii:
     - Găsește succesorul inorder (cel mai mic din dreapta)
     - Înlocuiește valoarea nodului cu valoarea succesorului
     - Șterge succesorul din subarborele drept

**Complexitate:** O(h) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Trim a Binary Search Tree (LeetCode 669)

### 📖 Descrierea Problemei
"Tunde" un BST păstrând doar nodurile cu valori în intervalul [low, high].

**Exemplu:**
- Input: `root = [1,0,2]`, `low = 1`, `high = 2`
- Output: `[1,null,2]` (nodul 0 este șters)

### 🌍 Paralele cu Viața Reală

**Analogia: Filtrare bibliotecă după interval de valori**

Ai o bibliotecă și vrei să păstrezi doar cărțile cu valori într-un anumit interval.

**Cum ai rezolva problema reală:**
1. Pentru fiecare nod:
   - Dacă valoarea < low, toate din stânga sunt < low, deci șterge stânga și continuă cu dreapta
   - Dacă valoarea > high, toate din dreapta sunt > high, deci șterge dreapta și continuă cu stânga
   - Altfel, păstrează nodul și continuă cu ambele subarbori

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Dacă `root->val < low`, returnează `trimBST(root->right, low, high)`
   - Dacă `root->val > high`, returnează `trimBST(root->left, low, high)`
   - Altfel, `root->left = trimBST(root->left, low, high)` și `root->right = trimBST(root->right, low, high)`

**Complexitate:** O(n) timp, O(h) spațiu

