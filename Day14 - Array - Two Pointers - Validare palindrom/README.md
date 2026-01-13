# Day 14 - Arrays: Two Pointers - Validare Palindrom

## 📚 Teorie

### Ce este un Palindrom?

Un **palindrom** este un șir de caractere sau numere care se citește la fel de la stânga la dreapta și de la dreapta la stânga.

### Analogie din Viața Reală

Imaginează-ți că verifici dacă un **cuvânt este palindrom**:
- Două persoane citesc cuvântul simultan
- Una începe de la început, alta de la sfârșit
- Compară caracterele pe măsură ce se întâlnesc
- Dacă toate caracterele se potrivesc, este palindrom
- Rezultatul: verificare rapidă și eficientă

### Algoritm pentru Array de Numere

```java
public static int este_palindrom(int[] arr, int n) {
    int stanga = 0;
    int dreapta = n - 1;
    
    while (stanga < dreapta) {
        if (arr[stanga] != arr[dreapta]) {
            return 0;  // Nu este palindrom
        }
        stanga++;
        dreapta--;
    }
    
    return 1;  // Este palindrom
}
```

### Algoritm pentru String

```java
public static int este_palindrom_string(String str, int n) {
    int stanga = 0;
    int dreapta = n - 1;
    
    while (stanga < dreapta) {
        // Ignoră caractere non-alfanumerice
        while (stanga < dreapta && !isalnum(str[stanga])) {
            stanga++;
        }
        while (stanga < dreapta && !isalnum(str[dreapta])) {
            dreapta--;
        }
        
        // Compară caracterele (case-insensitive)
        if (tolower(str[stanga]) != tolower(str[dreapta])) {
            return 0;
        }
        
        stanga++;
        dreapta--;
    }
    
    return 1;
}
```

### Cum Funcționează

1. **Doi pointeri**: Unul la început, altul la sfârșit
2. **Comparare**: Compară elementele la pozițiile pointerilor
3. **Mișcare**: Mută pointerii către centru
4. **Verificare**: Dacă toate perechile se potrivesc → palindrom

### Exemple de Palindroame

```
Numere: [1, 2, 3, 2, 1] ✅
        [1, 2, 2, 1] ✅
        [1, 2, 3, 4] ❌

Cuvinte: "radar" ✅
         "level" ✅
         "hello" ❌

Fraze: "A man a plan a canal Panama" ✅
       "race a car" ❌
```

### Complexitate

- **Timp**: O(n) - parcurgem jumătate din array
- **Spațiu**: O(1) - doar doi pointeri

### Exemple din Viața Reală

1. **Verificare număr palindrom**: 121, 1331, 12321
2. **Verificare cuvânt**: "radar", "level", "madam"
3. **Verificare frază**: "A man a plan a canal Panama"
4. **Verificare listă**: [1, 2, 3, 2, 1] este palindrom

### Variante

#### Găsește cel mai lung palindrom

```java
public static int lungime_palindrom_maxim(int[] arr, int n) {
    int max_lungime = 1;
    
    // Verifică palindroame de lungime impară
    for (int centru = 0; centru < n; centru++) {
        int stanga = centru, dreapta = centru;
        
        while (stanga >= 0 && dreapta < n && 
               arr[stanga] == arr[dreapta]) {
            int lungime = dreapta - stanga + 1;
            if (lungime > max_lungime) {
                max_lungime = lungime;
            }
            stanga--;
            dreapta++;
        }
    }
    
    // Verifică palindroame de lungime pară
    for (int centru = 0; centru < n - 1; centru++) {
        int stanga = centru, dreapta = centru + 1;
        
        while (stanga >= 0 && dreapta < n && 
               arr[stanga] == arr[dreapta]) {
            int lungime = dreapta - stanga + 1;
            if (lungime > max_lungime) {
                max_lungime = lungime;
            }
            stanga--;
            dreapta++;
        }
    }
    
    return max_lungime;
}
```

#### Verifică dacă poate deveni palindrom (după ștergere)

```java
public static int poate_fi_palindrom(String str, int n) {
    int stanga = 0, dreapta = n - 1;
    int erori = 0;
    
    while (stanga < dreapta) {
        if (str[stanga] != str[dreapta]) {
            erori++;
            if (erori > 1) return 0;
            
            // Încearcă să sari peste caracterul din stânga
            if (str[stanga + 1] == str[dreapta]) {
                stanga++;
            }
            // Sau peste caracterul din dreapta
            else if (str[stanga] == str[dreapta - 1]) {
                dreapta--;
            } else {
                return 0;
            }
        } else {
            stanga++;
            dreapta--;
        }
    }
    
    return 1;
}
```

## 🎯 Concepte Cheie

1. **Doi pointeri opuși**: Unul de la început, altul de la sfârșit
2. **Comparare simetrică**: Compară elemente la distanțe egale de centru
3. **O(n/2) iterații**: Parcurgem doar jumătate din array
4. **Case-insensitive**: Pentru string-uri, ignoră diferențele de majuscule/minuscule

## 📝 Exemple Practice

```java
// Verifică dacă un număr este palindrom
public static int numar_palindrom(int numar) {
    if (numar < 0) return 0;
    
    int original = numar;
    int invers = 0;
    
    while (numar > 0) {
        invers = invers * 10 + numar % 10;
        numar /= 10;
    }
    
    return original == invers;
}
```

## 🔗 Legături

- Concepte anterioare: Two Pointers - Eliminare Duplicate (Day 13)
- Concepte următoare: Two Pointers - Probleme Complexe (Day 15)

## 💻 Probleme LeetCode

- [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/)
- [Palindrome Number](https://leetcode.com/problems/palindrome-number/)
- [Longest Palindromic Substring](https://leetcode.com/problems/longest-palindromic-substring/)
