# Probleme LeetCode - Day 143: Recursion - Call Stack

## 🎯 Problema Recomandată: Validate Binary Search Tree (LeetCode 98) - cu recursie

### 📖 Descrierea Problemei
Verifică dacă un arbore binar este un BST valid folosind recursie (call stack).

**Exemplu:**
- Input: `root = [2,1,3]`
- Output: `true` (este BST valid)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare bibliotecă sortată folosind verificări recursive**

Ai o bibliotecă organizată ierarhic și vrei să verifici dacă este sortată corect, verificând recursiv fiecare subsecțiune.

**Cum ai rezolva problema reală:**
1. Call stack în recursie:
   - Fiecare apel recursiv adaugă un "frame" pe call stack
   - Frame-ul păstrează variabilele locale și poziția de revenire
   - Când funcția se termină, frame-ul este eliminat și continui de unde ai rămas
2. Pentru BST:
   - Verifici recursiv fiecare subarbore
   - Fiecare verificare adaugă un frame pe stack
   - Când toate verificările se termină, ai răspunsul

**Exemplu concret:**
- Arbore: 2
         / \
        1   3
- Call stack: isValidBST(2) → isValidBST(1) → isValidBST(NULL) → returnează true → isValidBST(3) → isValidBST(NULL) → returnează true → returnează true

### 💡 Hinturi pentru Cod

1. **Folosește Recursie cu Call Stack**:
   - Fiecare apel recursiv creează un nou frame pe call stack
   - Frame-ul păstrează parametrii (root, min, max) și poziția de revenire
   - Când funcția returnează, frame-ul este eliminat

**Complexitate:** O(n) timp, O(h) spațiu (call stack), unde h = înălțimea arborelui

---

## 🎯 Problema Suplimentară: Maximum Depth of Binary Tree (LeetCode 104)

### 📖 Descrierea Problemei
Găsește adâncimea maximă a unui arbore binar folosind recursie.

**Exemplu:**
- Input: `root = [3,9,20,null,null,15,7]`
- Output: `3` (adâncimea maximă)

### 🌍 Paralele cu Viața Reală

**Analogia: Măsurare înălțime copac folosind măsurători recursive**

Ai un copac și vrei să măsori înălțimea lui, măsurând recursiv fiecare subarbore.

**Cum ai rezolva problema reală:**
1. Call stack pentru fiecare nivel:
   - Măsori înălțimea subarborelui stâng (adaugă frame pe stack)
   - Măsori înălțimea subarborelui drept (adaugă frame pe stack)
   - Calculezi maximul și returnezi (elimini frame-urile)

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - `maxDepth(root) = 1 + max(maxDepth(root->left), maxDepth(root->right))`
   - Base case: `maxDepth(NULL) = 0`

**Complexitate:** O(n) timp, O(h) spațiu (call stack)
