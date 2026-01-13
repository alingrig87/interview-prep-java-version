# Day 165 - DP: 2D DP Probleme Complexe

## 📚 Teorie

### Probleme Complexe cu 2D DP

Acum că ai învățat toate pattern-urile fundamentale, putem rezolva probleme complexe.

### Analogie din Viața Reală

Imaginează-ți că ești un **expert** care rezolvă probleme complexe:
- Combină multiple pattern-uri
- Optimizează soluțiile
- Gestionează cazuri speciale
- Rezultatul: soluții elegante

### 1. Interleaving String

Verifică dacă s3 este format din intercalarea lui s1 și s2.

```java
public static int is_interleave(char* s1, char* s2, char* s3) {
    int m = strlen(s1);
    int n = strlen(s2);
    int len = strlen(s3);
    
    if (m + n != len) {
        return 0;
    }
    
    int** dp = (int**)new Node() * sizeof(int*));
    for (int i = 0; i <= m; i++) {
        dp[i] = (int*)calloc((n + 1), sizeof(int));
    }
    
    dp[0][0] = 1;
    
    // Prima linie: doar s2
    for (int j = 1; j <= n; j++) {
        dp[0][j] = (s2[j - 1] == s3[j - 1] && dp[0][j - 1]) ? 1 : 0;
    }
    
    // Prima coloană: doar s1
    for (int i = 1; i <= m; i++) {
        dp[i][0] = (s1[i - 1] == s3[i - 1] && dp[i - 1][0]) ? 1 : 0;
    }
    
    // Restul
    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (s1[i - 1] == s3[i + j - 1] && dp[i - 1][j]) {
                dp[i][j] = 1;
            }
            if (s2[j - 1] == s3[i + j - 1] && dp[i][j - 1]) {
                dp[i][j] = 1;
            }
        }
    }
    
    int result = dp[m][n];
    // Cleanup
    return result;
}
```

### 2. Regular Expression Matching

Verifică dacă un string se potrivește cu un pattern (cu '*' și '.').

```java
public static int is_match_regex(char* s, char* p) {
    int m = strlen(s);
    int n = strlen(p);
    
    int** dp = (int**)new Node() * sizeof(int*));
    for (int i = 0; i <= m; i++) {
        dp[i] = (int*)calloc((n + 1), sizeof(int));
    }
    
    dp[0][0] = 1;  // String gol se potrivește cu pattern gol
    
    // Pattern-uri care se potrivesc cu string gol
    for (int j = 2; j <= n; j++) {
        if (p[j - 1] == '*') {
            dp[0][j] = dp[0][j - 2];
        }
    }
    
    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (p[j - 1] == '*') {
                dp[i][j] = dp[i][j - 2];  // Zero occurrences
                if (p[j - 2] == '.' || p[j - 2] == s[i - 1]) {
                    dp[i][j] |= dp[i - 1][j];  // One or more
                }
            } else if (p[j - 1] == '.' || p[j - 1] == s[i - 1]) {
                dp[i][j] = dp[i - 1][j - 1];
            }
        }
    }
    
    int result = dp[m][n];
    // Cleanup
    return result;
}
```

### 3. Wildcard Matching

Verifică dacă un string se potrivește cu un pattern (cu '*' și '?').

```java
public static int is_match_wildcard(char* s, char* p) {
    int m = strlen(s);
    int n = strlen(p);
    
    int** dp = (int**)new Node() * sizeof(int*));
    for (int i = 0; i <= m; i++) {
        dp[i] = (int*)calloc((n + 1), sizeof(int));
    }
    
    dp[0][0] = 1;
    
    // Pattern-uri care se potrivesc cu string gol
    for (int j = 1; j <= n; j++) {
        if (p[j - 1] == '*') {
            dp[0][j] = dp[0][j - 1];
        }
    }
    
    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (p[j - 1] == '*') {
                dp[i][j] = dp[i - 1][j] || dp[i][j - 1];
            } else if (p[j - 1] == '?' || p[j - 1] == s[i - 1]) {
                dp[i][j] = dp[i - 1][j - 1];
            }
        }
    }
    
    int result = dp[m][n];
    // Cleanup
    return result;
}
```

### Complexitate

- **Interleaving String**: O(m * n) timp, O(m * n) spațiu
- **Regex Matching**: O(m * n) timp, O(m * n) spațiu
- **Wildcard Matching**: O(m * n) timp, O(m * n) spațiu

### Exemple din Viața Reală

1. **Interleaving**: Combinare string-uri
2. **Regex matching**: Potrivire pattern-uri
3. **Wildcard**: Căutare flexibilă

## 🎯 Concepte Cheie

1. **Combinare pattern-uri**: Folosește multiple tehnici
2. **Pattern matching**: Potrivire complexă
3. **O(m * n)**: Eficient
4. **Edge cases**: Gestionează cazuri speciale

## 📝 Exemple Practice

```java
// Distinct Subsequences
public static int num_distinct(char* s, char* t) {
    int m = strlen(s);
    int n = strlen(t);
    
    int** dp = (int**)new Node() * sizeof(int*));
    for (int i = 0; i <= m; i++) {
        dp[i] = (int*)calloc((n + 1), sizeof(int));
    }
    
    // String gol se potrivește cu pattern gol
    for (int i = 0; i <= m; i++) {
        dp[i][0] = 1;
    }
    
    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (s[i - 1] == t[j - 1]) {
                dp[i][j] = dp[i - 1][j - 1] + dp[i - 1][j];
            } else {
                dp[i][j] = dp[i - 1][j];
            }
        }
    }
    
    int result = dp[m][n];
    // Cleanup
    return result;
}
```

## 🔗 Legături

- Concepte anterioare: DP - 2D DP Longest Common Subsequence (Day 164)
- Concepte următoare: DP - Knapsack 0-1 Teorie (Day 166)

## 💻 Probleme LeetCode

- [Interleaving String](https://leetcode.com/problems/interleaving-string/)
- [Regular Expression Matching](https://leetcode.com/problems/regular-expression-matching/)
