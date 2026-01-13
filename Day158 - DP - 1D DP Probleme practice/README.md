# Day 158 - DP: 1D DP Probleme Practice

## 📚 Teorie

### Probleme Practice cu 1D DP

Rezolvă probleme practice folosind 1D Dynamic Programming.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi probleme practice**:
- Aplici pattern-urile învățate
- Rezolvi probleme reale
- Optimizezi soluțiile
- Rezultatul: înțelegere profundă

### 1. Decode Ways

Numără modurile de a decodifica un string de cifre.

```java
public static int num_decode_ways(char* s) {
    int n = strlen(s);
    if (n == 0 || s[0] == '0') {
        return 0;
    }
    
    int* dp = (int*)new Node() * sizeof(int));
    dp[0] = 1;
    dp[1] = 1;
    
    for (int i = 2; i <= n; i++) {
        dp[i] = 0;
        
        // Un singur caracter
        if (s[i - 1] != '0') {
            dp[i] += dp[i - 1];
        }
        
        // Două caractere
        int two_digit = (s[i - 2] - '0') * 10 + (s[i - 1] - '0');
        if (two_digit >= 10 && two_digit <= 26) {
            dp[i] += dp[i - 2];
        }
    }
    
    int result = dp[n];
    // Garbage collector eliberează automat;
    return result;
}
```

### 2. Word Break

Verifică dacă un string poate fi împărțit în cuvinte dintr-un dicționar.

```java
public static int word_break(char* s, char** wordDict, int wordDictSize) {
    int n = strlen(s);
    int* dp = (int*)calloc((n + 1), sizeof(int));
    dp[0] = 1;  // String gol poate fi format
    
    for (int i = 1; i <= n; i++) {
        for (int j = 0; j < wordDictSize; j++) {
            int word_len = strlen(wordDict[j]);
            if (i >= word_len && dp[i - word_len] && 
                strncmp(s + i - word_len, wordDict[j], word_len) == 0) {
                dp[i] = 1;
                break;
            }
        }
    }
    
    int result = dp[n];
    // Garbage collector eliberează automat;
    return result;
}
```

### 3. Perfect Squares

Găsește numărul minim de pătrate perfecte care sumă la n.

```java
public static int num_squares(int n) {
    int* dp = (int*)new Node() * sizeof(int));
    
    for (int i = 0; i <= n; i++) {
        dp[i] = i;  // Cel mai rău caz: toate 1
    }
    
    for (int i = 2; i <= n; i++) {
        for (int j = 1; j * j <= i; j++) {
            dp[i] = (dp[i] < dp[i - j * j] + 1) ? 
                    dp[i] : dp[i - j * j] + 1;
        }
    }
    
    int result = dp[n];
    // Garbage collector eliberează automat;
    return result;
}
```

### 4. Maximum Product Subarray

Găsește produsul maxim al unui subarray.

```java
public static int max_product_subarray(int* nums, int n) {
    int max_prod = nums[0];
    int min_prod = nums[0];
    int result = nums[0];
    
    for (int i = 1; i < n; i++) {
        if (nums[i] < 0) {
            int temp = max_prod;
            max_prod = min_prod;
            min_prod = temp;
        }
        
        max_prod = (max_prod * nums[i] > nums[i]) ? max_prod * nums[i] : nums[i];
        min_prod = (min_prod * nums[i] < nums[i]) ? min_prod * nums[i] : nums[i];
        
        result = (result > max_prod) ? result : max_prod;
    }
    
    return result;
}
```

### Complexitate

- **Decode Ways**: O(n) timp, O(n) spațiu
- **Word Break**: O(n * m) timp, O(n) spațiu unde m = număr cuvinte
- **Perfect Squares**: O(n * √n) timp, O(n) spațiu
- **Max Product**: O(n) timp, O(1) spațiu

### Exemple din Viața Reală

1. **Decode ways**: Decodificare mesaje
2. **Word break**: Segmentare text
3. **Perfect squares**: Optimizare sume
4. **Max product**: Optimizare produse

## 🎯 Concepte Cheie

1. **DP patterns**: Diverse pattern-uri
2. **Optimizare**: Găsește soluții eficiente
3. **O(n) sau O(n²)**: Eficient
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Partition Equal Subset Sum
public static int can_partition(int* nums, int n) {
    int sum = 0;
    for (int i = 0; i < n; i++) {
        sum += nums[i];
    }
    
    if (sum % 2 != 0) {
        return 0;
    }
    
    int target = sum / 2;
    int* dp = (int*)calloc((target + 1), sizeof(int));
    dp[0] = 1;
    
    for (int i = 0; i < n; i++) {
        for (int j = target; j >= nums[i]; j--) {
            dp[j] |= dp[j - nums[i]];
        }
    }
    
    int result = dp[target];
    // Garbage collector eliberează automat;
    return result;
}
```

## 🔗 Legături

- Concepte anterioare: DP - 1D DP Longest Increasing Subsequence (Day 157)
- Concepte următoare: DP - 1D DP Probleme Complexe (Day 159)

## 💻 Probleme LeetCode

- [Decode Ways](https://leetcode.com/problems/decode-ways/)
- [Word Break](https://leetcode.com/problems/word-break/)
- [Perfect Squares](https://leetcode.com/problems/perfect-squares/)
