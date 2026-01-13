# Probleme LeetCode - Day 88: Binary Tree - Balanced Tree

## 🎯 Problema Recomandată: Balanced Binary Tree (LeetCode 110)

### 📖 Descrierea Problemei
Verifică dacă un arbore binar este balansat (diferența de înălțime între subarbori <= 1).

**Exemplu:**
- Input: `root = [3,9,20,null,null,15,7]`
- Output: `true` (arborele este balansat)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă un copac este echilibrat**

Ai un copac și vrei să verifici dacă este echilibrat (nu se înclină prea mult într-o parte).

**Cum ai rezolva problema reală:**
1. Pentru fiecare nod, calculează înălțimea subarborelui stâng și drept
2. Dacă diferența de înălțime este > 1, arborele nu este balansat
3. Verifică recursiv pentru toate nodurile

**Exemplu concret:**
- Arbore: 3
         / \
        9   20
           /  \
          15   7
- Nod 3: înălțime stânga = 1, înălțime dreapta = 2, diferență = 1 → OK
- Nod 20: înălțime stânga = 1, înălțime dreapta = 1, diferență = 0 → OK
- Arbore balansat!

### 💡 Hinturi pentru Cod

1. **Folosește Recursie cu Calcul Înălțime**:
   - Funcție helper care returnează înălțimea și dacă este balansat
   - Dacă diferența de înălțime > 1, returnează false
   - Verifică recursiv pentru ambele subarbori

**Complexitate:** O(n) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Convert Sorted Array to Binary Search Tree (LeetCode 108)

### 📖 Descrierea Problemei
Construiește un BST balansat dintr-un array sortat.

**Exemplu:**
- Input: `nums = [-10,-3,0,5,9]`
- Output: `[0,-3,9,-10,null,5]` (BST balansat)

### 🌍 Paralele cu Viața Reală

**Analogia: Construire bibliotecă echilibrată dintr-o listă sortată**

Ai o listă de cărți sortată și vrei să construiești o bibliotecă echilibrată (BST balansat).

**Cum ai rezolva problema reală:**
1. Alege elementul de la mijloc ca rădăcină (pentru echilibru)
2. Construiește recursiv subarborele stâng din prima jumătate
3. Construiește recursiv subarborele drept din a doua jumătate

### 💡 Hinturi pentru Cod

1. **Folosește Divide and Conquer**:
   - Alege elementul de la mijloc ca rădăcină
   - Construiește recursiv subarborii din jumătățile stângă și dreaptă

**Complexitate:** O(n) timp, O(n) spațiu
