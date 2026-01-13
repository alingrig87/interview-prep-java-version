# Probleme LeetCode - Day 54: Queue - Deque Introducere

## 🎯 Problema Recomandată: Sliding Window Maximum (LeetCode 239) - cu Deque

### 📖 Descrierea Problemei
Găsește maximul din fiecare fereastră glisantă de lungime k (folosind deque).

**Exemplu:**
- Input: `nums = [1,3,-1,-3,5,3,6,7]`, `k = 3`
- Output: `[3,3,5,5,6,7]` (maximele pentru fiecare fereastră de 3 elemente)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire temperatura maximă pentru fiecare perioadă de k zile**

Ai înregistrări zilnice de temperatură și vrei să găsești temperatura maximă pentru fiecare perioadă de k zile consecutive.

**Cum ai rezolva problema reală:**
1. Ai temperaturi: [1, 3, -1, -3, 5, 3, 6, 7]
2. Folosești o coadă dublă (deque) pentru a menține elementele în ordine descrescătoare:
   - Când adaugi un element nou, elimină toate elementele mai mici de pe coadă (nu vor fi maxime)
   - Elementul de pe față este maximul ferestrei curente
3. Când fereastra se mișcă, elimină elementul care iese din fereastră

**Exemplu concret:**
- Temperaturi: [1, 3, -1, -3, 5, 3, 6, 7], k = 3
- Fereastra 1: [1, 3, -1] → max = 3
- Fereastra 2: [3, -1, -3] → max = 3
- Fereastra 3: [-1, -3, 5] → max = 5

### 💡 Hinturi pentru Cod

1. **Folosește Deque (Monotonic Deque)**:
   - Deque păstrează indicii elementelor în ordine descrescătoare de valori
   - Pentru fiecare element `nums[i]`:
     - Elimină indicii de pe spate unde `nums[deque.back()] < nums[i]`
     - Adaugă `i` pe spate
     - Dacă `i >= k-1`, `nums[deque.front()]` este maximul ferestrei
     - Elimină indicii de pe față care sunt în afara ferestrei

**Complexitate:** O(n) timp, O(k) spațiu

---

## 🎯 Problema Suplimentară: Shortest Subarray with Sum at Least K (LeetCode 862) - varianta simplificată

### 📖 Descrierea Problemei
Găsește lungimea minimă a unui subarray cu suma >= k (folosind deque).

**Exemplu:**
- Input: `nums = [2,-1,2]`, `k = 3`
- Output: `3` (subarray [2,-1,2] are suma 3)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire perioadă minimă cu profit total >= țintă**

Ai un magazin și vrei să găsești cea mai scurtă perioadă consecutivă cu profitul total >= o sumă țintă.

**Cum ai rezolva problema reală:**
1. Calculează prefix sum
2. Folosești deque pentru a menține indicii în ordine crescătoare de prefix sum
3. Pentru fiecare poziție, găsește cea mai îndepărtată poziție anterioară unde diferența de prefix sum >= k

### 💡 Hinturi pentru Cod

1. **Folosește Deque cu Prefix Sum**:
   - Calculează prefix sum
   - Deque păstrează indicii în ordine crescătoare de prefix sum
   - Pentru fiecare poziție, găsește cea mai îndepărtată poziție validă

**Complexitate:** O(n) timp, O(n) spațiu
