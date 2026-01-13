# Probleme LeetCode - Day 189: Probleme Mixte - Multiple Patterns

## 🎯 Problema Recomandată: LRU Cache (LeetCode 146)

### 📖 Descrierea Problemei
Implementează un LRU Cache (combină Hash Map și Doubly Linked List).

**Exemplu:**
- `LRUCache(2)`, `put(1,1)`, `put(2,2)`, `get(1)` → `1`, `put(3,3)`, `get(2)` → `-1`

### 🌍 Paralele cu Viața Reală

**Analogia: Gestionare cache cu eliminare cel mai puțin folosit**

Ai un cache limitat și vrei să ții doar elementele cele mai recent folosite (elimini cele mai vechi).

**Cum ai rezolva problema reală:**
1. Combină Hash Map (acces rapid) cu Doubly Linked List (ordine):
   - Hash Map: `key → node` pentru acces O(1)
   - Doubly Linked List: menține ordinea (head = cel mai recent, tail = cel mai vechi)
   - La `get`: mută nodul la head
   - La `put`: dacă cache-ul este plin, elimină tail, adaugă la head

**Exemplu concret:**
- Cache size = 2
- put(1,1): cache = {1:1}, list = [1]
- put(2,2): cache = {1:1, 2:2}, list = [2,1]
- get(1): mută 1 la head → list = [1,2]
- put(3,3): elimină 2 (cel mai vechi), adaugă 3 → cache = {1:1, 3:3}, list = [3,1]

### 💡 Hinturi pentru Cod

1. **Combină Hash Map și Doubly Linked List**:
   - Structură: `struct Node { key, val, prev, next }`
   - Hash Map: `map[key] = node`
   - Funcții helper: `addToHead(node)`, `removeNode(node)`, `moveToHead(node)`
   - `get(key)`: dacă există, mută la head, returnează val
   - `put(key, val)`: dacă există, actualizează și mută la head; altfel, adaugă nou (elimină tail dacă este plin)

**Complexitate:** O(1) timp pentru get și put, O(capacity) spațiu

---

## 🎯 Problema Suplimentară: Design Twitter (LeetCode 355)

### 📖 Descrierea Problemei
Implementează un sistem simplu de Twitter (combină Hash Map, Heap, List).

**Exemplu:**
- `postTweet(1, 5)`, `getNewsFeed(1)` → `[5]`

### 🌍 Paralele cu Viața Reală

**Analogia: Sistem de feed de știri**

Combină multiple structuri de date pentru un sistem complex.

**Cum ai rezolva problema reală:**
1. Hash Map pentru tweet-uri și urmăritori
2. Heap pentru sortarea tweet-urilor după timestamp
3. List pentru stocarea tweet-urilor

### 💡 Hinturi pentru Cod

1. **Combină Multiple Patterns**:
   - Hash Maps pentru date
   - Heap pentru sortare
   - List pentru stocare

**Complexitate:** O(n log n) timp pentru getNewsFeed, O(n) spațiu
