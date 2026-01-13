# Probleme LeetCode - Day 98: BST - Kth Smallest/Largest

## 🎯 Problema Recomandată: Kth Smallest Element in a BST (LeetCode 230)

### 📖 Descrierea Problemei
Găsește al k-lea cel mai mic element dintr-un BST.

**Exemplu:**
- Input: `root = [3,1,4,null,2]`, `k = 1`
- Output: `1` (primul cel mai mic element)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire al k-lea cel mai ieftin produs**

Ai o bibliotecă sortată (BST) și vrei să găsești al k-lea cel mai ieftin produs.

**Cum ai rezolva problema reală:**
1. Parcurge BST în inorder (elementele sunt sortate crescător)
2. Numără elementele până ajungi la al k-lea
3. Returnează al k-lea element

**Exemplu concret:**
- BST: 3
       / \
      1   4
       \
        2
- Inorder: [1, 2, 3, 4]
- k = 1 → primul element → 1
- k = 2 → al doilea element → 2

### 💡 Hinturi pentru Cod

1. **Folosește Inorder Traversal cu Contor**:
   - Parcurge BST în inorder
   - Incrementează contorul la fiecare nod
   - Când contorul == k, returnează valoarea nodului

**Complexitate:** O(n) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Kth Largest Element in a BST (varianta)

### 📖 Descrierea Problemei
Găsește al k-lea cel mai mare element dintr-un BST.

**Exemplu:**
- Input: `root = [3,1,4,null,2]`, `k = 1`
- Output: `4` (primul cel mai mare element)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire al k-lea cel mai scump produs**

Ai o bibliotecă sortată (BST) și vrei să găsești al k-lea cel mai scump produs.

**Cum ai rezolva problema reală:**
1. Parcurge BST în reverse inorder (dreapta, rădăcină, stânga) - elementele sunt sortate descrescător
2. Numără elementele până ajungi la al k-lea
3. Returnează al k-lea element

### 💡 Hinturi pentru Cod

1. **Folosește Reverse Inorder Traversal**:
   - Parcurge BST în reverse inorder (dreapta, rădăcină, stânga)
   - Incrementează contorul la fiecare nod
   - Când contorul == k, returnează valoarea nodului

**Complexitate:** O(n) timp, O(h) spațiu

