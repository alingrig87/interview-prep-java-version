# Probleme LeetCode - Day 50: Stack - Probleme Complexe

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

## 🎯 Problema Suplimentară: Maximal Rectangle (LeetCode 85) - varianta simplificată

### 📖 Descrierea Problemei
Găsește dreptunghiul maxim într-o matrice binară (folosind Largest Rectangle in Histogram).

**Exemplu:**
- Input: `matrix = [["1","0","1","0","0"],["1","0","1","1","1"],["1","1","1","1","1"],["1","0","0","1","0"]]`
- Output: `6` (dreptunghi maxim)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cea mai mare suprafață dreptunghiulară într-o hartă**

Ai o hartă cu zone marcate (1) și zone ne marcate (0) și vrei să găsești cea mai mare suprafață dreptunghiulară continuă de zone marcate.

**Cum ai rezolva problema reală:**
1. Transformă problema în Largest Rectangle in Histogram:
   - Pentru fiecare linie, calculează înălțimile "histogramelor" (numărul de 1-uri consecutive de sus în jos)
   - Aplică algoritmul Largest Rectangle in Histogram pentru fiecare linie
   - Găsește aria maximă

### 💡 Hinturi pentru Cod

1. **Folosește Largest Rectangle in Histogram**:
   - Construiește un array de înălțimi pentru fiecare coloană
   - Pentru fiecare linie, aplică algoritmul Largest Rectangle in Histogram
   - Actualizează aria maximă

**Complexitate:** O(m*n) timp, O(n) spațiu
