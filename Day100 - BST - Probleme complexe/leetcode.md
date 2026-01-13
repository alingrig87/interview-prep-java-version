# Probleme LeetCode - Day 100: BST - Probleme Complexe

## 🎯 Problema Recomandată: Recover Binary Search Tree (LeetCode 99)

### 📖 Descrierea Problemei
Corectează un BST unde două noduri au fost schimbate greșit.

**Exemplu:**
- Input: `root = [1,3,null,null,2]`
- Output: `[3,1,null,null,2]` (nodurile 1 și 3 au fost schimbate)

### 🌍 Paralele cu Viața Reală

**Analogia: Corectare bibliotecă cu două cărți în locuri greșite**

Ai o bibliotecă organizată ierarhic, dar două cărți sunt în locuri greșite. Vrei să le corectezi.

**Cum ai rezolva problema reală:**
1. Parcurge BST în inorder (elementele ar trebui să fie sortate)
2. Găsește primele două poziții unde ordinea este greșită
3. Schimbă valorile acestor noduri

**Exemplu concret:**
- BST: 1
       \
        3
       /
      2
- Inorder ar trebui: [1, 2, 3]
- Inorder real: [1, 3, 2] → ordine greșită la 3 și 2
- Schimbă 3 cu 1 → [3, 1, 2] → corectat!

### 💡 Hinturi pentru Cod

1. **Folosește Inorder Traversal**:
   - Parcurge BST în inorder
   - Găsește nodurile unde ordinea este greșită (nodul curent < nodul anterior)
   - Schimbă valorile acestor noduri

**Complexitate:** O(n) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Unique Binary Search Trees (LeetCode 96)

### 📖 Descrierea Problemei
Calculează numărul de BST-uri unice care pot fi construite cu n noduri distincte.

**Exemplu:**
- Input: `n = 3`
- Output: `5` (5 BST-uri unice cu 3 noduri)

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare moduri de organizare bibliotecă**

Ai n cărți distincte și vrei să numeri câte moduri unice există de a le organiza într-o bibliotecă ierarhică (BST).

**Cum ai rezolva problema reală:**
1. Pentru fiecare nod posibil ca rădăcină, calculează numărul de BST-uri în stânga și dreapta
2. Folosește formula Catalan: C(n) = C(0)*C(n-1) + C(1)*C(n-2) + ... + C(n-1)*C(0)
3. C(n) = (2n)! / ((n+1)! * n!)

### 💡 Hinturi pentru Cod

1. **Folosește Dynamic Programming sau Formula Catalan**:
   - `dp[i]` = numărul de BST-uri cu i noduri
   - `dp[i] = sum(dp[j] * dp[i-1-j])` pentru j de la 0 la i-1

**Complexitate:** O(n²) timp cu DP, O(n) spațiu

