# Day 18 - Arrays: Sliding Window - Substring Caractere Unice

## 📚 Teorie

### Problema Substring cu Caractere Unice

Găsește lungimea celui mai lung substring care conține doar caractere unice (fără duplicate).

### Analogie din Viața Reală

Imaginează-ți că citești o **fraze și vrei să găsești cea mai lungă secțiune fără litere repetate**:
- Începi să citești de la început
- Când întâlnești o literă pe care ai văzut-o deja, începi o nouă secțiune
- Ții evidența literelor pe care le-ai văzut
- Rezultatul: găsești cea mai lungă secțiune cu caractere unice

### Algoritm

```java
public static int lungime_substring_unic(String str, int n) {
    int stanga = 0;
    int lungime_maxima = 0;
    int[] frecventa = {0};  // Presupunem ASCII
    
    for (int dreapta = 0; dreapta < n; dreapta++) {
        // Adaugă caracterul curent
        frecventa[str[dreapta]]++;
        
        // Dacă apare duplicat, contractează fereastra din stânga
        while (frecventa[str[dreapta]] > 1) {
            frecventa[str[stanga]]--;
            stanga++;
        }
        
        // Actualizează lungimea maximă
        int lungime_curenta = dreapta - stanga + 1;
        if (lungime_curenta > lungime_maxima) {
            lungime_maxima = lungime_curenta;
        }
    }
    
    return lungime_maxima;
}
```

### Cum Funcționează

1. **Expandare**: Extinde fereastra adăugând caractere noi
2. **Verificare duplicate**: Verifică dacă caracterul nou creează duplicate
3. **Contracție**: Dacă apare duplicat, contractează fereastra din stânga
4. **Actualizare**: Actualizează lungimea maximă la fiecare pas

### Exemplu Pas cu Pas

```
String: "abcabcbb"

dreapta=0: 'a' → fereastra="a", lungime=1
dreapta=1: 'b' → fereastra="ab", lungime=2
dreapta=2: 'c' → fereastra="abc", lungime=3
dreapta=3: 'a' (duplicat!) → contractează → fereastra="bca", lungime=3
dreapta=4: 'b' (duplicat!) → contractează → fereastra="cab", lungime=3
dreapta=5: 'c' (duplicat!) → contractează → fereastra="abc", lungime=3
dreapta=6: 'b' (duplicat!) → contractează → fereastra="cb", lungime=2
dreapta=7: 'b' (duplicat!) → contractează → fereastra="b", lungime=1

Lungime maximă = 3
```

### Complexitate

- **Timp**: O(n) - fiecare caracter este vizitat de maximum 2 ori
- **Spațiu**: O(min(n, m)) - unde m este dimensiunea alfabetului

### Exemple din Viața Reală

1. **Analiză text**: Găsește cea mai lungă secțiune fără cuvinte repetate
2. **Detectare pattern**: Identifică secțiuni unice într-un stream
3. **Optimizare cache**: Găsește cea mai lungă secvență de accesări unice
4. **Analiză DNA**: Găsește secvențe unice într-o secvență genetică

### Variante

#### Găsește substring-ul efectiv (nu doar lungimea)

```java
public static void substring_unic_maxim(String str, int n, String rezultat) {
    int stanga = 0, start_max = 0;
    int lungime_maxima = 0;
    int[] frecventa = {0};
    
    for (int dreapta = 0; dreapta < n; dreapta++) {
        frecventa[str[dreapta]]++;
        
        while (frecventa[str[dreapta]] > 1) {
            frecventa[str[stanga]]--;
            stanga++;
        }
        
        int lungime_curenta = dreapta - stanga + 1;
        if (lungime_curenta > lungime_maxima) {
            lungime_maxima = lungime_curenta;
            start_max = stanga;
        }
    }
    
    // Copiază substring-ul în rezultat
    for (int i = 0; i < lungime_maxima; i++) {
        rezultat[i] = str[start_max + i];
    }
    rezultat[lungime_maxima] = '\0';
}
```

#### Longest Substring with At Most K Distinct Characters

```java
public static int substring_k_distincte(String str, int n, int k) {
    int stanga = 0;
    int lungime_maxima = 0;
    int[] frecventa = {0};
    int caractere_distincte = 0;
    
    for (int dreapta = 0; dreapta < n; dreapta++) {
        if (frecventa[str[dreapta]] == 0) {
            caractere_distincte++;
        }
        frecventa[str[dreapta]]++;
        
        // Contractează dacă avem prea multe caractere distincte
        while (caractere_distincte > k) {
            frecventa[str[stanga]]--;
            if (frecventa[str[stanga]] == 0) {
                caractere_distincte--;
            }
            stanga++;
        }
        
        int lungime_curenta = dreapta - stanga + 1;
        if (lungime_curenta > lungime_maxima) {
            lungime_maxima = lungime_curenta;
        }
    }
    
    return lungime_maxima;
}
```

## 🎯 Concepte Cheie

1. **Hash map pentru frecvențe**: Ține evidența caracterelor din fereastră
2. **Expandare și contracție**: Extinde și contractează fereastra dinamic
3. **Two pointers**: Folosește stânga și dreapta pentru fereastră
4. **O(n) complexitate**: Fiecare caracter este procesat de maximum 2 ori

## 📝 Exemple Practice

```java
// Verifică dacă un substring are toate caracterele unice
public static int are_caractere_unice(String str, int stanga, int dreapta) {
    int[] frecventa = {0};
    
    for (int i = stanga; i <= dreapta; i++) {
        if (frecventa[str[i]] > 0) {
            return 0;  // Are duplicate
        }
        frecventa[str[i]]++;
    }
    
    return 1;  // Toate caracterele sunt unice
}
```

## 🔗 Legături

- Concepte anterioare: Sliding Window - Sumă Maximă Subarray (Day 17)
- Concepte următoare: Sliding Window - Lungime Fixă (Day 19)

## 💻 Probleme LeetCode

- [Longest Substring Without Repeating Characters](https://leetcode.com/problems/longest-substring-without-repeating-characters/)
- [Longest Substring with At Most K Distinct Characters](https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/)
- [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/)
