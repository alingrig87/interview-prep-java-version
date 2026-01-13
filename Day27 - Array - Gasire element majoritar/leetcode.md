# Probleme LeetCode - Day 27: Găsire Element Majoritar

## 🎯 Problema Recomandată: Majority Element (LeetCode 169)

### 📖 Descrierea Problemei
Găsește elementul majoritar (apare de mai mult de n/2 ori) folosind algoritmul Boyer-Moore.

**Exemplu:**
- Input: `nums = [2,2,1,1,1,2,2]`
- Output: `2` (apare de 4 ori din 7, mai mult de 7/2=3.5)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire candidat câștigător la alegeri**

Ai o listă de voturi și vrei să găsești candidatul care a primit mai mult de jumătate din voturi. Nu vrei să numeri toate voturile pentru fiecare candidat - folosești algoritmul Boyer-Moore.

**Cum ai rezolva problema reală:**
1. Ai voturi: [A, A, B, B, B, A, A]
2. Algoritmul Boyer-Moore:
   - Presupune primul candidat ca majoritar
   - Contor = 1
   - Pentru fiecare vot următor:
     - Dacă votul este pentru candidatul curent, incrementează contorul
     - Dacă nu, decrementează contorul
     - Dacă contorul devine 0, schimbă candidatul majoritar cu votul curent
3. Candidatul rămas este majoritarul (dacă există)

**Exemplu concret:**
- Voturi: [2, 2, 1, 1, 1, 2, 2]
- Candidat = 2, contor = 1
- Vot 2: contor = 2
- Vot 1: contor = 1
- Vot 1: contor = 0 → schimbă candidat la 1, contor = 1
- Vot 1: contor = 2
- Vot 2: contor = 1
- Vot 2: contor = 0 → schimbă candidat la 2, contor = 1
- Candidat final: 2 (majoritar)

### 💡 Hinturi pentru Cod

1. **Folosește Boyer-Moore Voting Algorithm**:
   - `candidate = nums[0]`, `count = 1`
   - Pentru fiecare element:
     - Dacă `nums[i] == candidate`, `count++`
     - Altfel, `count--`
     - Dacă `count == 0`, `candidate = nums[i]`, `count = 1`
   - Returnează `candidate` (dacă știi că există majoritar)

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Majority Element II (LeetCode 229)

### 📖 Descrierea Problemei
Găsește toate elementele care apar de mai mult de n/3 ori.

**Exemplu:**
- Input: `nums = [3,2,3]`
- Output: `[3]` (apare de 2 ori din 3, mai mult de 3/3=1)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire candidați câștigători la alegeri (maxim 2)**

Ai o listă de voturi și vrei să găsești candidații care au primit mai mult de o treime din voturi (pot fi maxim 2 astfel de candidați).

**Cum ai rezolva problema reală:**
1. Similar cu Boyer-Moore, dar menții doi candidați și doi contoare
2. Pentru fiecare vot:
   - Dacă este pentru unul dintre candidați, incrementează contorul
   - Dacă nu și un contor este 0, schimbă candidatul
   - Altfel, decrementează ambele contoare
3. Verifică dacă candidații finali sunt într-adevăr majoritari

### 💡 Hinturi pentru Cod

1. **Extinde Boyer-Moore pentru 2 candidați**:
   - Menține `candidate1`, `count1`, `candidate2`, `count2`
   - Similar logic, dar pentru doi candidați
   - La final, verifică dacă candidații sunt majoritari

**Complexitate:** O(n) timp, O(1) spațiu
