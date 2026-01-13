# Probleme LeetCode - Day 43: Stack - Implementare cu Linked List

## 🎯 Problema Recomandată: Implement Queue using Stacks (LeetCode 232)

### 📖 Descrierea Problemei
Implementează un queue folosind doar stack-uri.

**Exemplu:**
- `push(1)`, `push(2)`, `peek()` → `1`, `pop()` → `1`

### 🌍 Paralele cu Viața Reală

**Analogia: Simulare coadă folosind două grămezi**

Ai două grămezi (stack-uri) și vrei să simulezi comportamentul unei cozi (FIFO) folosind doar grămezi (LIFO).

**Cum ai rezolva problema reală:**
1. Ai două grămezi: Stack1 și Stack2
2. Pentru push: adaugi elementul în Stack1
3. Pentru pop/peek: dacă Stack2 este gol, muți toate elementele din Stack1 în Stack2 (se inversează ordinea)
4. Elementul de pe Stack2 este primul element din queue (FIFO)

**Exemplu concret:**
- Push(1): Stack1 = [1]
- Push(2): Stack1 = [1, 2]
- Pop: Mută toate în Stack2 → Stack2 = [2, 1], pop 1
- Stack1 = [], Stack2 = [2]

### 💡 Hinturi pentru Cod

1. **Folosește două stack-uri**:
   - `stack1` pentru push
   - `stack2` pentru pop/peek
   - Push: adaugă în `stack1`
   - Pop/Peek: dacă `stack2` este gol, mută toate din `stack1` în `stack2`, apoi pop/peek din `stack2`

**Complexitate:** O(1) amortizat timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Next Greater Element I (LeetCode 496)

### 📖 Descrierea Problemei
Găsește următorul element mai mare pentru fiecare element dintr-un array.

**Exemplu:**
- Input: `nums1 = [4,1,2]`, `nums2 = [1,3,4,2]`
- Output: `[-1,3,-1]` (4 nu are mai mare, 1 → 3, 2 nu are mai mare)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire următorul preț mai mare**

Ai o listă de prețuri și vrei să găsești pentru fiecare preț următorul preț mai mare care apare după el.

**Cum ai rezolva problema reală:**
1. Folosești un stack pentru a ține minte elementele care încă așteaptă un element mai mare
2. Pentru fiecare element:
   - Cât timp stack-ul nu este gol și elementul curent > elementul de pe stack:
     - Elementul de pe stack → următorul mai mare este elementul curent
     - Scoate elementul de pe stack
   - Adaugă elementul curent pe stack

### 💡 Hinturi pentru Cod

1. **Folosește Stack cu Hash Map**:
   - Parcurge `nums2` și folosește stack pentru a găsi următorul mai mare
   - Păstrează rezultatele într-un hash map
   - Pentru fiecare element din `nums1`, caută în hash map

**Complexitate:** O(n) timp, O(n) spațiu
