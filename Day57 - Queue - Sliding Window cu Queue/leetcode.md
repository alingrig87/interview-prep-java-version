# Probleme LeetCode - Day 57: Queue - Sliding Window cu Queue

## 🎯 Problema Recomandată: Sliding Window Maximum (LeetCode 239)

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

## 🎯 Problema Suplimentară: Sliding Window Median (LeetCode 480) - varianta simplificată

### 📖 Descrierea Problemei
Găsește mediana din fiecare fereastră glisantă de lungime k.

**Exemplu:**
- Input: `nums = [1,3,-1,-3,5,3,6,7]`, `k = 3`
- Output: `[1.0,-1.0,-1.0,3.0,5.0,6.0]` (medianele pentru fiecare fereastră)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire mediana temperaturilor pentru fiecare perioadă de k zile**

Ai înregistrări zilnice de temperatură și vrei să găsești mediana temperaturilor pentru fiecare perioadă de k zile consecutive.

**Cum ai rezolva problema reală:**
1. Similar cu problema anterioară, dar în loc de maxim, calculezi mediana
2. Folosești două heap-uri (vei învăța mai târziu) sau sortezi fereastra curentă

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Sortare** (pentru început):
   - Pentru fiecare fereastră, sortează elementele și calculează mediana
2. **Metoda 2 - Two Heaps** (mai eficient, vei învăța mai târziu):
   - Folosește Max Heap și Min Heap pentru a menține mediana

**Complexitate:** O(n*k log k) timp cu sortare, O(k) spațiu
