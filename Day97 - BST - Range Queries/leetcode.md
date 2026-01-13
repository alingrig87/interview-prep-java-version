# Probleme LeetCode - Day 97: BST - Range Queries

## 🎯 Problema Recomandată: Range Sum of BST (LeetCode 938)

### 📖 Descrierea Problemei
Calculează suma tuturor nodurilor dintr-un BST cu valori în intervalul [low, high].

**Exemplu:**
- Input: `root = [10,5,15,3,7,null,18]`, `low = 7`, `high = 15`
- Output: `32` (suma nodurilor 7, 10, 15)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul sumă prețuri într-un interval**

Ai o bibliotecă sortată (BST) și vrei să calculezi suma prețurilor cărților într-un anumit interval de prețuri.

**Cum ai rezolva problema reală:**
1. Parcurge BST și pentru fiecare nod:
   - Dacă valoarea < low, toate din stânga sunt < low, deci continuă doar cu dreapta
   - Dacă valoarea > high, toate din dreapta sunt > high, deci continuă doar cu stânga
   - Altfel, adaugă valoarea la sumă și continuă cu ambele subarbori

**Exemplu concret:**
- BST: 10
       /  \
      5    15
     / \     \
    3   7     18
- Interval [7, 15]: 10 (în interval) → adaugă 10
- 5 < 7 → continuă doar cu dreapta (7)
- 7 (în interval) → adaugă 7
- 15 (în interval) → adaugă 15
- Suma: 10 + 7 + 15 = 32

### 💡 Hinturi pentru Cod

1. **Folosește Recursie cu Optimizare**:
   - Dacă `root->val < low`, returnează `rangeSumBST(root->right, low, high)`
   - Dacă `root->val > high`, returnează `rangeSumBST(root->left, low, high)`
   - Altfel, returnează `root->val + rangeSumBST(root->left, low, high) + rangeSumBST(root->right, low, high)`

**Complexitate:** O(n) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Count of Range Sum (LeetCode 327) - varianta simplificată

### 📖 Descrierea Problemei
Numără subarray-urile cu suma în intervalul [lower, upper] (folosind BST sau alte structuri).

**Exemplu:**
- Input: `nums = [-2,5,-1]`, `lower = -2`, `upper = 2`
- Output: `3` (3 subarray-uri cu suma în interval)

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare perioade cu profit în interval**

Ai un magazin și vrei să numeri câte perioade consecutive au profitul total într-un anumit interval.

**Cum ai rezolva problema reală:**
1. Calculează prefix sum
2. Pentru fiecare poziție, găsește câte prefix sum-uri anterioare sunt în intervalul necesar
3. Folosești BST sau alte structuri pentru a număra eficient

### 💡 Hinturi pentru Cod

1. **Folosește Prefix Sum cu BST sau Hash Map**:
   - Calculează prefix sum
   - Pentru fiecare prefix sum, găsește câte prefix sum-uri anterioare sunt în intervalul necesar

**Complexitate:** O(n log n) timp, O(n) spațiu

