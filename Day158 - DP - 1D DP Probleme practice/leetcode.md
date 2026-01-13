# Probleme LeetCode - Day 158: DP - 1D DP Probleme Practice

## 🎯 Problema Recomandată: Decode Ways (LeetCode 91)

### 📖 Descrierea Problemei
Numără numărul de moduri de a decodifica un string de cifre (A=1, B=2, ..., Z=26).

**Exemplu:**
- Input: `s = "226"`
- Output: `3` (3 moduri: "BZ" (2,26), "VF" (22,6), "BBF" (2,2,6))

### 🌍 Paralele cu Viața Reală

**Analogia: Numărare moduri de a decodifica un mesaj**

Ai un mesaj codat cu cifre și vrei să numeri câte moduri există de a-l decodifica (fiecare cifră sau pereche de cifre reprezintă o literă).

**Cum ai rezolva problema reală:**
1. Pentru fiecare poziție, ai două opțiuni:
   - Decodezi o singură cifră (dacă este între 1-9)
   - Decodezi două cifre (dacă este între 10-26)
2. `dp[i]` = numărul de moduri de a decodifica primele i caractere
3. `dp[i] = dp[i-1]` (dacă s[i] este valid) + `dp[i-2]` (dacă s[i-1..i] este valid)

**Exemplu concret:**
- String: "226"
- dp[0] = 1 (1 mod: string gol)
- dp[1] = 1 (1 mod: "2" → B)
- dp[2] = dp[1] + dp[0] = 1 + 1 = 2 ("2,2" sau "22")
- dp[3] = dp[2] + dp[1] = 2 + 1 = 3 ("2,2,6", "22,6", "2,26")

### 💡 Hinturi pentru Cod

1. **Folosește 1D DP**:
   - `dp[0] = 1` (1 mod pentru string gol)
   - Pentru `i` de la 1 la n:
     - Dacă `s[i-1] != '0'`: `dp[i] += dp[i-1]` (decodifică o cifră)
     - Dacă `i >= 2` și `s[i-2..i-1]` este între "10" și "26": `dp[i] += dp[i-2]` (decodifică două cifre)
   - Returnează `dp[n]`

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Word Break (LeetCode 139)

### 📖 Descrierea Problemei
Verifică dacă un string poate fi împărțit în cuvinte dintr-un dicționar.

**Exemplu:**
- Input: `s = "leetcode"`, `wordDict = ["leet","code"]`
- Output: `true` ("leetcode" = "leet" + "code")

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă un text poate fi împărțit în cuvinte valide**

Ai un text fără spații și un dicționar. Vrei să verifici dacă textul poate fi împărțit în cuvinte din dicționar.

**Cum ai rezolva problema reală:**
1. `dp[i]` = true dacă primele i caractere pot fi împărțite în cuvinte
2. Pentru fiecare poziție, verifici toate cuvintele din dicționar:
   - Dacă string-ul se termină cu un cuvânt valid, `dp[i] = dp[i-len(word)]`

### 💡 Hinturi pentru Cod

1. **Folosește 1D DP**:
   - `dp[0] = true` (string gol este valid)
   - Pentru `i` de la 1 la n:
     - Pentru fiecare `word` în wordDict:
       - Dacă `s[i-len(word)..i] == word` și `dp[i-len(word)] == true`: `dp[i] = true`
   - Returnează `dp[n]`

**Complexitate:** O(n * m * k) timp, O(n) spațiu, unde m = număr cuvinte, k = lungime medie cuvânt
