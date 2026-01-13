# Probleme LeetCode - Day 76: Binary Tree - Introducere Structură

## 🎯 Problema Recomandată: Maximum Depth of Binary Tree (LeetCode 104)

### 📖 Descrierea Problemei
Găsește adâncimea maximă (înălțimea) a unui arbore binar.

**Exemplu:**
- Input: `root = [3,9,20,null,null,15,7]`
- Output: `3` (adâncimea maximă este 3)

### 🌍 Paralele cu Viața Reală

**Analogia: Măsurare înălțime a unui copac**

Ai un copac și vrei să măsori înălțimea lui (de la rădăcină până la cea mai adâncă frunză).

**Cum ai rezolva problema reală:**
1. Ai copacul: rădăcina (nivel 1), apoi copiii (nivel 2), apoi nepoții (nivel 3)
2. Folosești recursie: înălțimea copacului = 1 + max(înălțimea subarborelui stâng, înălțimea subarborelui drept)
3. Dacă nodul este NULL (nu există), înălțimea este 0
4. Rezultat: înălțimea maximă

**Exemplu concret:**
- Arbore: 3 (rădăcină)
         / \
        9   20 (nivel 2)
           /  \
          15   7 (nivel 3)
- Înălțimea = 1 + max(înălțime(9), înălțime(20))
- Înălțime(9) = 1 (frunză)
- Înălțime(20) = 1 + max(înălțime(15), înălțime(7)) = 1 + max(1, 1) = 2
- Înălțime totală = 1 + max(1, 2) = 3

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Funcție `maxDepth(root)`:
     - Dacă `root == NULL`, returnează 0
     - Altfel, returnează `1 + max(maxDepth(root->left), maxDepth(root->right))`

**Complexitate:** O(n) timp, O(h) spațiu, unde h = înălțimea arborelui

---

## 🎯 Problema Suplimentară: Same Tree (LeetCode 100)

### 📖 Descrierea Problemei
Verifică dacă doi arbori binari sunt identici.

**Exemplu:**
- Input: `p = [1,2,3]`, `q = [1,2,3]`
- Output: `true` (arborii sunt identici)

### 🌍 Paralele cu Viața Reală

**Analogia: Comparare două copaci identici**

Ai doi copaci și vrei să verifici dacă au exact aceeași structură și aceleași valori.

**Cum ai rezolva problema reală:**
1. Compară rădăcinile: dacă ambele sunt NULL, sunt identici
2. Dacă doar unul este NULL, nu sunt identici
3. Dacă valorile rădăcinilor diferă, nu sunt identici
4. Altfel, verifică recursiv subarborii stângi și drepti

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Dacă ambele rădăcini sunt NULL, returnează `true`
   - Dacă doar una este NULL, returnează `false`
   - Dacă valorile diferă, returnează `false`
   - Altfel, returnează `isSameTree(p->left, q->left) && isSameTree(p->right, q->right)`

**Complexitate:** O(n) timp, O(h) spațiu
