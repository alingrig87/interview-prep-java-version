# Probleme LeetCode - Day 130: Heap - Probleme Complexe

## 🎯 Problema Recomandată: Design Twitter (LeetCode 355) - cu Heap

### 📖 Descrierea Problemei
Implementează un sistem simplu de Twitter cu post, follow, unfollow și getNewsFeed (folosind Heap pentru feed).

**Exemplu:**
- `postTweet(1, 5)` → user 1 postează tweet 5
- `getNewsFeed(1)` → `[5]` (feed-ul user-ului 1)
- `follow(1, 2)`, `postTweet(2, 6)`, `getNewsFeed(1)` → `[6, 5]` (tweet-urile urmăriților)

### 🌍 Paralele cu Viața Reală

**Analogia: Sistem de feed de știri cu prioritizare**

Ai un sistem unde utilizatorii pot posta mesaje, urmări alți utilizatori și vedea feed-ul cu mesajele recente de la ei și de la urmăriții lor.

**Cum ai rezolva problema reală:**
1. Folosești structuri de date multiple:
   - Map pentru tweet-uri (user → listă de tweet-uri cu timestamp)
   - Map pentru urmăritori (user → set de urmăriți)
   - Pentru getNewsFeed: colectează tweet-urile de la user și urmăriții săi
2. Folosești Max Heap pentru a sorta tweet-urile după timestamp (cele mai recente primele)
3. Returnează primele 10 tweet-uri

**Exemplu concret:**
- User 1 postează tweet 5 (timestamp 1)
- User 1 urmărește user 2
- User 2 postează tweet 6 (timestamp 2)
- Feed: colectează tweet-urile, sortează după timestamp (descrescător) → [6, 5]

### 💡 Hinturi pentru Cod

1. **Folosește Hash Maps și Max Heap**:
   - `tweets`: map user → listă de (tweetId, timestamp)
   - `followers`: map user → set de urmăriți
   - `postTweet`: adaugă tweet la lista user-ului
   - `getNewsFeed`: colectează tweet-uri, adaugă în Max Heap, returnează primele 10

**Complexitate:** O(n log n) timp pentru getNewsFeed (sortare), O(n) spațiu

---

## 🎯 Problema Suplimentară: Reorganize String (LeetCode 767)

### 📖 Descrierea Problemei
Reorganizează un string astfel încât două caractere identice să nu fie adiacente (folosind Max Heap).

**Exemplu:**
- Input: `s = "aab"`
- Output: `"aba"` (a și a nu sunt adiacente)

### 🌍 Paralele cu Viața Reală

**Analogia: Organizare persoane astfel încât două persoane identice să nu fie alături**

Ai un grup de persoane și vrei să le organizezi astfel încât două persoane de același tip să nu fie alături.

**Cum ai rezolva problema reală:**
1. Numără frecvențele caracterelor
2. Folosești Max Heap pentru a alege mereu caracterul cu frecvența cea mai mare (care nu este ultimul folosit)
3. Construiești string-ul alternând caracterele

### 💡 Hinturi pentru Cod

1. **Folosește Max Heap**:
   - Numără frecvențele
   - Max Heap păstrează (frecvență, caracter)
   - La fiecare pas, alege caracterul cu frecvența cea mai mare (diferit de ultimul)
   - Decrementează frecvența și adaugă-l înapoi în heap dacă frecvența > 0

**Complexitate:** O(n log k) timp, O(k) spațiu, unde k = număr caractere unice
