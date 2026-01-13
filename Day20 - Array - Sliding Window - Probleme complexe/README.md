# Day 20 - Arrays: Sliding Window - Probleme Complexe

## 📚 Teorie

### Probleme Complexe cu Sliding Window

Acum că ai învățat conceptele de bază, putem aplica sliding window la probleme mai complexe care combină multiple concepte și necesită optimizări avansate.

### Strategii pentru Probleme Complexe

#### 1. Minimum Window Substring

Găsește cel mai scurt substring care conține toate caracterele dintr-un pattern.

```java
char* minimum_window_substring(String s, int n, String t, int m) {
    if (n < m) return "";
    
    int[] frecventa_pattern = {0};
    int[] frecventa_window = {0};
    int caractere_necesare = 0;
    
    // Inițializează frecvențele pattern-ului
    for (int i = 0; i < m; i++) {
        if (frecventa_pattern[t[i]] == 0) {
            caractere_necesare++;
        }
        frecventa_pattern[t[i]]++;
    }
    
    int stanga = 0, caractere_gasite = 0;
    int start_min = 0, lungime_minima = n + 1;
    
    for (int dreapta = 0; dreapta < n; dreapta++) {
        char c = s[dreapta];
        frecventa_window[c]++;
        
        // Verifică dacă am atins frecvența necesară pentru acest caracter
        if (frecventa_pattern[c] > 0 && 
            frecventa_window[c] == frecventa_pattern[c]) {
            caractere_gasite++;
        }
        
        // Contractează fereastra din stânga
        while (caractere_gasite == caractere_necesare) {
            int lungime_curenta = dreapta - stanga + 1;
            if (lungime_curenta < lungime_minima) {
                lungime_minima = lungime_curenta;
                start_min = stanga;
            }
            
            char left_char = s[stanga];
            frecventa_window[left_char]--;
            
            if (frecventa_pattern[left_char] > 0 && 
                frecventa_window[left_char] < frecventa_pattern[left_char]) {
                caractere_gasite--;
            }
            
            stanga++;
        }
    }
    
    if (lungime_minima > n) return "";
    
    // Creează substring-ul rezultat
    char* rezultat = (char*)new Node() * sizeof(char));
    for (int i = 0; i < lungime_minima; i++) {
        rezultat[i] = s[start_min + i];
    }
    rezultat[lungime_minima] = '\0';
    
    return rezultat;
}
```

**Analogie**: Imaginează-ți că cauți cea mai scurtă secțiune dintr-un text care conține toate literele necesare pentru a forma un cuvânt.

#### 2. Sliding Window Maximum

Găsește maximul pentru fiecare fereastră de dimensiune k.

```java
public static void sliding_window_maximum(int[] arr, int n, int k, int[] rezultat) {
    // Folosește deque pentru a menține elementele în ordine descrescătoare
    int deque[n];
    int front = 0, back = -1;
    
    // Procesează primele k elemente
    for (int i = 0; i < k; i++) {
        // Elimină elementele mai mici din deque
        while (back >= front && arr[deque[back]] <= arr[i]) {
            back--;
        }
        deque[++back] = i;
    }
    
    rezultat[0] = arr[deque[front]];
    
    // Procesează restul elementelor
    for (int i = k; i < n; i++) {
        // Elimină elementele care ies din fereastră
        while (back >= front && deque[front] <= i - k) {
            front++;
        }
        
        // Elimină elementele mai mici
        while (back >= front && arr[deque[back]] <= arr[i]) {
            back--;
        }
        
        deque[++back] = i;
        rezultat[i - k + 1] = arr[deque[front]];
    }
}
```

**Analogie**: Imaginează-ți că ai o fereastră care se mișcă și vrei să vezi întotdeauna cel mai mare număr din fereastră.

#### 3. Longest Substring with At Most K Distinct Characters

Găsește cel mai lung substring cu maximum k caractere distincte.

```java
public static int longest_substring_k_distinct(String s, int n, int k) {
    if (k == 0 || n == 0) return 0;
    
    int stanga = 0;
    int lungime_maxima = 0;
    int[] frecventa = {0};
    int caractere_distincte = 0;
    
    for (int dreapta = 0; dreapta < n; dreapta++) {
        // Adaugă caracterul curent
        if (frecventa[s[dreapta]] == 0) {
            caractere_distincte++;
        }
        frecventa[s[dreapta]]++;
        
        // Contractează dacă avem prea multe caractere distincte
        while (caractere_distincte > k) {
            frecventa[s[stanga]]--;
            if (frecventa[s[stanga]] == 0) {
                caractere_distincte--;
            }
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

### Exemple din Viața Reală

1. **Minimum window**: Găsește cea mai scurtă secțiune care conține toate cuvintele cheie
2. **Sliding maximum**: Monitorizează temperatura maximă pe ultimele k zile
3. **K distinct characters**: Găsește cea mai lungă secțiune cu maximum k tipuri diferite de produse

### Strategii Generale

#### 1. Folosește Hash Map pentru Frecvențe

- Menține frecvențele elementelor din fereastră
- Actualizează eficient când fereastra se mișcă

#### 2. Menține Invariant-ul

- Ce proprietate trebuie să fie adevărată la fiecare pas?
- Asigură-te că fereastra respectă întotdeauna condițiile

#### 3. Optimizează Contracția

- Contractează doar când este necesar
- Evită contracții inutile care cresc complexitatea

#### 4. Folosește Deque pentru Maxim/Minim

- Când ai nevoie de maxim/minim în fereastră
- Deque menține elementele în ordine

## 🎯 Concepte Cheie

1. **Hash maps**: Pentru tracking frecvențe și caractere distincte
2. **Deque**: Pentru optimizarea găsirii maximului/minimului
3. **Invariant maintenance**: Menține condițiile la fiecare pas
4. **Complex optimizations**: Combină multiple tehnici pentru eficiență maximă

## 📝 Exemple Practice

```java
// Găsește toate anagramele unui pattern într-un string
public static void gaseste_anagrame(String s, int n, String p, int m, int[] rezultat, int* count) {
    if (n < m) {
        *count = 0;
        return;
    }
    
    int[] frecventa_pattern = {0};
    int[] frecventa_window = {0};
    
    // Inițializează pattern-ul
    for (int i = 0; i < m; i++) {
        frecventa_pattern[p[i]]++;
    }
    
    // Primele m caractere
    for (int i = 0; i < m; i++) {
        frecventa_window[s[i]]++;
    }
    
    *count = 0;
    
    // Verifică prima fereastră
    int este_anagrama = 1;
    for (int i = 0; i < 256; i++) {
        if (frecventa_pattern[i] != frecventa_window[i]) {
            este_anagrama = 0;
            break;
        }
    }
    if (este_anagrama) {
        rezultat[(*count)++] = 0;
    }
    
    // Alunecă fereastra
    for (int i = m; i < n; i++) {
        frecventa_window[s[i - m]]--;
        frecventa_window[s[i]]++;
        
        este_anagrama = 1;
        for (int j = 0; j < 256; j++) {
            if (frecventa_pattern[j] != frecventa_window[j]) {
                este_anagrama = 0;
                break;
            }
        }
        if (este_anagrama) {
            rezultat[(*count)++] = i - m + 1;
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Sliding Window - Lungime Fixă (Day 19)
- Concepte următoare: Prefix Sum - Concept și Aplicații (Day 21)

## 💻 Probleme LeetCode

- [Minimum Window Substring](https://leetcode.com/problems/minimum-window-substring/)
- [Sliding Window Maximum](https://leetcode.com/problems/sliding-window-maximum/)
- [Longest Substring with At Most K Distinct Characters](https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/)
