# Probleme LeetCode - Day 87: Binary Tree - Symmetric Tree

## 🎯 Problema Recomandată: Symmetric Tree (LeetCode 101)

### 📖 Descrierea Problemei
Verifică dacă un arbore binar este simetric (oglindit față de centru).

**Exemplu:**
- Input: `root = [1,2,2,3,4,4,3]`
- Output: `true` (arborele este simetric)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă o clădire este simetrică**

Ai o clădire și vrei să verifici dacă partea stângă este oglindirea părții drepte.

**Cum ai rezolva problema reală:**
1. Compară partea stângă cu partea dreaptă
2. Folosești DFS pentru a parcurge simultan ambele părți:
   - Compară rădăcina stângă cu rădăcina dreaptă
   - Compară copilul stâng al stângii cu copilul drept al dreptei
   - Compară copilul drept al stângii cu copilul stâng al dreptei

**Exemplu concret:**
- Arbore: 1
         / \
        2   2
       / \ / \
      3  4 4  3
- Compară: 2 (stânga) cu 2 (dreapta) → OK
- Compară: 3 (stânga stângii) cu 3 (dreapta dreptei) → OK
- Compară: 4 (dreapta stângii) cu 4 (stânga dreptei) → OK
- Simetric!

### 💡 Hinturi pentru Cod

1. **Folosește DFS Recursiv**:
   - Funcție helper `isSymmetric(left, right)`:
     - Dacă ambele sunt NULL, returnează `true`
     - Dacă doar una este NULL, returnează `false`
     - Dacă valorile diferă, returnează `false`
     - Returnează `isSymmetric(left->left, right->right) && isSymmetric(left->right, right->left)`

**Complexitate:** O(n) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Subtree of Another Tree (LeetCode 572)

### 📖 Descrierea Problemei
Verifică dacă un arbore este subarbore al altui arbore.

**Exemplu:**
- Input: `root = [3,4,5,1,2]`, `subRoot = [4,1,2]`
- Output: `true` (subRoot este subarbore al root)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă o clădire este parte a altei clădiri**

Ai două clădiri și vrei să verifici dacă una este parte (subarbore) a celeilalte.

**Cum ai rezolva problema reală:**
1. Pentru fiecare nod din arborele principal, verifică dacă subarborele începând de acolo este identic cu subarborele dat
2. Folosești funcția Same Tree pentru a verifica identitatea

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Pentru fiecare nod, verifică dacă subarborele începând de acolo este identic cu subRoot
   - Folosește funcția Same Tree

**Complexitate:** O(n*m) timp, O(h) spațiu
