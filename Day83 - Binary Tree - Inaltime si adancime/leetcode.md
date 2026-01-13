# Probleme LeetCode - Day 83: Binary Tree - Înălțime și Adâncime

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

## 🎯 Problema Suplimentară: Minimum Depth of Binary Tree (LeetCode 111)

### 📖 Descrierea Problemei
Găsește adâncimea minimă a unui arbore binar (distanța de la rădăcină la cea mai apropiată frunză).

**Exemplu:**
- Input: `root = [3,9,20,null,null,15,7]`
- Output: `2` (distanța minimă la frunză este 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cea mai scurtă cale la o frunză**

Ai un copac și vrei să găsești cea mai scurtă cale de la rădăcină la orice frunză.

**Cum ai rezolva problema reală:**
1. Similar cu Maximum Depth, dar cauți minimul
2. Atenție: dacă un nod are doar un copil, trebuie să continui pe acel copil (nu poți opri la nod)

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Dacă `root == NULL`, returnează 0
   - Dacă ambele copii sunt NULL, returnează 1
   - Dacă doar un copil este NULL, continuă pe copilul existent
   - Altfel, returnează `1 + min(minDepth(root->left), minDepth(root->right))`

**Complexitate:** O(n) timp, O(h) spațiu
