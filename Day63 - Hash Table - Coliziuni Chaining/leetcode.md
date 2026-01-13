# Probleme LeetCode - Day 63: Hash Table - Coliziuni Chaining

## 🎯 Problema Recomandată: Design HashMap (LeetCode 706)

### 📖 Descrierea Problemei
Implementează un hash map folosind chaining pentru rezolvarea coliziunilor.

**Exemplu:**
- `put(1, 1)`, `put(2, 2)`, `get(1)` → `1`, `get(3)` → `-1`
- `put(2, 1)`, `get(2)` → `1`, `remove(2)`, `get(2)` → `-1`

### 🌍 Paralele cu Viața Reală

**Analogia: Organizare dosare în arhivă cu coliziuni**

Ai o arhivă cu rafturi numerotate și vrei să pui dosare pe rafturi. Când două dosare ar trebui să fie pe același raft (coliziune), le pui pe același raft, unul după altul (chaining).

**Cum ai rezolva problema reală:**
1. Ai rafturi numerotate de la 0 la n-1
2. Când vrei să pui un dosar, calculezi raftul folosind funcția hash
3. Dacă raftul este gol, pui dosarul acolo
4. Dacă raftul are deja un dosar (coliziune), pui noul dosar după cel existent (listă înlănțuită)
5. Când cauți un dosar, verifici raftul și parcurgi lista de dosare de pe acel raft

**Exemplu concret:**
- Dosar cu cheia 1 → hash(1) = 1 → raft 1
- Dosar cu cheia 12 → hash(12) = 2 → raft 2
- Dosar cu cheia 23 → hash(23) = 3 → raft 3
- Dacă hash(1) = hash(11) = 1 (coliziune), ambele dosare sunt pe raft 1, unul după altul

### 💡 Hinturi pentru Cod

1. **Implementează Hash Map cu Chaining**:
   - `buckets[]`: array de liste înlănțuite (buckets)
   - `hash(key)`: funcție hash care returnează index bucket
   - `put(key, value)`: găsește bucket, caută cheia în listă, actualizează sau adaugă
   - `get(key)`: găsește bucket, caută cheia în listă, returnează valoarea
   - `remove(key)`: găsește bucket, șterge cheia din listă

**Complexitate:** O(1) amortizat timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Design HashSet (LeetCode 705)

### 📖 Descrierea Problemei
Implementează un hash set folosind chaining.

**Exemplu:**
- `add(1)`, `add(2)`, `contains(1)` → `true`, `contains(3)` → `false`
- `remove(2)`, `contains(2)` → `false`

### 🌍 Paralele cu Viața Reală

**Analogia: Organizare obiecte unice în arhivă**

Similar cu hash map, dar stochezi doar chei (fără valori), pentru a verifica dacă un obiect există.

**Cum ai rezolva problema reală:**
1. Similar cu hash map, dar fără valori
2. Când adaugi un obiect, verifici dacă există deja
3. Dacă nu există, îl adaugi în bucket-ul corespunzător

### 💡 Hinturi pentru Cod

1. **Similar cu Hash Map, dar fără valori**:
   - `buckets[]`: array de liste înlănțuite
   - `add(key)`: verifică dacă există, dacă nu, adaugă în bucket
   - `remove(key)`: șterge din bucket
   - `contains(key)`: verifică dacă există în bucket

**Complexitate:** O(1) amortizat timp, O(n) spațiu
