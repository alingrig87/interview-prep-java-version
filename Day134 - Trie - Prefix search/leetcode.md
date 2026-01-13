# Probleme LeetCode - Day 134: Trie - Prefix Search

## 🎯 Problema Recomandată: Longest Common Prefix (LeetCode 14) - cu Trie

### 📖 Descrierea Problemei
Găsește cel mai lung prefix comun al tuturor cuvintelor dintr-un array (folosind Trie).

**Exemplu:**
- Input: `strs = ["flower","flow","flight"]`
- Output: `"fl"` (cel mai lung prefix comun)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire prefix comun într-un dicționar**

Ai o listă de cuvinte și vrei să găsești partea comună de la început (prefixul comun).

**Cum ai rezolva problema reală:**
1. Ai cuvinte: ["flower", "flow", "flight"]
2. Construiești Trie cu toate cuvintele
3. Parcurgi Trie-ul de la rădăcină:
   - Cât timp nodul curent are exact un copil (nu are ramificări), continui
   - Când găsești un nod cu mai mulți copii sau sfârșit de cuvânt, te oprești
4. Prefixul comun = calea de la rădăcină până la nodul unde te-ai oprit

**Exemplu concret:**
- Trie: root → f → l → (o, i) → oprești aici
- Prefix comun: "fl"

### 💡 Hinturi pentru Cod

1. **Folosește Trie**:
   - Construiește Trie cu toate cuvintele
   - Parcurge Trie-ul: cât timp nodul are exact un copil, continuă
   - Returnează prefixul găsit

**Complexitate:** O(n*m) timp, O(n*m) spațiu, unde n = număr cuvinte, m = lungime medie

---

## 🎯 Problema Suplimentară: Replace Words (LeetCode 648)

### 📖 Descrierea Problemei
Înlocuiește cuvintele dintr-o propoziție cu rădăcinile lor (dacă există în dicționar).

**Exemplu:**
- Input: `dictionary = ["cat","bat","rat"]`, `sentence = "the cattle was rattled by the battery"`
- Output: `"the cat was rat by the bat"` (cuvintele sunt înlocuite cu rădăcinile)

### 🌍 Paralele cu Viața Reală

**Analogia: Abreviere cuvinte cu rădăcini**

Ai un dicționar de rădăcini și vrei să înlocuiești cuvintele dintr-o propoziție cu rădăcinile lor (dacă există).

**Cum ai rezolva problema reală:**
1. Construiești Trie cu rădăcinile
2. Pentru fiecare cuvânt din propoziție, cauți cea mai scurtă rădăcină în Trie
3. Dacă găsești rădăcină, o folosești; altfel, păstrezi cuvântul original

### 💡 Hinturi pentru Cod

1. **Folosește Trie**:
   - Construiește Trie cu rădăcinile
   - Pentru fiecare cuvânt, caută cea mai scurtă rădăcină (primul `isEnd=true` găsit)
   - Înlocuiește cuvântul cu rădăcina găsită

**Complexitate:** O(n*m) timp, O(n*m) spațiu
