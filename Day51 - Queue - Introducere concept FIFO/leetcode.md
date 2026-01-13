# Probleme LeetCode - Day 51: Queue - Introducere Concept FIFO

## 🎯 Problema Recomandată: Design Circular Queue (LeetCode 622)

### 📖 Descrierea Problemei
Implementează o coadă circulară (queue) cu operații enqueue, dequeue, front, rear, isEmpty, isFull.

**Exemplu:**
- `MyCircularQueue(3)` → `[null, null, null, null]`
- `enQueue(1)` → `true`, `enQueue(2)` → `true`, `enQueue(3)` → `true`
- `enQueue(4)` → `false` (coadă plină)
- `rear()` → `3`, `isFull()` → `true`
- `deQueue()` → `true`, `enQueue(4)` → `true`
- `rear()` → `4`

### 🌍 Paralele cu Viața Reală

**Analogia: Coadă circulară la un magazin**

Ai un magazin cu un număr fix de locuri la coadă. Când un client pleacă (dequeue), locul devine disponibil pentru un client nou. Coada este circulară - când ajungi la sfârșit, continui de la început.

**Cum ai rezolva problema reală:**
1. Ai o coadă cu 3 locuri: [_, _, _]
2. Client 1 intră: [Client1, _, _]
3. Client 2 intră: [Client1, Client2, _]
4. Client 3 intră: [Client1, Client2, Client3] (coadă plină)
5. Client 4 încearcă să intre → refuzat (coadă plină)
6. Client 1 pleacă: [_, Client2, Client3]
7. Client 4 intră: [Client4, Client2, Client3] (circular - locul 0 devine disponibil)

**Exemplu concret:**
- Coadă circulară de dimensiune 3
- Front indică primul element, Rear indică ultimul element
- Când Rear ajunge la sfârșit, se întoarce la început (circular)

### 💡 Hinturi pentru Cod

1. **Folosește Array Circular**:
   - `data[]`: array pentru elemente
   - `front`: indexul primului element
   - `rear`: indexul ultimului element
   - `size`: numărul de elemente
   - `capacity`: capacitatea maximă
2. **Operații**:
   - `enQueue`: dacă nu este plin, adaugă la `rear`, `rear = (rear + 1) % capacity`
   - `deQueue`: dacă nu este gol, elimină de la `front`, `front = (front + 1) % capacity`

**Complexitate:** O(1) timp pentru toate operațiile, O(n) spațiu

---

## 🎯 Problema Suplimentară: Moving Average from Data Stream (LeetCode 346)

### 📖 Descrierea Problemei
Calculează media mobilă a ultimelor k elemente dintr-un stream de date.

**Exemplu:**
- `MovingAverage(3)`, `next(1)` → `1.0`, `next(10)` → `5.5`, `next(3)` → `4.67`, `next(5)` → `6.0`

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul medie mobilă pentru prețuri**

Ai un stream de prețuri zilnice și vrei să calculezi media prețurilor din ultimele k zile.

**Cum ai rezolva problema reală:**
1. Ai un stream: 1, 10, 3, 5, ...
2. Folosești o coadă pentru a păstra ultimele k elemente
3. Când vine un element nou:
   - Dacă coada are k elemente, elimină cel mai vechi (dequeue)
   - Adaugă elementul nou (enqueue)
   - Calculează media elementelor din coadă

### 💡 Hinturi pentru Cod

1. **Folosește Queue**:
   - `queue`: coadă pentru ultimele k elemente
   - `sum`: suma elementelor din coadă
   - `next(val)`: dacă `queue.size() == k`, `sum -= queue.dequeue()`
   - `queue.enqueue(val)`, `sum += val`
   - Returnează `sum / queue.size()`

**Complexitate:** O(1) timp amortizat, O(k) spațiu
