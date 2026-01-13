# Probleme LeetCode - Day 198: Challenge - Problema Complexă 3

## 🎯 Problema Recomandată: Design Twitter (LeetCode 355)

### 📖 Descrierea Problemei
Implementează un sistem simplu de Twitter (combină Hash Map, Heap, și List).

**Exemplu:**
- `postTweet(1, 5)`, `getNewsFeed(1)` → `[5]`
- `follow(1, 2)`, `postTweet(2, 6)`, `getNewsFeed(1)` → `[6, 5]`

### 🌍 Paralele cu Viața Reală

**Analogia: Sistem de feed de știri**

Implementează un sistem complet care combină multiple structuri de date pentru funcționalități complexe.

**Cum ai rezolva problema reală:**
1. Combină Hash Map (stocare rapidă), Heap (sortare), și List (stocare ordonată):
   - `tweets`: Hash Map `user → listă de (tweetId, timestamp)` pentru tweet-urile fiecărui user
   - `followers`: Hash Map `user → set de urmăriți` pentru urmăritori
   - `postTweet`: adaugă tweet la lista user-ului
   - `getNewsFeed`: colectează tweet-uri de la user și urmăriții săi, sortează după timestamp (descrescător), returnează primele 10

**Exemplu concret:**
- User 1 postează tweet 5 (timestamp 1)
- User 1 urmărește user 2
- User 2 postează tweet 6 (timestamp 2)
- Feed: colectează tweet-uri, sortează după timestamp → [6, 5]

### 💡 Hinturi pentru Cod

1. **Combină Hash Map, Heap, și List**:
   - `tweets`: map `user → list<(tweetId, timestamp)>`
   - `followers`: map `user → set<followee>`
   - `postTweet`: adaugă tweet la lista user-ului
   - `getNewsFeed`: colectează tweet-uri, adaugă în Max Heap, returnează primele 10

**Complexitate:** O(n log n) timp pentru getNewsFeed, O(n) spațiu

---

## 🎯 Problema Suplimentară: LRU Cache (LeetCode 146)

### 📖 Descrierea Problemei
Implementează un LRU Cache (combină Hash Map și Doubly Linked List).

**Exemplu:**
- `LRUCache(2)`, `put(1,1)`, `put(2,2)`, `get(1)` → `1`, `put(3,3)`, `get(2)` → `-1`

### 🌍 Paralele cu Viața Reală

**Analogia: Gestionare cache cu eliminare cel mai puțin folosit**

Combină Hash Map (acces rapid) cu Doubly Linked List (ordine).

**Cum ai rezolva problema reală:**
1. Hash Map: `key → node` pentru acces O(1)
2. Doubly Linked List: menține ordinea (head = cel mai recent, tail = cel mai vechi)

### 💡 Hinturi pentru Cod

1. **Combină Hash Map și Doubly Linked List**:
   - Structură: `struct Node { key, val, prev, next }`
   - Hash Map: `map[key] = node`
   - Funcții helper: `addToHead(node)`, `removeNode(node)`, `moveToHead(node)`

**Complexitate:** O(1) timp pentru get și put, O(capacity) spațiu
