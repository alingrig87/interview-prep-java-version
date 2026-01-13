# Probleme LeetCode - Day 108: Graph - DFS vs BFS Comparație

## 🎯 Problema Recomandată: Shortest Path in Binary Matrix (LeetCode 1091)

### 📖 Descrierea Problemei
Găsește cea mai scurtă cale într-o matrice binară de la (0,0) la (n-1,n-1) (BFS pentru cale minimă).

**Exemplu:**
- Input: `grid = [[0,1],[1,0]]`
- Output: `2` (calea minimă are lungimea 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cale minimă într-un labirint**

Ai un labirint (matrice binară) și vrei să găsești cea mai scurtă cale de la intrare la ieșire.

**Cum ai rezolva problema reală:**
1. BFS este ideal pentru găsirea căii minime (explorează nivel cu nivel)
2. DFS ar explora prea adânc înainte de a găsi calea minimă
3. Folosești BFS: începi de la (0,0), explorezi vecinii (8 direcții), continuă până ajungi la (n-1,n-1)

**Exemplu concret:**
- Grid: 0 1
        1 0
- BFS: (0,0) → nivel 1: (1,0), (0,1) → nivel 2: (1,1) → găsit!
- Lungime: 2

### 💡 Hinturi pentru Cod

1. **Folosește BFS pentru Cale Minimă**:
   - `queue`: coadă pentru (row, col, distanță)
   - BFS: explorează vecinii (8 direcții) cu distanță +1
   - Când ajungi la (n-1, n-1), returnează distanța

**Complexitate:** O(n²) timp, O(n²) spațiu

---

## 🎯 Problema Suplimentară: Path Sum (LeetCode 112) - pentru comparație

### 📖 Descrierea Problemei
Verifică dacă există o cale într-un arbore binar cu suma țintă (DFS).

**Exemplu:**
- Input: `root = [5,4,8,11,null,13,4,7,2,null,null,null,1]`, `targetSum = 22`
- Output: `true` (există cale cu suma 22)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă există o cale cu profit țintă**

Ai un arbore de decizii și vrei să verifici dacă există o cale cu profitul total egal cu o sumă țintă.

**Cum ai rezolva problema reală:**
1. DFS este ideal pentru explorarea tuturor căilor (nu ai nevoie de cale minimă)
2. Parcurge arborele și calculează suma pe fiecare cale
3. Dacă găsești o cale cu suma țintă, returnează true

### 💡 Hinturi pentru Cod

1. **Folosește DFS**:
   - Funcție helper `hasPathSum(root, targetSum)`:
     - Dacă `root == NULL`, returnează `false`
     - Dacă este frunză și `targetSum == root->val`, returnează `true`
     - Altfel, returnează `hasPathSum(root->left, targetSum - root->val) || hasPathSum(root->right, targetSum - root->val)`

**Complexitate:** O(n) timp, O(h) spațiu
