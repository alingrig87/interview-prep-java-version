# Probleme LeetCode - Day 60: Recapitulare Stack și Queue

## 🎯 Problema Recomandată: Design Twitter (LeetCode 355) - varianta simplificată

### 📖 Descrierea Problemei
Implementează un sistem simplu de Twitter cu post, follow, unfollow și getNewsFeed.

**Exemplu:**
- `postTweet(1, 5)` → user 1 postează tweet 5
- `getNewsFeed(1)` → `[5]` (feed-ul user-ului 1)
- `follow(1, 2)`, `postTweet(2, 6)`, `getNewsFeed(1)` → `[6, 5]` (tweet-urile urmăriților)

### 🌍 Paralele cu Viața Reală

**Analogia: Sistem de feed de știri**

Ai un sistem unde utilizatorii pot posta mesaje, urmări alți utilizatori și vedea feed-ul cu mesajele recente de la ei și de la urmăriții lor.

**Cum ai rezolva problema reală:**
1. Folosești structuri de date multiple:
   - Map pentru tweet-uri (user → listă de tweet-uri)
   - Map pentru urmăritori (user → set de urmăriți)
   - Pentru getNewsFeed: colectează tweet-urile de la user și urmăriții săi, sortează după timp, returnează primele 10

### 💡 Hinturi pentru Cod

1. **Folosește Hash Maps și Lists**:
   - `tweets`: map user → listă de (tweetId, timestamp)
   - `followers`: map user → set de urmăriți
   - `postTweet`: adaugă tweet la lista user-ului
   - `getNewsFeed`: colectează tweet-uri, sortează, returnează primele 10

**Complexitate:** O(n log n) timp pentru getNewsFeed (sortare), O(n) spațiu

---

## 🎯 Problema Suplimentară: Design Snake Game (LeetCode 353) - varianta simplificată

### 📖 Descrierea Problemei
Implementează un joc simplu de șarpe folosind queue pentru corpul șarpelui.

**Exemplu:**
- `SnakeGame(3, 2, [[1,2],[0,1]])` → board 3x2, șarpe la (0,0), mâncare la (1,2) și (0,1)
- `move("R")` → șarpe se mișcă la dreapta
- `move("D")` → șarpe se mișcă în jos

### 🌍 Paralele cu Viața Reală

**Analogia: Joc șarpe clasic**

Ai jocul clasic de șarpe unde șarpele se mișcă pe un board, mănâncă mâncare și crește.

**Cum ai rezolva problema reală:**
1. Folosești queue pentru a reprezenta corpul șarpelui:
   - Capul este ultimul element din queue
   - Coada este primul element din queue
   - Când șarpele se mișcă, adaugi noua poziție la cap și elimini coada (dacă nu mănâncă)

### 💡 Hinturi pentru Cod

1. **Folosește Queue pentru corp**:
   - `snake`: queue cu pozițiile corpului șarpelui
   - `move(direction)`: calculează noua poziție, verifică coliziuni, actualizează queue

**Complexitate:** O(1) timp pentru move, O(n) spațiu
