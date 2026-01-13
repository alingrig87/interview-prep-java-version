# Day 173 - Greedy: Greedy pe Arrays

## 📚 Teorie

### Algoritmi Greedy pe Arrays

Aplică algoritmi greedy pe arrays pentru diverse probleme.

### Analogie din Viața Reală

Imaginează-ți că **optimizezi selecții**:
- La fiecare pas, faci cea mai bună alegere
- Continuă până rezolvi problema
- Rezultatul: soluție optimă

### 1. Jump Game

Verifică dacă poți ajunge la ultimul index.

```java
public static int can_jump(int* nums, int n) {
    int max_reach = 0;
    
    for (int i = 0; i < n; i++) {
        if (i > max_reach) {
            return 0;  // Nu poți ajunge la i
        }
        
        max_reach = (max_reach > i + nums[i]) ? max_reach : i + nums[i];
        
        if (max_reach >= n - 1) {
            return 1;  // Poți ajunge la final
        }
    }
    
    return 0;
}
```

### 2. Jump Game II

Găsește numărul minim de sărituri.

```java
public static int jump(int* nums, int n) {
    if (n <= 1) {
        return 0;
    }
    
    int jumps = 0;
    int current_end = 0;
    int farthest = 0;
    
    for (int i = 0; i < n - 1; i++) {
        farthest = (farthest > i + nums[i]) ? farthest : i + nums[i];
        
        if (i == current_end) {
            jumps++;
            current_end = farthest;
        }
    }
    
    return jumps;
}
```

### 3. Gas Station

Găsește indexul de start pentru a completa un circuit.

```java
public static int can_complete_circuit(int* gas, int gasSize, int* cost, int costSize) {
    int total_gas = 0, total_cost = 0;
    int current_gas = 0;
    int start = 0;
    
    for (int i = 0; i < gasSize; i++) {
        total_gas += gas[i];
        total_cost += cost[i];
        current_gas += gas[i] - cost[i];
        
        if (current_gas < 0) {
            start = i + 1;
            current_gas = 0;
        }
    }
    
    return (total_gas >= total_cost) ? start : -1;
}
```

### 4. Maximum Subarray (Kadane's Algorithm)

Găsește suma maximă a unui subarray.

```java
public static int max_subarray_sum(int* nums, int n) {
    int max_sum = nums[0];
    int current_sum = nums[0];
    
    for (int i = 1; i < n; i++) {
        current_sum = (current_sum > 0) ? current_sum + nums[i] : nums[i];
        max_sum = (max_sum > current_sum) ? max_sum : current_sum;
    }
    
    return max_sum;
}
```

### Complexitate

- **Jump Game**: O(n) timp, O(1) spațiu
- **Jump Game II**: O(n) timp, O(1) spațiu
- **Gas Station**: O(n) timp, O(1) spațiu
- **Max Subarray**: O(n) timp, O(1) spațiu

### Exemple din Viața Reală

1. **Jump game**: Navigare optimă
2. **Gas station**: Planificare rute
3. **Max subarray**: Găsește subarray optim

## 🎯 Concepte Cheie

1. **Greedy choice**: Alege optimul local
2. **O(n)**: Eficient
3. **O(1) spațiu**: Optimizat
4. **Optimal**: Funcționează pentru aceste probleme

## 📝 Exemple Practice

```java
// Partition Labels
int* partition_labels(char* s, int* returnSize) {
    int[] last = {0};
    int len = strlen(s);
    
    // Găsește ultima apariție a fiecărui caracter
    for (int i = 0; i < len; i++) {
        last[s[i] - 'a'] = i;
    }
    
    int* result = (int*)new Node());
    *returnSize = 0;
    
    int start = 0, end = 0;
    for (int i = 0; i < len; i++) {
        end = (end > last[s[i] - 'a']) ? end : last[s[i] - 'a'];
        
        if (i == end) {
            result[(*returnSize)++] = end - start + 1;
            start = i + 1;
        }
    }
    
    return result;
}
```

## 🔗 Legături

- Concepte anterioare: Greedy - Activity Selection (Day 172)
- Concepte următoare: Greedy - Greedy pe Strings (Day 174)

## 💻 Probleme LeetCode

- [Jump Game](https://leetcode.com/problems/jump-game/)
- [Jump Game II](https://leetcode.com/problems/jump-game-ii/)
- [Gas Station](https://leetcode.com/problems/gas-station/)
