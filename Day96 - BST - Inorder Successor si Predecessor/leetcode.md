# Probleme LeetCode - Day 96: BST - Inorder Successor și Predecessor

## 🎯 Problema Recomandată: Inorder Successor in BST (LeetCode 285)

### 📖 Descrierea Problemei
Găsește succesorul inorder al unui nod dat într-un BST (următorul element mai mare).

**Exemplu:**
- Input: `root = [2,1,3]`, `p = 1`
- Output: `2` (succesorul lui 1 este 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire următoarea carte după o carte dată**

Ai o bibliotecă sortată (BST) și vrei să găsești următoarea carte după o carte dată (în ordine sortată).

**Cum ai rezolva problema reală:**
1. Dacă nodul are subarbore drept, succesorul este cel mai mic nod din subarborele drept
2. Dacă nodul nu are subarbore drept, succesorul este primul strămoș al cărui copil stâng este strămoșul nodului

**Exemplu concret:**
- BST: 2
       / \
      1   3
- Succesorul lui 1: 1 nu are dreapta, deci urcă până găsește un strămoș al cărui copil stâng este strămoșul lui 1 → 2

### 💡 Hinturi pentru Cod

1. **Folosește Proprietățile BST**:
   - Dacă `p->right` există, succesorul este cel mai mic din `p->right`
   - Altfel, urcă până găsești un strămoș al cărui copil stâng este strămoșul lui p

**Complexitate:** O(h) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Binary Search Tree Iterator (LeetCode 173)

### 📖 Descrierea Problemei
Implementează un iterator pentru BST care parcurge în inorder.

**Exemplu:**
- `BSTIterator(root)`, `next()` → `3`, `next()` → `7`, `hasNext()` → `true`

### 🌍 Paralele cu Viața Reală

**Analogia: Iterator pentru parcurgere bibliotecă sortată**

Ai o bibliotecă sortată și vrei să o parcurgi pas cu pas, element cu element, în ordine sortată.

**Cum ai rezolva problema reală:**
1. Folosești un stack pentru a simula parcurgerea inorder
2. La inițializare, adaugi toate nodurile din stânga în stack
3. La `next()`, scoti un nod din stack, adaugi subarborele drept al nodului în stack
4. La `hasNext()`, verifici dacă stack-ul nu este gol

### 💡 Hinturi pentru Cod

1. **Folosește Stack pentru Inorder**:
   - Stack păstrează nodurile de procesat
   - La inițializare, adaugă toate nodurile din stânga
   - La `next()`, pop din stack, adaugă subarborele drept

**Complexitate:** O(1) amortizat timp pentru `next()`, O(h) spațiu

