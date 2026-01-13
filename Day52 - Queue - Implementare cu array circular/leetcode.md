# Probleme LeetCode - Day 52: Queue - Implementare cu Array Circular

## 🎯 Problema Recomandată: Design Circular Deque (LeetCode 641)

### 📖 Descrierea Problemei
Implementează o coadă dublă circulară (deque) care suportă inserare/ștergere la ambele capete.

**Exemplu:**
- `MyCircularDeque(3)`
- `insertLast(1)` → `true`, `insertLast(2)` → `true`, `insertFront(3)` → `true`
- `insertFront(4)` → `false` (coadă plină)
- `getRear()` → `2`, `isFull()` → `true`
- `deleteLast()` → `true`, `getRear()` → `1`

### 🌍 Paralele cu Viața Reală

**Analogia: Coadă dublă la un magazin**

Ai un magazin cu o coadă unde clienții pot intra și ieși de la ambele capete (față și spate). Coada este circulară - când ajungi la un capăt, continui de la celălalt.

**Cum ai rezolva problema reală:**
1. Ai o coadă circulară: [_, _, _]
2. Client intră din spate: [_, _, Client1]
3. Client intră din față: [Client2, _, Client1]
4. Client intră din spate: [Client2, Client3, Client1] (coadă plină)
5. Client încearcă să intre → refuzat
6. Client pleacă din spate: [Client2, Client3, _]
7. Client nou intră din față: [Client4, Client3, _]

### 💡 Hinturi pentru Cod

1. **Folosește Array Circular cu doi pointeri**:
   - `data[]`: array pentru elemente
   - `front`: indexul primului element
   - `rear`: indexul ultimului element
   - `size`: numărul de elemente
   - `capacity`: capacitatea maximă
2. **Operații**:
   - `insertFront`: adaugă la `front`, `front = (front - 1 + capacity) % capacity`
   - `insertLast`: adaugă la `rear`, `rear = (rear + 1) % capacity`
   - `deleteFront`: elimină de la `front`, `front = (front + 1) % capacity`
   - `deleteLast`: elimină de la `rear`, `rear = (rear - 1 + capacity) % capacity`

**Complexitate:** O(1) timp pentru toate operațiile, O(n) spațiu

---

## 🎯 Problema Suplimentară: Design Hit Counter (LeetCode 362)

### 📖 Descrierea Problemei
Implementează un contor de hit-uri care numără hit-urile din ultimele 5 minute.

**Exemplu:**
- `hit(1)`, `hit(2)`, `hit(3)`, `getHits(4)` → `3`
- `hit(300)`, `getHits(300)` → `4`, `getHits(301)` → `3`

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare vizitatori în ultimele 5 minute**

Ai un site web și vrei să numeri câți vizitatori au accesat site-ul în ultimele 5 minute.

**Cum ai rezolva problema reală:**
1. Folosești o coadă pentru a păstra timestamp-urile hit-urilor
2. Când vine un hit nou, adaugă timestamp-ul în coadă
3. Când calculezi numărul de hit-uri, elimină hit-urile mai vechi de 5 minute
4. Returnează dimensiunea cozii

### 💡 Hinturi pentru Cod

1. **Folosește Queue pentru timestamp-uri**:
   - `queue`: coadă pentru timestamp-uri
   - `hit(timestamp)`: adaugă timestamp în coadă
   - `getHits(timestamp)`: elimină hit-uri mai vechi de 5 minute, returnează dimensiunea cozii

**Complexitate:** O(1) amortizat timp, O(n) spațiu
