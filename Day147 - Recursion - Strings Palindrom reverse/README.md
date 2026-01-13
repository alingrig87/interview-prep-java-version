# Day 147 - Recursion: Strings Palindrom Reverse

## 📚 Teorie

### Recursiune pe Strings

Folosește recursiune pentru operații pe strings: palindrom, reverse, etc.

### Analogie din Viața Reală

Imaginează-ți că **verifici dacă un cuvânt este palindrom**:
- Compari primul și ultimul caracter
- Continui cu restul string-ului
- Rezultatul: verificare completă recursiv

### 1. Verifică Palindrom

```java
public static int este_palindrom_recursiv(char* str, int left, int right) {
    if (left >= right) {  // Base case
        return 1;  // Este palindrom
    }
    
    if (str[left] != str[right]) {  // Base case
        return 0;  // Nu este palindrom
    }
    
    return este_palindrom_recursiv(str, left + 1, right - 1);  // Recursive case
}

public static int este_palindrom(char* str) {
    int len = strlen(str);
    return este_palindrom_recursiv(str, 0, len - 1);
}
```

### 2. Reverse String

```java
public static void reverse_string_recursiv(char* str, int left, int right) {
    if (left >= right) {  // Base case
        return;
    }
    
    // Schimbă caracterele
    char temp = str[left];
    str[left] = str[right];
    str[right] = temp;
    
    reverse_string_recursiv(str, left + 1, right - 1);  // Recursive case
}

public static void reverse_string(char* str) {
    int len = strlen(str);
    reverse_string_recursiv(str, 0, len - 1);
}
```

### 3. Lungime String

```java
public static int lungime_string_recursiv(char* str) {
    if (str[0] == '\0') {  // Base case
        return 0;
    }
    
    return 1 + lungime_string_recursiv(str + 1);  // Recursive case
}
```

### 4. Căutare Caracter

```java
public static int cautare_caracter_recursiv(char* str, char target) {
    if (str[0] == '\0') {  // Base case
        return -1;  // Nu s-a găsit
    }
    
    if (str[0] == target) {  // Base case
        return 0;  // Găsit la poziția 0
    }
    
    int index = cautare_caracter_recursiv(str + 1, target);  // Recursive case
    return (index == -1) ? -1 : index + 1;
}
```

### 5. Numără Caractere

```java
public static int numara_caractere_recursiv(char* str, char target) {
    if (str[0] == '\0') {  // Base case
        return 0;
    }
    
    int count = (str[0] == target) ? 1 : 0;
    return count + numara_caractere_recursiv(str + 1, target);  // Recursive case
}
```

### 6. Substring

```java
public static int este_substring_recursiv(char* str, char* substr, int str_index, int substr_index) {
    if (substr[substr_index] == '\0') {  // Base case
        return 1;  // Substring găsit
    }
    
    if (str[str_index] == '\0') {  // Base case
        return 0;  // Nu s-a găsit
    }
    
    if (str[str_index] == substr[substr_index]) {
        return este_substring_recursiv(str, substr, str_index + 1, substr_index + 1);  // Recursive case
    }
    
    return 0;  // Nu se potrivește
}
```

### Complexitate

- **Palindrom**: O(n)
- **Reverse**: O(n)
- **Lungime**: O(n)
- **Căutare**: O(n)
- **Numără**: O(n)
- **Substring**: O(n * m)

### Exemple din Viața Reală

1. **Palindrom**: Verifică dacă este palindrom
2. **Reverse**: Inversează string-ul
3. **Căutare**: Găsește caractere
4. **Substring**: Verifică dacă este substring

## 🎯 Concepte Cheie

1. **Base case**: String gol sau un caracter
2. **Recursive case**: Procesează restul
3. **O(n)**: Eficient
4. **Two pointers**: Left și right

## 📝 Exemple Practice

```java
// Verifică dacă două string-uri sunt egale
public static int sunt_egale_recursiv(char* str1, char* str2) {
    if (str1[0] == '\0' && str2[0] == '\0') {  // Base case
        return 1;  // Ambele sunt goale
    }
    
    if (str1[0] != str2[0]) {  // Base case
        return 0;  // Nu sunt egale
    }
    
    return sunt_egale_recursiv(str1 + 1, str2 + 1);  // Recursive case
}
```

## 🔗 Legături

- Concepte anterioare: Recursion - Arrays Suma Căutare (Day 146)
- Concepte următoare: Recursion - Divide and Conquer (Day 148)

## 💻 Probleme LeetCode

- [Valid Palindrome](https://leetcode.com/problems/valid-palindrome/)
- [Reverse String](https://leetcode.com/problems/reverse-string/)
