# Probleme LeetCode - Day 46: Stack - Next Greater Element

## 🎯 Problema Recomandată: Next Greater Element I (LeetCode 496)

### 📖 Descrierea Problemei
Găsește următorul element mai mare pentru fiecare element dintr-un array.

**Exemplu:**
- Input: `nums1 = [4,1,2]`, `nums2 = [1,3,4,2]`
- Output: `[-1,3,-1]` (4 nu are mai mare, 1 → 3, 2 nu are mai mare)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire următorul preț mai mare**

Ai o listă de prețuri și vrei să găsești pentru fiecare preț următorul preț mai mare care apare după el în listă.

**Cum ai rezolva problema reală:**
1. Ai prețuri: [1, 3, 4, 2]
2. Folosești un stack pentru a ține minte prețurile care încă așteaptă un preț mai mare
3. Pentru fiecare preț:
   - Cât timp stack-ul nu este gol și prețul curent > prețul de pe stack:
     - Prețul de pe stack → următorul mai mare este prețul curent
     - Notează rezultatul
     - Scoate prețul de pe stack
   - Adaugă prețul curent pe stack

**Exemplu concret:**
- Prețuri: [1, 3, 4, 2]
- Preț 1: push → stack: [1]
- Preț 3: 3 > 1 → 1 → 3, pop 1, push 3 → stack: [3]
- Preț 4: 4 > 3 → 3 → 4, pop 3, push 4 → stack: [4]
- Preț 2: 2 < 4 → push 2 → stack: [4, 2]
- Rezultat: 1→3, 3→4, 4→-1, 2→-1

### 💡 Hinturi pentru Cod

1. **Folosește Stack cu Hash Map**:
   - Parcurge `nums2` și folosește stack pentru a găsi următorul mai mare
   - Păstrează rezultatele într-un hash map: `{element: next_greater}`
   - Pentru fiecare element din `nums1`, caută în hash map

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Next Greater Element II (LeetCode 503)

### 📖 Descrierea Problemei
Găsește următorul element mai mare pentru fiecare element într-un array circular.

**Exemplu:**
- Input: `nums = [1,2,1]`
- Output: `[2,-1,2]` (array circular, deci poți continua de la început)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire următorul preț mai mare într-un magazin circular**

Ai un magazin circular (de exemplu, un mall) cu prețuri și vrei să găsești pentru fiecare preț următorul preț mai mare, continuând circular dacă este necesar.

**Cum ai rezolva problema reală:**
1. Similar cu problema anterioară, dar parcurgi array-ul de două ori (sau folosești modulo)
2. Prima parcurgere: găsește next greater în array-ul normal
3. A doua parcurgere: continuă căutarea pentru elementele care nu au găsit next greater

### 💡 Hinturi pentru Cod

1. **Parcurge array-ul de două ori**:
   - Prima parcurgere: normal (0 la n-1)
   - A doua parcurgere: pentru elementele care nu au găsit next greater (0 la n-1 din nou)
   - Sau folosește `i % n` pentru a simula array circular

**Complexitate:** O(n) timp, O(n) spațiu
