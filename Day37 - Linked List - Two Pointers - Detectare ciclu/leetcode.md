# Probleme LeetCode - Day 37: Linked List - Two Pointers - Detectare Ciclu

## 🎯 Problema Recomandată: Linked List Cycle II (LeetCode 142)

### 📖 Descrierea Problemei
Găsește nodul de la începutul ciclului într-o listă simplu înlănțuită cu ciclu.

**Exemplu:**
- Input: `head = [3,2,0,-4]`, `pos = 1` (ultimul nod indică nodul de la index 1)
- Output: nodul de la index 1 (începutul ciclului)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire punct de întâlnire într-o cursă circulară**

Ai o cursă pe o pistă circulară și vrei să găsești exact unde începe bucla. Folosești strategia "tort și iepure": când se întâlnesc, mută unul la start și continuă cu aceeași viteză - se vor întâlni la începutul buclei.

**Cum ai rezolva problema reală:**
1. Ai doi alergători pe pistă:
   - Unul merge cu viteză normală (tort)
   - Altul merge cu dublă viteză (iepure)
2. Când se întâlnesc prima dată, știi că există o buclă
3. Mută tort-ul la start și continuă amândoi cu viteză normală
4. Se vor întâlni exact la începutul buclei

**Exemplu concret:**
- Lista: 3 → 2 → 0 → -4 → (înapoi la 2)
- Prima întâlnire: după câțiva pași, slow și fast se întâlnesc
- Mută slow la head și continuă cu aceeași viteză
- A doua întâlnire: la nodul 2 (începutul ciclului)

### 💡 Hinturi pentru Cod

1. **Folosește Floyd's Cycle Detection**:
   - Găsește prima întâlnire (slow și fast)
   - Mută `slow = head`
   - Continuă cu ambele la viteză normală până se întâlnesc din nou
   - Punctul de întâlnire este începutul ciclului

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Palindrome Linked List (LeetCode 234)

### 📖 Descrierea Problemei
Verifică dacă o listă simplu înlănțuită este palindrom.

**Exemplu:**
- Input: `head = [1,2,2,1]`
- Output: `true` (este palindrom)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare palindrom într-un rând de persoane**

Ai un rând de persoane și vrei să verifici dacă rândul se citește la fel de la stânga la dreapta și de la dreapta la stânga.

**Cum ai rezolva problema reală:**
1. Găsește mijlocul listei (Two Pointers)
2. Inversează a doua jumătate
3. Compară prima jumătate cu a doua jumătate inversată
4. Dacă toate elementele coincid, este palindrom

### 💡 Hinturi pentru Cod

1. **Folosește Three Steps**:
   - Găsește mijlocul (Two Pointers)
   - Inversează a doua jumătate
   - Compară cele două jumătăți

**Complexitate:** O(n) timp, O(1) spațiu
