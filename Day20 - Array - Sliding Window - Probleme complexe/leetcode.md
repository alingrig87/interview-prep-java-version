# Probleme LeetCode - Day 20: Sliding Window - Probleme Complexe

## 🎯 Problema Recomandată: Sliding Window Maximum (LeetCode 239)

### 📖 Descrierea Problemei
Găsește maximul din fiecare fereastră glisantă de lungime k.

**Exemplu:**
- Input: `nums = [1,3,-1,-3,5,3,6,7]`, `k = 3`
- Output: `[3,3,5,5,6,7]` (maximele pentru fiecare fereastră de 3 elemente)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire temperatura maximă pentru fiecare perioadă de k zile**

Ai înregistrări zilnice de temperatură și vrei să găsești temperatura maximă pentru fiecare perioadă de k zile consecutive.

**Cum ai rezolva problema reală:**
1. Ai temperaturi zilnice: [1, 3, -1, -3, 5, 3, 6, 7]
2. Pentru fiecare perioadă de 3 zile:
   - Zilele 1-3: [1, 3, -1] → maxim = 3
   - Zilele 2-4: [3, -1, -3] → maxim = 3
   - Zilele 3-5: [-1, -3, 5] → maxim = 5
   - Continuă pentru toate ferestrele
3. Rezultat: [3, 3, 5, 5, 6, 7]

**Exemplu concret:**
- Temperaturi: [1, 3, -1, -3, 5, 3, 6, 7], k = 3
- Fereastra 1: max(1,3,-1) = 3
- Fereastra 2: max(3,-1,-3) = 3
- Fereastra 3: max(-1,-3,5) = 5

### 💡 Hinturi pentru Cod

1. **Metoda 1 - Brute Force** (pentru început):
   - Pentru fiecare fereastră, găsește maximul prin parcurgere
   - Complexitate: O(n*k)
2. **Metoda 2 - Deque** (mai eficient, vei învăța mai târziu):
   - Folosește o coadă dublă pentru a menține elementele în ordine descrescătoare
   - Complexitate: O(n)

**Complexitate:** O(n*k) timp cu brute force, O(n) cu deque

---

## 🎯 Problema Suplimentară: Longest Repeating Character Replacement (LeetCode 424)

### 📖 Descrierea Problemei
Găsește lungimea celui mai lung substring unde poți înlocui cel mult k caractere pentru a obține un substring cu același caracter.

**Exemplu:**
- Input: `s = "ABAB"`, `k = 2`
- Output: `4` (poți înlocui toate A-urile sau B-urile)

### 🌍 Paralele cu Viața Reală

**Analogia: Corectare secvență de cărți cu erori limitate**

Ai o secvență de cărți și ai voie să corectezi (înlocuiești) cel mult k cărți. Vrei să găsești cea mai lungă secvență care poate deveni uniformă (toate cărțile identice) după corecții.

**Cum ai rezolva problema reală:**
1. Ai cărțile: [A, B, A, B] și poți corecta maxim 2 cărți
2. Pentru fiecare fereastră, calculezi câte corecții sunt necesare
3. Dacă numărul de corecții <= k, fereastra este validă
4. Găsești cea mai lungă fereastră validă

### 💡 Hinturi pentru Cod

1. **Folosește Sliding Window**:
   - `left = 0`, `right = 0`
   - Menține frecvența caracterelor în fereastră
   - `maxFreq` = frecvența celui mai frecvent caracter
   - Dacă `(right - left + 1) - maxFreq > k`, strânge fereastra (`left++`)
   - Actualizează lungimea maximă

**Complexitate:** O(n) timp, O(1) spațiu
