# Probleme LeetCode - Day 145: Recursion - Probleme Simple

## 🎯 Problema Recomandată: Reverse Linked List (LeetCode 206) - cu recursie

### 📖 Descrierea Problemei
Inversează o listă simplu înlănțuită folosind recursie.

**Exemplu:**
- Input: `head = [1,2,3,4,5]`
- Output: `[5,4,3,2,1]`

### 🌍 Paralele cu Viața Reală

**Analogia: Răsturnare lanț de persoane folosind recursie**

Ai un lanț de persoane și vrei să-l răsturnezi folosind strategia recursivă: răstoarnă restul lanțului, apoi conectează prima persoană la sfârșit.

**Cum ai rezolva problema reală:**
1. Strategie recursivă:
   - Base case: dacă lista are 0 sau 1 element, returnează (deja inversată)
   - Recursive case: inversează restul listei (fără primul element)
   - Conectează primul element la sfârșitul listei inversate

**Exemplu concret:**
- Lista: 1 → 2 → 3 → 4 → 5
- Inversează restul: 5 → 4 → 3 → 2
- Conectează 1 la sfârșit: 5 → 4 → 3 → 2 → 1

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Base case: dacă `head == NULL || head->next == NULL`, returnează `head`
   - Recursive case: `newHead = reverseList(head->next)`
   - `head->next->next = head`, `head->next = NULL`
   - Returnează `newHead`

**Complexitate:** O(n) timp, O(n) spațiu (call stack)

---

## 🎯 Problema Suplimentară: Swap Nodes in Pairs (LeetCode 24) - cu recursie

### 📖 Descrierea Problemei
Schimbă nodurile în perechi într-o listă simplu înlănțuită folosind recursie.

**Exemplu:**
- Input: `head = [1,2,3,4]`
- Output: `[2,1,4,3]` (nodurile sunt schimbate în perechi)

### 🌍 Paralele cu Viața Reală

**Analogia: Schimbare locuri în perechi folosind recursie**

Ai un rând de persoane și vrei să schimbi locurile în perechi: prima cu a doua, a treia cu a patra, etc.

**Cum ai rezolva problema reală:**
1. Base case: dacă lista are < 2 elemente, returnează
2. Recursive case: schimbă primele două, apoi aplică recursiv pe restul listei

### 💡 Hinturi pentru Cod

1. **Folosește Recursie**:
   - Base case: dacă `head == NULL || head->next == NULL`, returnează `head`
   - Schimbă primele două noduri
   - Apelează recursiv pentru `head->next->next`

**Complexitate:** O(n) timp, O(n) spațiu
