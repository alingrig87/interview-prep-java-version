# Probleme LeetCode - Day 80: Binary Tree - Parcurgere Postorder

## 🎯 Problema Recomandată: Binary Tree Postorder Traversal (LeetCode 145)

### 📖 Descrierea Problemei
Parcurge un arbore binar în ordine postorder (stânga, dreapta, rădăcină).

**Exemplu:**
- Input: `root = [1,null,2,3]`
- Output: `[3,2,1]`

### 🌍 Paralele cu Viața Reală

**Analogia: Vizitare copac de jos în sus**

Ai un copac și vrei să-l vizitezi de jos în sus: mai întâi subarborele stâng complet, apoi subarborele drept complet, apoi rădăcina.

**Cum ai rezolva problema reală:**
1. Ai copacul: stânga, apoi dreapta, apoi rădăcină
2. Vizitezi recursiv subarborele stâng (postorder)
3. Vizitezi recursiv subarborele drept (postorder)
4. Vizitezi rădăcina (notezi valoarea)

**Exemplu concret:**
- Arbore: 1
           \
            2
           /
          3
- Postorder: 3 (stânga lui 2) → 2 (dreapta lui 1, dar 2 este rădăcina subarborelui) → 1 (rădăcina)

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Dacă `root == NULL`, returnează
   - Apelează recursiv pentru `root->left`
   - Apelează recursiv pentru `root->right`
   - Adaugă `root->val` la rezultat

**Complexitate:** O(n) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Delete Node in a BST (LeetCode 450)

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
2. Dacă nodul are doar un copil, înlocuiește-l cu copilul
3. Dacă nodul are doi copii, înlocuiește-l cu succesorul inorder (cel mai mic din subarborele drept)

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Găsește nodul de șters
   - Dacă are doar un copil, returnează copilul
   - Dacă are doi copii, găsește succesorul inorder și înlocuiește

**Complexitate:** O(h) timp, O(h) spațiu
