# Probleme LeetCode - Day 85: Binary Tree - Probleme de Bază

## 🎯 Problema Recomandată: Invert Binary Tree (LeetCode 226)

### 📖 Descrierea Problemei
Inversează un arbore binar (schimbă stânga cu dreapta).

**Exemplu:**
- Input: `root = [4,2,7,1,3,6,9]`
- Output: `[4,7,2,9,6,3,1]` (stânga și dreapta sunt schimbate)

### 🌍 Paralele cu Viața Reală

**Analogia: Oglindire copac**

Ai un copac și vrei să-l oglindești (să schimbi partea stângă cu partea dreaptă).

**Cum ai rezolva problema reală:**
1. Ai copacul: rădăcină, stânga, dreapta
2. Pentru fiecare nod, schimbă copilul stâng cu copilul drept
3. Aplică recursiv pentru toate nodurile

**Exemplu concret:**
- Arbore: 4
         / \
        2   7
       / \ / \
      1  3 6  9
- După inversare: 4
                 / \
                7   2
               / \ / \
              9  6 3  1

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Dacă `root == NULL`, returnează NULL
   - Schimbă `root->left` cu `root->right`
   - Apelează recursiv pentru `root->left` și `root->right`
   - Returnează `root`

**Complexitate:** O(n) timp, O(h) spațiu

---

## 🎯 Problema Suplimentară: Merge Two Binary Trees (LeetCode 617)

### 📖 Descrierea Problemei
Fuzionează doi arbori binari adunând valorile nodurilor suprapuse.

**Exemplu:**
- Input: `root1 = [1,3,2,5]`, `root2 = [2,1,3,null,4,null,7]`
- Output: `[3,4,5,5,4,null,7]` (valorile sunt adunate)

### 🌍 Paralele cu Viața Reală

**Analogia: Combinare două inventare**

Ai două inventare organizate ierarhic și vrei să le combini adunând valorile la pozițiile corespunzătoare.

**Cum ai rezolva problema reală:**
1. Pentru fiecare poziție, adună valorile din ambele inventare
2. Dacă un inventar nu are valoare la o poziție, folosești valoarea din celălalt
3. Construiești recursiv noul arbore

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Dacă ambele rădăcini sunt NULL, returnează NULL
   - Creează nod nou cu valoarea `(root1 ? root1->val : 0) + (root2 ? root2->val : 0)`
   - Construiește recursiv copiii

**Complexitate:** O(n) timp, O(h) spațiu
