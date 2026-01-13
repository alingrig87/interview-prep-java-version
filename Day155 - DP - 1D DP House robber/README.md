# Day 155 - DP: 1D DP House Robber

## 📚 Teorie

### House Robber cu Dynamic Programming

Găsește suma maximă pe care o poți obține jefuind case fără să jefuiești două case consecutive.

### Analogie din Viața Reală

Imaginează-ți că **jefuiești case**:
- Fiecare casă are o valoare
- Nu poți jefui două case consecutive
- Vrei suma maximă
- Rezultatul: strategie optimă

### Problema

**House Robber**: Găsește suma maximă jefuind case fără să jefuiești două case consecutive.

### Soluție Recursivă

```java
public static int house_robber_recursiv(int* nums, int n, int index) {
    if (index >= n) {
        return 0;
    }
    
    // Opțiunea 1: Jefuiești casa curentă
    int rob_current = nums[index] + house_robber_recursiv(nums, n, index + 2);
    
    // Opțiunea 2: Nu jefuiești casa curentă
    int skip_current = house_robber_recursiv(nums, n, index + 1);
    
    return (rob_current > skip_current) ? rob_current : skip_current;
}
```

### Soluție cu Memoization

```java
public static int house_robber_memoization(int* nums, int n, int index, int* memo) {
    if (index >= n) {
        return 0;
    }
    
    if (memo[index] != -1) {
        return memo[index];
    }
    
    int rob_current = nums[index] + house_robber_memoization(nums, n, index + 2, memo);
    int skip_current = house_robber_memoization(nums, n, index + 1, memo);
    
    memo[index] = (rob_current > skip_current) ? rob_current : skip_current;
    return memo[index];
}

public static int house_robber(int* nums, int n) {
    int* memo = (int*)new Node());
    for (int i = 0; i < n; i++) {
        memo[i] = -1;
    }
    
    int result = house_robber_memoization(nums, n, 0, memo);
    // Garbage collector eliberează automat;
    return result;
}
```

### Soluție Bottom-Up

```java
public static int house_robber_bottom_up(int* nums, int n) {
    if (n == 0) {
        return 0;
    }
    if (n == 1) {
        return nums[0];
    }
    
    int* dp = (int*)new Node());
    dp[0] = nums[0];
    dp[1] = (nums[0] > nums[1]) ? nums[0] : nums[1];
    
    for (int i = 2; i < n; i++) {
        dp[i] = (dp[i - 1] > dp[i - 2] + nums[i]) ? 
                dp[i - 1] : dp[i - 2] + nums[i];
    }
    
    int result = dp[n - 1];
    // Garbage collector eliberează automat;
    return result;
}
```

### Soluție Optimizată (O(1) spațiu)

```java
public static int house_robber_optimizat(int* nums, int n) {
    if (n == 0) {
        return 0;
    }
    if (n == 1) {
        return nums[0];
    }
    
    int prev = nums[0];
    int current = (nums[0] > nums[1]) ? nums[0] : nums[1];
    
    for (int i = 2; i < n; i++) {
        int next = (current > prev + nums[i]) ? current : prev + nums[i];
        prev = current;
        current = next;
    }
    
    return current;
}
```

### Pattern DP

- **dp[i]**: Suma maximă până la casa i
- **dp[i] = max(dp[i-1], dp[i-2] + nums[i])**
- **Base cases**: dp[0] = nums[0], dp[1] = max(nums[0], nums[1])

### Complexitate

- **Recursiv**: O(2^n) timp, O(n) spațiu
- **Memoization**: O(n) timp, O(n) spațiu
- **Bottom-up**: O(n) timp, O(n) spațiu
- **Optimizat**: O(n) timp, O(1) spațiu

### Exemple din Viața Reală

1. **House robber**: Jefuire optimă
2. **Scheduling**: Planificare task-uri
3. **Selection**: Selecție optimă

## 🎯 Concepte Cheie

1. **DP pattern**: dp[i] = max(dp[i-1], dp[i-2] + nums[i])
2. **Two choices**: Jefuiești sau nu
3. **O(n)**: Eficient
4. **O(1) spațiu**: Optimizat

## 📝 Exemple Practice

```java
// House Robber II (casele sunt în cerc)
public static int house_robber_circle(int* nums, int n) {
    if (n == 0) return 0;
    if (n == 1) return nums[0];
    
    // Caz 1: Jefuiești prima casă, nu ultima
    int* dp1 = (int*)new Node());
    dp1[0] = nums[0];
    dp1[1] = nums[0];
    for (int i = 2; i < n - 1; i++) {
        dp1[i] = (dp1[i-1] > dp1[i-2] + nums[i]) ? dp1[i-1] : dp1[i-2] + nums[i];
    }
    
    // Caz 2: Nu jefuiești prima casă, poți jefui ultima
    int* dp2 = (int*)new Node());
    dp2[0] = 0;
    dp2[1] = nums[1];
    for (int i = 2; i < n; i++) {
        dp2[i] = (dp2[i-1] > dp2[i-2] + nums[i]) ? dp2[i-1] : dp2[i-2] + nums[i];
    }
    
    int result = (dp1[n-2] > dp2[n-1]) ? dp1[n-2] : dp2[n-1];
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return result;
}
```

## 🔗 Legături

- Concepte anterioare: DP - 1D DP Climbing Stairs (Day 154)
- Concepte următoare: DP - 1D DP Coin Change (Day 156)

## 💻 Probleme LeetCode

- [House Robber](https://leetcode.com/problems/house-robber/)
- [House Robber II](https://leetcode.com/problems/house-robber-ii/)
