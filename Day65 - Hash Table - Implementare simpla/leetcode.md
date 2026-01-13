# Probleme LeetCode - Day 65: Hash Table - Implementare Simplă

## 🎯 Problema Recomandată: Isomorphic Strings (LeetCode 205)

### 📖 Descrierea Problemei
Verifică dacă două string-uri sunt izomorfe (fiecare caracter din primul string mapează la exact un caracter din al doilea).

**Exemplu:**
- Input: `s = "egg"`, `t = "add"`
- Output: `true` (e→a, g→d)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă două limbi au aceeași structură de mapare**

Ai două limbi și vrei să verifici dacă fiecare literă dintr-una mapează la exact o literă din cealaltă, păstrând ordinea.

**Cum ai rezolva problema reală:**
1. Ai două cuvinte: "egg" și "add"
2. Folosești două hash map-uri pentru a verifica maparea în ambele direcții:
   - Map 1: e→a, g→d (verifică dacă e mapează corect la a)
   - Map 2: a→e, d→g (verifică dacă a mapează corect la e)
3. Dacă ambele mapări sunt consistente, string-urile sunt izomorfe

**Exemplu concret:**
- "egg" → "add": e→a, g→d, g→d (consistent)
- "foo" → "bar": f→b, o→a, o→r (o mapează la a și r → nu este izomorf)

### 💡 Hinturi pentru Cod

1. **Folosește două Hash Map-uri**:
   - `map1`: mapare s[i] → t[i]
   - `map2`: mapare t[i] → s[i]
   - Pentru fiecare caracter, verifică dacă maparea este consistentă în ambele direcții

**Complexitate:** O(n) timp, O(1) spațiu (pentru alfabet fix)

---

## 🎯 Problema Suplimentară: Word Pattern (LeetCode 290)

### 📖 Descrierea Problemei
Verifică dacă un string urmează un pattern dat.

**Exemplu:**
- Input: `pattern = "abba"`, `s = "dog cat cat dog"`
- Output: `true` (a→dog, b→cat)

### 🌍 Paralele cu Viața Reală

**Analogia: Verificare dacă o secvență de evenimente urmează un pattern**

Ai un pattern (de exemplu, "abba") și o secvență de evenimente și vrei să verifici dacă evenimentele urmează pattern-ul.

**Cum ai rezolva problema reală:**
1. Similar cu Isomorphic Strings, dar mapezi pattern-ul la cuvinte
2. Folosești hash map pentru a verifica consistența mapării

### 💡 Hinturi pentru Cod

1. **Folosește Hash Map**:
   - Mapează fiecare caracter din pattern la un cuvânt
   - Verifică dacă maparea este consistentă pentru toate aparițiile

**Complexitate:** O(n) timp, O(n) spațiu
