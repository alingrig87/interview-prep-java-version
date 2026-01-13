# Probleme LeetCode - Day 01: Array Introducere și Accesare Elemente

## 🎯 Problema Recomandată: Build Array from Permutation (LeetCode 1920)

### 📖 Descrierea Problemei
Construiește un array `ans` de lungime `n` unde `ans[i] = nums[nums[i]]` pentru fiecare `i` în intervalul `[0, n-1]`.

**Exemplu:**
- Input: `nums = [0,2,1,5,3,4]`
- Output: `[0,1,2,4,5,3]`
- Explicație: `ans[0] = nums[nums[0]] = nums[0] = 0`, `ans[1] = nums[nums[1]] = nums[2] = 1`, etc.

### 🌍 Paralele cu Viața Reală

**Analogia: Scaune numerotate într-o sală de conferințe**

Imaginează-ți că ai o sală cu scaune numerotate de la 0 la n-1. Fiecare persoană primește un bilet cu un număr care indică pe ce scaun să se așeze. Dar biletul nu indică direct scaunul, ci indică un alt bilet care la rândul său indică scaunul final.

**Cum ai rezolva problema reală:**
1. Ai o listă de bilete (array-ul `nums`)
2. Pentru fiecare persoană la poziția `i`, citești numărul de pe biletul ei (`nums[i]`)
3. Apoi folosești acel număr ca index pentru a găsi biletul următor (`nums[nums[i]]`)
4. Scaunul final este numărul de pe al doilea bilet

**Exemplu concret:**
- Persoana 0 are biletul cu numărul 0 → biletul 0 indică scaunul 0
- Persoana 1 are biletul cu numărul 2 → biletul 2 indică scaunul 1
- Persoana 2 are biletul cu numărul 1 → biletul 1 indică scaunul 2

### 💡 Hinturi pentru Cod

1. **Creează un array nou** pentru rezultat, de aceeași lungime ca `nums`
2. **Parcurge array-ul** de la 0 la n-1
3. **Pentru fiecare index `i`**: 
   - Accesează `nums[i]` pentru a obține primul index
   - Folosește acel index pentru a accesa `nums[nums[i]]`
   - Pune rezultatul în `ans[i]`
4. **Returnează array-ul nou**

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Running Sum of 1d Array (LeetCode 1480)

### 📖 Descrierea Problemei
Calculează suma cumulativă a unui array: `runningSum[i] = sum(nums[0]...nums[i])`

**Exemplu:**
- Input: `nums = [1,2,3,4]`
- Output: `[1,3,6,10]`

### 🌍 Paralele cu Viața Reală

**Analogia: Cont bancar cu tranzacții**

Imaginează-ți că ai un cont bancar și primești zilnic sume de bani. Suma cumulativă reprezintă cât bani ai în total după fiecare zi.

**Cum ai rezolva problema reală:**
1. Începi cu suma 0 (sau prima sumă)
2. Pentru fiecare zi nouă, aduni suma zilei la totalul anterior
3. Notezi totalul după fiecare zi

### 💡 Hinturi pentru Cod

1. **Primul element** din rezultat este primul element din `nums`
2. **Pentru fiecare element următor**: adună elementul curent la suma anterioară
3. Poți modifica array-ul original sau crea unul nou

**Complexitate:** O(n) timp, O(1) spațiu (dacă modifici array-ul original)
