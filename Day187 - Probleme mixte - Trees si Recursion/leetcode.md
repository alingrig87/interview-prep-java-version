# Probleme LeetCode - Day 187: Probleme Mixte - Trees și Recursion

## 🎯 Problema Recomandată: Path Sum III (LeetCode 437)

### 📖 Descrierea Problemei
Găsește numărul de căi într-un arbore binar cu suma țintă (combină Trees și Recursion).

**Exemplu:**
- Input: `root = [10,5,-3,3,2,null,11,3,-2,null,1]`, `targetSum = 8`
- Output: `3` (3 căi cu suma 8)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire căi cu profit țintă într-un arbore de decizii**

Ai un arbore de decizii cu profituri/pierderi și vrei să numeri câte căi au profitul total egal cu o sumă țintă.

**Cum ai rezolva problema reală:**
1. Combină Trees (parcurgere) cu Recursion (explorare):
   - Pentru fiecare nod, începe o căutare de la acel nod
   - Folosești recursie pentru a explora toate căile posibile
   - Numără căile cu suma țintă

**Exemplu concret:**
- Arbore: 10
         /  \
        5   -3
       / \    \
      3   2   11
     / \   \
    3  -2   1
- targetSum = 8
- Căi: 5→3, 5→2→1, -3→11 (nu, suma = 8)
- Rezultat: 3 căi

### 💡 Hinturi pentru Cod

1. **Combină Trees și Recursion**:
   - Funcție helper `pathSumFrom(root, targetSum)`: numără căile care încep de la root
   - Funcție `pathSum(root, targetSum)`: pentru fiecare nod, apelează `pathSumFrom` și recursiv pentru copii
   - `pathSumFrom`: explorează recursiv toate căile, numără cele cu suma țintă

**Complexitate:** O(n²) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Binary Tree Maximum Path Sum (LeetCode 124)

### 📖 Descrierea Problemei
Găsește suma maximă a unei căi într-un arbore binar (combină Trees și Recursion).

**Exemplu:**
- Input: `root = [-10,9,20,null,null,15,7]`
- Output: `42` (calea 15-20-7)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cale cu profit maxim**

Similar cu Path Sum III, dar maximizezi suma.

**Cum ai rezolva problema reală:**
1. Similar cu Path Sum III, dar maximizezi în loc să numări

### 💡 Hinturi pentru Cod

1. **Combină Trees și Recursion**:
   - Funcție helper returnează suma maximă care se termină la nodul curent
   - Actualizează suma maximă globală

**Complexitate:** O(n) timp, O(h) spațiu
