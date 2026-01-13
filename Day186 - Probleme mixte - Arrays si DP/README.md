# Day 186 - Probleme Mixte: Arrays și DP

## 📚 Teorie

### Probleme Mixte cu Arrays și DP

Rezolvă probleme care combină concepte din arrays și dynamic programming.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi probleme complexe**:
- Combină multiple tehnici
- Optimizează soluțiile
- Gestionează cazuri speciale
- Rezultatul: soluții elegante

### 1. Maximum Product Subarray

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

### 2. Best Time to Buy and Sell Stock with Cooldown

Găsește profitul maxim cu cooldown între tranzacții.

```java
public static int max_profit_cooldown(int* prices, int n) {
    if (n <= 1) {
        return 0;
    }
    
    int* buy = (int*)new Node());
    int* sell = (int*)new Node());
    int* rest = (int*)new Node());
    
    buy[0] = -prices[0];
    sell[0] = 0;
    rest[0] = 0;
    
    for (int i = 1; i < n; i++) {
        buy[i] = ((rest[i - 1] - prices[i]) > buy[i - 1]) ?
                 (rest[i - 1] - prices[i]) : buy[i - 1];
        sell[i] = ((buy[i - 1] + prices[i]) > sell[i - 1]) ?
                  (buy[i - 1] + prices[i]) : sell[i - 1];
        rest[i] = (sell[i - 1] > rest[i - 1]) ? sell[i - 1] : rest[i - 1];
    }
    
    int result = (sell[n - 1] > rest[n - 1]) ? sell[n - 1] : rest[n - 1];
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return result;
}
```

### 3. Longest Valid Parentheses

Găsește lungimea celei mai lungi subsecvențe valide de paranteze.

```java
public static int longest_valid_parentheses(char* s) {
    int n = strlen(s);
    int* dp = (int*)calloc(n, sizeof(int));
    int max_len = 0;
    
    for (int i = 1; i < n; i++) {
        if (s[i] == ')') {
            if (s[i - 1] == '(') {
                dp[i] = (i >= 2) ? dp[i - 2] + 2 : 2;
            } else if (i - dp[i - 1] > 0 && s[i - dp[i - 1] - 1] == '(') {
                dp[i] = dp[i - 1] + 
                       ((i - dp[i - 1] >= 2) ? dp[i - dp[i - 1] - 2] : 0) + 2;
            }
            max_len = (max_len > dp[i]) ? max_len : dp[i];
        }
    }
    
    // Garbage collector eliberează automat;
    return max_len;
}
```

### 4. Trapping Rain Water

Calculează câtă apă poate fi capturată.

```java
public static int trap_rain_water(int* height, int n) {
    if (n <= 2) {
        return 0;
    }
    
    int* left_max = (int*)new Node());
    int* right_max = (int*)new Node());
    
    left_max[0] = height[0];
    for (int i = 1; i < n; i++) {
        left_max[i] = (left_max[i - 1] > height[i]) ? left_max[i - 1] : height[i];
    }
    
    right_max[n - 1] = height[n - 1];
    for (int i = n - 2; i >= 0; i--) {
        right_max[i] = (right_max[i + 1] > height[i]) ? right_max[i + 1] : height[i];
    }
    
    int water = 0;
    for (int i = 0; i < n; i++) {
        int min_height = (left_max[i] < right_max[i]) ? left_max[i] : right_max[i];
        water += min_height - height[i];
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return water;
}
```

### Complexitate

- **Max Product Subarray**: O(n) timp, O(1) spațiu
- **Stock with Cooldown**: O(n) timp, O(n) spațiu
- **Longest Valid Parentheses**: O(n) timp, O(n) spațiu
- **Trapping Rain Water**: O(n) timp, O(n) spațiu

### Exemple din Viața Reală

1. **Max product**: Optimizare produse
2. **Stock trading**: Optimizare tranzacții
3. **Valid parentheses**: Validare expresii
4. **Rain water**: Calcul apă

## 🎯 Concepte Cheie

1. **Combinare concepte**: Arrays + DP
2. **Optimizare**: Găsește soluții eficiente
3. **O(n)**: Eficient
4. **Practice**: Aplică pattern-urile

## 📝 Exemple Practice

```java
// Container With Most Water
public static int max_area(int* height, int n) {
    int left = 0, right = n - 1;
    int max_area = 0;
    
    while (left < right) {
        int area = (right - left) * 
                  ((height[left] < height[right]) ? height[left] : height[right]);
        max_area = (max_area > area) ? max_area : area;
        
        if (height[left] < height[right]) {
            left++;
        } else {
            right--;
        }
    }
    
    return max_area;
}
```

## 🔗 Legături

- Concepte anterioare: Recapitulare Backtracking (Day 185)
- Concepte următoare: Probleme Mixte - Trees și Recursion (Day 187)

## 💻 Probleme LeetCode

- [Maximum Product Subarray](https://leetcode.com/problems/maximum-product-subarray/)
- [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/)
