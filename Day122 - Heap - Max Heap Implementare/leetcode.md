# Probleme LeetCode - Day 122: Heap - Max Heap Implementare

## 🎯 Problema Recomandată: Last Stone Weight (LeetCode 1046)

### 📖 Descrierea Problemei
Simulează procesul de zdrobire a pietrelor folosind Max Heap.

**Exemplu:**
- Input: `stones = [2,7,4,1,8,1]`
- Output: `1` (greutatea ultimei pietre rămase)

### 🌍 Paralele cu Viața Reală

**Analogia: Zdrobire pietre în joc**

Ai o grămadă de pietre cu greutăți diferite. La fiecare rundă, iei cele două cele mai grele pietre, le ciocnești, și păstrezi diferența (sau 0 dacă sunt egale).

**Cum ai rezolva problema reală:**
1. Ai pietre: [2, 7, 4, 1, 8, 1]
2. Folosești Max Heap pentru a găsi rapid cele două cele mai grele pietre:
   - Construiești Max Heap cu toate pietrele
   - La fiecare rundă: elimină cele două maxime, calculează diferența, dacă diferența > 0, adaugă-o înapoi în heap
3. Continuă până când rămâne 0 sau 1 piatră

**Exemplu concret:**
- Heap: [8, 7, 4, 2, 1, 1]
- Runda 1: 8 și 7 → diferența 1 → heap: [4, 2, 1, 1, 1]
- Runda 2: 4 și 2 → diferența 2 → heap: [2, 1, 1, 1]
- Runda 3: 2 și 1 → diferența 1 → heap: [1, 1, 1]
- Runda 4: 1 și 1 → diferența 0 → heap: [1]
- Rezultat: 1

### 💡 Hinturi pentru Cod

1. **Folosește Max Heap**:
   - Construiește Max Heap cu toate pietrele
   - Cât timp heap-ul are >= 2 elemente:
     - Elimină cele două maxime (pop de două ori)
     - Calculează diferența
     - Dacă diferența > 0, adaugă-o în heap
   - Returnează 0 dacă heap-ul este gol, altfel rădăcina

**Complexitate:** O(n log n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Kth Largest Element in a Stream (LeetCode 703)

### 📖 Descrierea Problemei
Găsește al k-lea cel mai mare element dintr-un stream de date (folosind Min Heap).

**Exemplu:**
- `KthLargest(3, [4,5,8,2])`, `add(3)` → `4`, `add(5)` → `5`, `add(10)` → `5`

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire al k-lea cel mai bun produs dintr-un stream**

Ai un stream continuu de produse și vrei să știi mereu care este al k-lea cel mai bun produs.

**Cum ai rezolva problema reală:**
1. Folosești Min Heap de dimensiune k
2. La fiecare adăugare, dacă heap-ul are k elemente și noul element > minimul, elimină minimul și adaugă noul element
3. Al k-lea cel mai mare este întotdeauna minimul din heap

### 💡 Hinturi pentru Cod

1. **Folosește Min Heap de Dimensiune k**:
   - La inițializare, construiește heap cu primele k elemente
   - La `add(val)`: dacă `val > heap.top()`, elimină minimul și adaugă val
   - Returnează `heap.top()` (al k-lea cel mai mare)

**Complexitate:** O(n log k) timp, O(k) spațiu
