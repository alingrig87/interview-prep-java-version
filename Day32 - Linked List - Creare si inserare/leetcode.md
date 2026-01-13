# Probleme LeetCode - Day 32: Linked List - Creare și Inserare

## 🎯 Problema Recomandată: Add Two Numbers (LeetCode 2)

### 📖 Descrierea Problemei
Adună două numere reprezentate ca liste simplu înlănțuite (cifrele sunt în ordine inversă).

**Exemplu:**
- Input: `l1 = [2,4,3]`, `l2 = [5,6,4]` (reprezintă 342 + 465)
- Output: `[7,0,8]` (reprezintă 807)

### 🌍 Paralele cu Viața Reală

**Analogia: Adunare manuală cu transport**

Ai două numere scrise pe hârtie, cifră cu cifră, dar în ordine inversă. Vrei să le aduni manual, așa cum ai învățat la școală, cu transport (carry).

**Cum ai rezolva problema reală:**
1. Ai două numere: 342 (scris invers: 2→4→3) și 465 (scris invers: 5→6→4)
2. Începi de la prima cifră (unități): 2 + 5 = 7, fără transport
3. A doua cifră (zeci): 4 + 6 = 10, scrii 0, transport 1
4. A treia cifră (sute): 3 + 4 + 1 (transport) = 8
5. Rezultat: 807 (scris invers: 7→0→8)

**Exemplu concret:**
- Lista1: 2 → 4 → 3 (342)
- Lista2: 5 → 6 → 4 (465)
- Adunare: 7 → 0 → 8 (807)

### 💡 Hinturi pentru Cod

1. **Parcurge ambele liste simultan**:
   - `carry = 0`
   - Pentru fiecare poziție:
     - `sum = l1->val + l2->val + carry`
     - Cifra nouă = `sum % 10`
     - Transport = `sum / 10`
     - Creează nod nou și adaugă-l la rezultat
   - Continuă până când ambele liste sunt epuizate și carry este 0

**Complexitate:** O(max(m,n)) timp, O(max(m,n)) spațiu

---

## 🎯 Problema Suplimentară: Insert into a Sorted Circular Linked List (LeetCode 708)

### 📖 Descrierea Problemei
Inserează un nod într-o listă circulară sortată, menținând ordinea sortată.

**Exemplu:**
- Input: `head = [3,4,1]`, `insertVal = 2`
- Output: `[3,4,1,2]` sau `[3,4,2,1]` (orice poziție validă)

### 🌍 Paralele cu Viața Reală

**Analogia: Inserare persoană în cerc sortat**

Ai un cerc de persoane așezate în ordine (de exemplu, după înălțime). Vrei să adaugi o persoană nouă în poziția corectă pentru a menține ordinea.

**Cum ai rezolva problema reală:**
1. Ai cerc: Persoana1 → Persoana2 → Persoana3 → (înapoi la Persoana1)
2. Parcurgi cercul și găsești poziția unde persoana nouă se încadrează
3. Inserează persoana nouă între două persoane adiacente unde ordinea este corectă

### 💡 Hinturi pentru Cod

1. **Parcurge lista circulară**:
   - Găsește poziția unde `insertVal` se încadrează între `curr->val` și `curr->next->val`
   - Sau găsește "break point"-ul (unde `curr->val > curr->next->val`)
   - Inserează nodul nou la poziția găsită

**Complexitate:** O(n) timp, O(1) spațiu
