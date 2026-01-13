# Probleme LeetCode - Day 35: Linked List - Inversare Listă Simplă

## 🎯 Problema Recomandată: Reverse Linked List II (LeetCode 92)

### 📖 Descrierea Problemei
Inversează o porțiune a unei liste simplu înlănțuite între pozițiile left și right.

**Exemplu:**
- Input: `head = [1,2,3,4,5]`, `left = 2`, `right = 4`
- Output: `[1,4,3,2,5]` (porțiunea [2,3,4] este inversată)

### 🌍 Paralele cu Viața Reală

**Analogia: Inversare porțiune din lanț**

Ai un lanț de persoane și vrei să inversezi doar o porțiune din mijloc, păstrând restul neschimbat.

**Cum ai rezolva problema reală:**
1. Ai lanțul: Persoana1 → Persoana2 → Persoana3 → Persoana4 → Persoana5
2. Vrei să inversezi doar Persoana2 → Persoana3 → Persoana4
3. Pași:
   - Găsește persoana înainte de porțiunea de inversat
   - Inversează porțiunea (similar cu inversarea completă)
   - Reconectează porțiunea inversată la restul lanțului

**Exemplu concret:**
- Lista: 1 → 2 → 3 → 4 → 5, left = 2, right = 4
- Găsește nodul înainte (1) și nodul după (5)
- Inversează: 2 → 3 → 4 devine 4 → 3 → 2
- Reconectează: 1 → 4 → 3 → 2 → 5

### 💡 Hinturi pentru Cod

1. **Găsește nodurile de graniță**:
   - Găsește nodul înainte de `left` (sau folosește dummy dacă left = 1)
   - Găsește primul nod din porțiunea de inversat
2. **Inversează porțiunea**:
   - Folosește logica de inversare normală pentru nodurile de la left la right
3. **Reconectează**:
   - Conectează nodul înainte la ultimul nod inversat
   - Conectează primul nod inversat la nodul după right

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Swap Nodes in Pairs (LeetCode 24)

### 📖 Descrierea Problemei
Schimbă nodurile în perechi într-o listă simplu înlănțuită.

**Exemplu:**
- Input: `head = [1,2,3,4]`
- Output: `[2,1,4,3]` (nodurile sunt schimbate în perechi)

### 🌍 Paralele cu Viața Reală

**Analogia: Schimbare locuri în perechi într-un rând**

Ai un rând de persoane și vrei să schimbi locurile în perechi: prima cu a doua, a treia cu a patra, etc.

**Cum ai rezolva problema reală:**
1. Ai rândul: Persoana1 → Persoana2 → Persoana3 → Persoana4
2. Schimbă perechile:
   - Persoana1 ↔ Persoana2
   - Persoana3 ↔ Persoana4
3. Rezultat: Persoana2 → Persoana1 → Persoana4 → Persoana3

### 💡 Hinturi pentru Cod

1. **Folosește recursie sau iterație**:
   - Pentru fiecare pereche, schimbă legăturile
   - `first->next = second->next`
   - `second->next = first`
   - Continuă cu următoarea pereche

**Complexitate:** O(n) timp, O(1) spațiu
