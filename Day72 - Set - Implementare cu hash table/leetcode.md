# Probleme LeetCode - Day 72: Set - Implementare cu Hash Table

## 🎯 Problema Recomandată: Design HashSet (LeetCode 705)

### 📖 Descrierea Problemei
Implementează un hash set folosind hash table.

**Exemplu:**
- `add(1)`, `add(2)`, `contains(1)` → `true`, `contains(3)` → `false`
- `remove(2)`, `contains(2)` → `false`

### 🌍 Paralele cu Viața Reală

**Analogia: Organizare obiecte unice în arhivă**

Ai o arhivă și vrei să păstrezi doar obiecte unice (fără duplicate). Folosești un hash set pentru a verifica rapid dacă un obiect există deja.

**Cum ai rezolva problema reală:**
1. Ai o arhivă cu rafturi numerotate (buckets)
2. Când vrei să adaugi un obiect, calculezi raftul folosind funcția hash
3. Verifici dacă obiectul există deja pe raft (folosind chaining sau open addressing)
4. Dacă nu există, îl adaugi
5. Dacă există, nu îl adaugi (set păstrează doar elemente unice)

**Exemplu concret:**
- Adaugă 1: hash(1) = 1 → raft 1 (gol) → adaugă
- Adaugă 2: hash(2) = 2 → raft 2 (gol) → adaugă
- Contains(1): hash(1) = 1 → raft 1 → găsit → true
- Contains(3): hash(3) = 3 → raft 3 (gol) → false

### 💡 Hinturi pentru Cod

1. **Implementează Hash Set cu Hash Table**:
   - `buckets[]`: array de liste înlănțuite (sau array pentru open addressing)
   - `hash(key)`: funcție hash
   - `add(key)`: găsește bucket, verifică dacă există, dacă nu, adaugă
   - `remove(key)`: găsește bucket, șterge cheia
   - `contains(key)`: găsește bucket, verifică dacă există

**Complexitate:** O(1) amortizat timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Intersection of Two Arrays (LeetCode 349)

### 📖 Descrierea Problemei
Găsește intersecția a două array-uri (elementele comune).

**Exemplu:**
- Input: `nums1 = [1,2,2,1]`, `nums2 = [2,2]`
- Output: `[2]` (elementul comun este 2)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire studenți comuni în două clase**

Ai două clase și vrei să găsești studenții care sunt în ambele clase.

**Cum ai rezolva problema reală:**
1. Folosești un set pentru prima clasă
2. Parcurgi a doua clasă și verifici dacă fiecare student este în set
3. Dacă da, adaugi studentul la rezultat (și în set-ul de rezultate pentru a evita duplicatele)

### 💡 Hinturi pentru Cod

1. **Folosește două Set-uri**:
   - `set1`: set cu elementele din primul array
   - `result`: set pentru elementele comune
   - Pentru fiecare element din al doilea array, dacă este în `set1`, adaugă-l în `result`
   - Returnează elementele din `result`

**Complexitate:** O(n+m) timp, O(min(n,m)) spațiu
