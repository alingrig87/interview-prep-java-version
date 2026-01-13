# Probleme LeetCode - Day 42: Stack - Implementare cu Array

## 🎯 Problema Recomandată: Implement Stack using Queues (LeetCode 225)

### 📖 Descrierea Problemei
Implementează un stack folosind doar queue-uri (cozi).

**Exemplu:**
- `push(1)`, `push(2)`, `top()` → `2`, `pop()` → `2`

### 🌍 Paralele cu Viața Reală

**Analogia: Simulare grămadă folosind două cozi**

Ai două cozi (rânduri) și vrei să simulezi comportamentul unei grămezi (LIFO) folosind doar cozi (FIFO).

**Cum ai rezolva problema reală:**
1. Ai două cozi: Queue1 și Queue2
2. Pentru push: adaugi elementul în Queue1
3. Pentru pop/top: muți toate elementele din Queue1 în Queue2, păstrând ultimul în Queue1
4. Ultimul element este cel de pe "top" al stack-ului
5. Apoi schimbi Queue1 cu Queue2

**Exemplu concret:**
- Push(1): Queue1 = [1]
- Push(2): Queue1 = [1, 2]
- Pop: Mută 1 în Queue2, rămâne 2 în Queue1 → pop 2
- Queue1 = [1] (din Queue2)

### 💡 Hinturi pentru Cod

1. **Folosește două queue-uri**:
   - `q1` și `q2`
   - Push: adaugă în `q1`
   - Pop/Top: mută n-1 elemente din `q1` în `q2`, ultimul rămâne în `q1`
   - Schimbă `q1` cu `q2`

**Complexitate:** O(1) timp pentru push, O(n) timp pentru pop/top, O(n) spațiu

---

## 🎯 Problema Suplimentară: Daily Temperatures (LeetCode 739)

### 📖 Descrierea Problemei
Pentru fiecare zi, găsește numărul de zile până la o zi mai caldă.

**Exemplu:**
- Input: `temperatures = [73,74,75,71,69,72,76,73]`
- Output: `[1,1,4,2,1,1,0,0]` (după 1 zi găsești o zi mai caldă pentru 73, etc.)

### 🌍 Paralele cu Viața Reală

**Analogia: Așteptare zile mai calde**

Ai înregistrări de temperatură zilnică și vrei să știi pentru fiecare zi câte zile trebuie să aștepți până la o zi mai caldă.

**Cum ai rezolva problema reală:**
1. Ai temperaturi: [73, 74, 75, 71, 69, 72, 76, 73]
2. Folosești un stack pentru a ține minte zilele care încă așteaptă o zi mai caldă
3. Pentru fiecare zi:
   - Cât timp stack-ul nu este gol și temperatura curentă > temperatura de pe stack:
     - Calculează diferența de zile
     - Scoate ziua de pe stack
   - Adaugă ziua curentă pe stack

### 💡 Hinturi pentru Cod

1. **Folosește Stack cu indici**:
   - Stack-ul păstrează indicii zilelor care încă așteaptă
   - Pentru fiecare zi `i`:
     - Cât timp `stack` nu este gol și `temperatures[i] > temperatures[stack.top()]`:
       - `result[stack.top()] = i - stack.top()`
       - Pop de pe stack
     - Push `i` pe stack

**Complexitate:** O(n) timp, O(n) spațiu
