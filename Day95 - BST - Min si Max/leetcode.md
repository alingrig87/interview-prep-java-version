# Probleme LeetCode - Day 95: BST - Min și Max

## 🎯 Problema Recomandată: Minimum Absolute Difference in BST (LeetCode 530)

### 📖 Descrierea Problemei
Găsește diferența minimă absolută între oricare două noduri dintr-un BST.

**Exemplu:**
- Input: `root = [4,2,6,1,3]`
- Output: `1` (diferența minimă este 1, între 3 și 4 sau 2 și 3)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cea mai mică diferență între prețuri consecutive**

Ai o bibliotecă cu prețuri sortate (BST) și vrei să găsești cea mai mică diferență între două prețuri consecutive.

**Cum ai rezolva problema reală:**
1. Parcurge BST în inorder (elementele sunt sortate)
2. Calculează diferența între fiecare element consecutiv
3. Găsește diferența minimă

**Exemplu concret:**
- BST: 4
       / \
      2   6
     / \
    1   3
- Inorder: [1, 2, 3, 4, 6]
- Diferențe: 2-1=1, 3-2=1, 4-3=1, 6-4=2
- Minim: 1

### 💡 Hinturi pentru Cod

1. **Folosește Inorder Traversal**:
   - Parcurge BST în inorder
   - Ține minte nodul anterior
   - Calculează diferența între nodul curent și anterior
   - Actualizează diferența minimă

**Complexitate:** O(n) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Kth Smallest Element in a BST (LeetCode 230)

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

### 💡 Hinturi pentru Cod

1. **Folosește Inorder Traversal cu Contor**:
   - Parcurge BST în inorder
   - Incrementează contorul la fiecare nod
   - Când contorul == k, returnează valoarea nodului

**Complexitate:** O(n) timp, O(h) spațiu

