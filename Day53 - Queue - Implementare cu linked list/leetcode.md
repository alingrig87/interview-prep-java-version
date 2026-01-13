# Probleme LeetCode - Day 53: Queue - Implementare cu Linked List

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

## 🎯 Problema Suplimentară: Design Phone Directory (LeetCode 379)

### 📖 Descrierea Problemei
Implementează un director telefonic care alocă și eliberează numere.

**Exemplu:**
- `PhoneDirectory(3)` → numere disponibile: 0, 1, 2
- `get()` → `0`, `get()` → `1`, `check(2)` → `true`, `get()` → `2`
- `check(2)` → `false`, `release(2)`, `check(2)` → `true`

### 🌍 Paralele cu Viața Reală

**Analogia: Alocare numere de telefon**

Ai un sistem de alocare numere de telefon. Când cineva cere un număr, primește unul disponibil. Când eliberează un număr, devine disponibil din nou.

**Cum ai rezolva problema reală:**
1. Folosești o coadă pentru a păstra numerele disponibile
2. `get()`: returnează primul număr din coadă (dequeue)
3. `check(num)`: verifică dacă numărul este în coadă
4. `release(num)`: adaugă numărul înapoi în coadă (enqueue)

### 💡 Hinturi pentru Cod

1. **Folosește Queue și Set**:
   - `queue`: coadă pentru numere disponibile
   - `set`: set pentru numere alocate
   - `get()`: dequeue din `queue`, adaugă în `set`
   - `check(num)`: verifică dacă nu este în `set`
   - `release(num)`: elimină din `set`, enqueue în `queue`

**Complexitate:** O(1) timp pentru toate operațiile, O(n) spațiu
