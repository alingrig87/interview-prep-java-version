# Probleme LeetCode - Day 47: Stack - Monotonic Stack

## 🎯 Problema Recomandată: Largest Rectangle in Histogram (LeetCode 84)

### 📖 Descrierea Problemei
Găsește aria maximă a unui dreptunghi într-un histogram.

**Exemplu:**
- Input: `heights = [2,1,5,6,2,3]`
- Output: `10` (dreptunghi cu înălțimea 5 și lățimea 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cea mai mare suprafață de teren într-un teren cu înălțimi diferite**

Ai un teren cu zone de înălțimi diferite (histogram) și vrei să găsești cea mai mare suprafață dreptunghiulară care poate fi construită.

**Cum ai rezolva problema reală:**
1. Ai înălțimi: [2, 1, 5, 6, 2, 3]
2. Folosești un monotonic stack (stack care menține elementele în ordine crescătoare sau descrescătoare)
3. Pentru fiecare înălțime:
   - Cât timp stack-ul nu este gol și înălțimea curentă < înălțimea de pe stack:
     - Calculează aria dreptunghiului cu înălțimea de pe stack
     - Scoate înălțimea de pe stack
   - Adaugă înălțimea curentă pe stack
4. Calculează aria pentru elementele rămase pe stack

**Exemplu concret:**
- Înălțimi: [2, 1, 5, 6, 2, 3]
- Stack: [2] → [1] (2 < 1, calculează aria cu 2) → [1,5] → [1,5,6] → [1,2] (6 și 5 < 2, calculează arii)
- Aria maximă: 10 (înălțime 5, lățime 2)

### 💡 Hinturi pentru Cod

1. **Folosește Monotonic Stack**:
   - Stack păstrează indicii în ordine crescătoare de înălțimi
   - Pentru fiecare înălțime `heights[i]`:
     - Cât timp stack nu este gol și `heights[i] < heights[stack.top()]`:
       - `h = heights[stack.top()]`, pop
       - `width = i - stack.top() - 1` (sau `i` dacă stack este gol)
       - `area = h * width`
       - Actualizează aria maximă
     - Push `i` pe stack

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Trapping Rain Water (LeetCode 42) - cu Monotonic Stack

### 📖 Descrierea Problemei
Calculează câtă apă poate fi captată între ziduri de înălțimi diferite (folosind monotonic stack).

**Exemplu:**
- Input: `height = [0,1,0,2,1,0,1,3,2,1,2,1]`
- Output: `6` (unități de apă captate)

### 🌍 Paralele cu Viața Reală

**Analogia: Captare apă de ploaie între ziduri**

Ai o serie de ziduri de înălțimi diferite și vrei să calculezi câtă apă de ploaie se poate acumula între ele.

**Cum ai rezolva problema reală:**
1. Folosești monotonic stack pentru a găsi zidurile mai înalte la stânga și dreapta
2. Pentru fiecare zid, calculezi apă captată = min(stânga_înalt, dreapta_înalt) - înălțime_curentă
3. Sumă toate ariile de apă

### 💡 Hinturi pentru Cod

1. **Folosește Monotonic Stack**:
   - Stack păstrează indicii în ordine descrescătoare de înălțimi
   - Când găsești un zid mai înalt, calculează apă captată între zidul de pe stack și zidul curent

**Complexitate:** O(n) timp, O(n) spațiu
