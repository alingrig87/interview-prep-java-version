# Probleme LeetCode - Day 15: Two Pointers - Probleme Complexe

## 🎯 Problema Recomandată: Container With Most Water (LeetCode 11)

### 📖 Descrierea Problemei
Găsește două linii verticale care formează un container cu cea mai mare cantitate de apă.

**Exemplu:**
- Input: `height = [1,8,6,2,5,4,8,3,7]`
- Output: `49` (liniile la indici 1 și 8: min(8,7) * (8-1) = 7 * 7 = 49)

### 🌍 Paralele cu Viața Reală

**Analogia: Construire rezervor de apă între două ziduri**

Ai o serie de ziduri de înălțimi diferite și vrei să construiești un rezervor între două ziduri. Cantitatea de apă depinde de înălțimea zidului mai scurt și de distanța dintre ziduri.

**Cum ai rezolva problema reală:**
1. Ai ziduri de înălțimi: [1, 8, 6, 2, 5, 4, 8, 3, 7]
2. Pui un pointer la primul zid (`left`) și unul la ultimul zid (`right`)
3. Calculezi volumul: `min(height[left], height[right]) * (right - left)`
4. Dacă `height[left] < height[right]`, mută `left` la dreapta (caută zid mai înalt)
5. Dacă `height[left] >= height[right]`, mută `right` la stânga
6. Ține minte volumul maxim găsit

**Exemplu concret:**
- left=0 (înălțime 1), right=8 (înălțime 7) → volum = min(1,7) * 8 = 8
- left=1 (înălțime 8), right=8 (înălțime 7) → volum = min(8,7) * 7 = 49 (maxim!)

### 💡 Hinturi pentru Cod

1. **Folosește Two Pointers**:
   - `left = 0`, `right = n - 1`
   - `maxWater = 0`
   - Cât timp `left < right`:
     - `currentWater = min(height[left], height[right]) * (right - left)`
     - `maxWater = max(maxWater, currentWater)`
     - Dacă `height[left] < height[right]`, `left++`
     - Altfel, `right--`

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Trapping Rain Water (LeetCode 42) - varianta simplificată

### 📖 Descrierea Problemei
Calculează câtă apă poate fi captată între ziduri de înălțimi diferite.

**Exemplu:**
- Input: `height = [0,1,0,2,1,0,1,3,2,1,2,1]`
- Output: `6` (unități de apă captate)

### 🌍 Paralele cu Viața Reală

**Analogia: Captare apă de ploaie între ziduri**

Ai o serie de ziduri și vrei să calculezi câtă apă de ploaie se poate acumula între ele. Apa se acumulează doar dacă există ziduri mai înalte pe ambele părți.

**Cum ai rezolva problema reală:**
1. Pentru fiecare poziție, calculezi înălțimea maximă la stânga și la dreapta
2. Cantitatea de apă la poziția `i` = `min(maxLeft, maxRight) - height[i]` (dacă pozitiv)
3. Sumă toate cantitățile

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Two Pointers**:
   - `left = 0`, `right = n - 1`
   - `leftMax = 0`, `rightMax = 0`
   - Cât timp `left < right`:
     - Dacă `height[left] < height[right]`:
       - Dacă `height[left] >= leftMax`, `leftMax = height[left]`
       - Altfel, adaugă `leftMax - height[left]` la total
       - `left++`
     - Similar pentru `right`

**Complexitate:** O(n) timp, O(1) spațiu
