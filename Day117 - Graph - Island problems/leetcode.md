# Probleme LeetCode - Day 117: Graph - Island Problems

## 🎯 Problema Recomandată: Number of Islands (LeetCode 200)

### 📖 Descrierea Problemei
Găsește numărul de insule într-o matrice 2D (componente conexe de '1').

**Exemplu:**
- Input: `grid = [["1","1","1","1","0"],["1","1","0","1","0"],["1","1","0","0","0"],["0","0","0","0","0"]]`
- Output: `1` (o singură insulă)

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare insule pe o hartă**

Ai o hartă cu apă (0) și pământ (1) și vrei să numeri câte insule există (zone de pământ conectate).

**Cum ai rezolva problema reală:**
1. Parcurge matricea și pentru fiecare celulă de pământ (1) nevizitată:
   - Incrementează contorul de insule
   - Folosește DFS pentru a marca toate celulele conectate (sus, jos, stânga, dreapta) ca vizitate
2. Continuă până când ai parcurs toată matricea

**Exemplu concret:**
- Grid: 1 1 1 1 0
        1 1 0 1 0
        1 1 0 0 0
        0 0 0 0 0
- Celula (0,0): 1 → insulă nouă → DFS marchează toate celulele conectate
- Rezultat: 1 insulă

### 💡 Hinturi pentru Cod

1. **Folosește DFS**:
   - `visited[][]`: matrice pentru celule vizitate
   - Pentru fiecare celulă `grid[i][j] == '1'` nevizitată:
     - Incrementează contorul
     - Apelează `dfs(i, j)` pentru a marca toate celulele conectate
   - DFS: marchează celula ca vizitată, explorează vecinii (sus, jos, stânga, dreapta)

**Complexitate:** O(m*n) timp, O(m*n) spațiu

---

## 🎯 Problema Suplimentară: Max Area of Island (LeetCode 695)

### 📖 Descrierea Problemei
Găsește aria maximă a unei insule (numărul maxim de celule conectate).

**Exemplu:**
- Input: `grid = [[0,0,1,0,0,0,0,1,0,0,0,0,0],[0,0,0,0,0,0,0,1,1,1,0,0,0]]`
- Output: `6` (insula cu aria maximă are 6 celule)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire cea mai mare insulă**

Similar cu problema anterioară, dar vrei să găsești insula cu cea mai mare suprafață.

**Cum ai rezolva problema reală:**
1. Similar cu Number of Islands, dar calculezi aria fiecărei insule
2. Ții minte aria maximă găsită

### 💡 Hinturi pentru Cod

1. **Folosește DFS cu Calcul Arie**:
   - Similar cu Number of Islands, dar returnează aria insulei
   - Actualizează aria maximă

**Complexitate:** O(m*n) timp, O(m*n) spațiu
