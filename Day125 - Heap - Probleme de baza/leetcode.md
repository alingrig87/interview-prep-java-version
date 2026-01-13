# Probleme LeetCode - Day 125: Heap - Probleme de Bază

## 🎯 Problema Recomandată: Find Median from Data Stream (LeetCode 295)

### 📖 Descrierea Problemei
Găsește mediana dintr-un stream de date folosind două heap-uri (Max Heap și Min Heap).

**Exemplu:**
- `addNum(1)`, `addNum(2)`, `findMedian()` → `1.5`, `addNum(3)`, `findMedian()` → `2`

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul medie mobilă pentru prețuri**

Ai un stream continuu de prețuri și vrei să calculezi mediana (valoarea de la mijloc) la orice moment.

**Cum ai rezolva problema reală:**
1. Folosești două heap-uri:
   - Max Heap pentru prima jumătate (elementele mai mici)
   - Min Heap pentru a doua jumătate (elementele mai mari)
2. Menții heap-urile echilibrate (dimensiunea diferă cu cel mult 1)
3. Mediana = maximul din Max Heap (dacă dimensiunile sunt egale) sau media dintre max și min (dacă dimensiunile diferă)

**Exemplu concret:**
- Stream: 1, 2, 3
- Max Heap (jumătate mică): [1, 2]
- Min Heap (jumătate mare): [3]
- Mediană: (2 + 3) / 2 = 2.5 (dacă dimensiunile diferă) sau max din Max Heap = 2 (dacă dimensiunile sunt egale)

### 💡 Hinturi pentru Cod

1. **Folosește Două Heap-uri**:
   - `maxHeap`: pentru prima jumătate (elemente mai mici)
   - `minHeap`: pentru a doua jumătate (elemente mai mari)
   - La `addNum(val)`:
     - Adaugă în heap-ul corespunzător
     - Echilibrează heap-urile (dimensiunea diferă cu cel mult 1)
   - La `findMedian()`:
     - Dacă dimensiunile sunt egale: `(maxHeap.top() + minHeap.top()) / 2`
     - Altfel: `maxHeap.top()` (dacă maxHeap este mai mare)

**Complexitate:** O(log n) timp pentru addNum, O(1) timp pentru findMedian, O(n) spațiu

---

## 🎯 Problema Suplimentară: Sliding Window Median (LeetCode 480)

### 📖 Descrierea Problemei
Găsește mediana din fiecare fereastră glisantă de lungime k (folosind două heap-uri).

**Exemplu:**
- Input: `nums = [1,3,-1,-3,5,3,6,7]`, `k = 3`
- Output: `[1.0,-1.0,-1.0,3.0,5.0,6.0]` (medianele pentru fiecare fereastră)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul mediana temperaturilor pentru fiecare perioadă de k zile**

Ai înregistrări zilnice de temperatură și vrei să calculezi mediana pentru fiecare perioadă de k zile consecutive.

**Cum ai rezolva problema reală:**
1. Similar cu Find Median from Data Stream, dar pentru fiecare fereastră
2. Când fereastra se mișcă, elimină elementul care iese și adaugă elementul nou
3. Recalculează mediana pentru fereastra curentă

### 💡 Hinturi pentru Cod

1. **Folosește Două Heap-uri cu Eliminare Lazy**:
   - Similar cu Find Median, dar trebuie să elimini elemente când fereastra se mișcă
   - Folosești hash map pentru a marca elementele de eliminat (lazy deletion)

**Complexitate:** O(n log k) timp, O(k) spațiu
