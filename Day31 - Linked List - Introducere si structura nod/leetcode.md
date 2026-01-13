# Probleme LeetCode - Day 31: Linked List - Introducere și Structură Nod

## 🎯 Problema Recomandată: Reverse Linked List (LeetCode 206)

### 📖 Descrierea Problemei
Inversează o listă simplu înlănțuită.

**Exemplu:**
- Input: `head = [1,2,3,4,5]`
- Output: `[5,4,3,2,1]`

### 🌍 Paralele cu Viața Reală

**Analogia: Răsturnare lanț de persoane care se țin de mână**

Ai un lanț de persoane care se țin de mână, fiecare indică următoarea persoană. Vrei să inversezi lanțul astfel încât prima persoană să devină ultima și ultima prima.

**Cum ai rezolva problema reală:**
1. Ai lanțul: Persoana1 → Persoana2 → Persoana3 → Persoana4 → NULL
2. Folosești trei pointeri:
   - `prev` = NULL (persoana anterioară)
   - `curr` = prima persoană
   - `next` = următoarea persoană
3. Pentru fiecare persoană:
   - Salvează următoarea persoană
   - Fă ca persoana curentă să indice persoana anterioară
   - Mută pointerii: prev = curr, curr = next
4. Continuă până când curr devine NULL
5. Rezultat: NULL ← Persoana1 ← Persoana2 ← Persoana3 ← Persoana4

**Exemplu concret:**
- Lista: 1 → 2 → 3 → 4 → NULL
- După inversare: NULL ← 1 ← 2 ← 3 ← 4

### 💡 Hinturi pentru Cod

1. **Folosește trei pointeri**:
   - `prev = NULL`, `curr = head`, `next = NULL`
   - Cât timp `curr != NULL`:
     - `next = curr->next` (salvează următorul)
     - `curr->next = prev` (inversează legătura)
     - `prev = curr`, `curr = next` (mută pointerii)
   - Returnează `prev` (noul head)

**Complexitate:** O(n) timp, O(1) spațiu

---

## 🎯 Problema Suplimentară: Delete Node in a Linked List (LeetCode 237)

### 📖 Descrierea Problemei
Șterge un nod dintr-o listă simplu înlănțuită, având doar acces la nodul de șters.

**Exemplu:**
- Input: `head = [4,5,1,9]`, `node = 5`
- Output: `[4,1,9]` (nodul 5 este șters)

### 🌍 Paralele cu Viața Reală

**Analogia: Ștergere persoană din lanț fără să știi persoana anterioară**

Ai un lanț de persoane și vrei să ștergi o persoană, dar ai acces doar la persoana de șters, nu la cea anterioară.

**Cum ai rezolva problema reală:**
1. Nu poți șterge direct persoana (nu știi persoana anterioară)
2. Soluție: copiezi datele persoanei următoare în persoana curentă
3. Ștergi persoana următoare (acum ai acces la ea prin persoana curentă)

### 💡 Hinturi pentru Cod

1. **Copiază datele următorului nod**:
   - `node->data = node->next->data`
   - `node->next = node->next->next`
   - Nu poți șterge ultimul nod cu această metodă

**Complexitate:** O(1) timp, O(1) spațiu
