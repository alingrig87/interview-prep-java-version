# Day 148 - Recursion: Divide and Conquer

## 📚 Teorie

### Divide and Conquer

**Divide and Conquer** este o tehnică care împarte problema în subprobleme mai mici, le rezolvă recursiv, apoi combină rezultatele.

### Analogie din Viața Reală

Imaginează-ți că **organizezi o bibliotecă**:
- Împarți cărțile în două grupuri
- Organizezi fiecare grup
- Combini rezultatele
- Rezultatul: bibliotecă organizată eficient

### Pași

1. **Divide**: Împarte problema în subprobleme mai mici
2. **Conquer**: Rezolvă subproblemele recursiv
3. **Combine**: Combină rezultatele

### 1. Merge Sort

```java
public static void merge(int* array, int left, int mid, int right) {
    int n1 = mid - left + 1;
    int n2 = right - mid;
    
    int* left_array = (int*)new Node());
    int* right_array = (int*)new Node());
    
    for (int i = 0; i < n1; i++) {
        left_array[i] = array[left + i];
    }
    for (int j = 0; j < n2; j++) {
        right_array[j] = array[mid + 1 + j];
    }
    
    int i = 0, j = 0, k = left;
    while (i < n1 && j < n2) {
        if (left_array[i] <= right_array[j]) {
            array[k++] = left_array[i++];
        } else {
            array[k++] = right_array[j++];
        }
    }
    
    while (i < n1) {
        array[k++] = left_array[i++];
    }
    while (j < n2) {
        array[k++] = right_array[j++];
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
}

public static void merge_sort(int* array, int left, int right) {
    if (left < right) {
        int mid = left + (right - left) / 2;
        
        merge_sort(array, left, mid);      // Divide: stânga
        merge_sort(array, mid + 1, right); // Divide: dreapta
        merge(array, left, mid, right);     // Combine
    }
}
```

### 2. Quick Sort

```java
public static int partition(int* array, int left, int right) {
    int pivot = array[right];
    int i = left - 1;
    
    for (int j = left; j < right; j++) {
        if (array[j] < pivot) {
            i++;
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
        }
    }
    
    int temp = array[i + 1];
    array[i + 1] = array[right];
    array[right] = temp;
    
    return i + 1;
}

public static void quick_sort(int* array, int left, int right) {
    if (left < right) {
        int pivot_index = partition(array, left, right);
        
        quick_sort(array, left, pivot_index - 1);   // Divide: stânga
        quick_sort(array, pivot_index + 1, right);  // Divide: dreapta
    }
}
```

### 3. Binary Search

```java
public static int binary_search(int* array, int left, int right, int target) {
    if (left > right) {  // Base case
        return -1;
    }
    
    int mid = left + (right - left) / 2;
    
    if (array[mid] == target) {  // Base case
        return mid;
    }
    
    if (array[mid] > target) {
        return binary_search(array, left, mid - 1, target);  // Divide: stânga
    } else {
        return binary_search(array, mid + 1, right, target); // Divide: dreapta
    }
}
```

### Complexitate

- **Merge Sort**: O(n log n)
- **Quick Sort**: O(n log n) average, O(n²) worst
- **Binary Search**: O(log n)

### Exemple din Viața Reală

1. **Merge Sort**: Sortare eficientă
2. **Quick Sort**: Sortare rapidă
3. **Binary Search**: Căutare eficientă

## 🎯 Concepte Cheie

1. **Divide**: Împarte problema
2. **Conquer**: Rezolvă subproblemele
3. **Combine**: Combină rezultatele
4. **O(n log n)**: Eficient

## 📝 Exemple Practice

```java
// Maximum subarray sum (divide and conquer)
public static int max_subarray_sum_divide_conquer(int* array, int left, int right) {
    if (left == right) {  // Base case
        return array[left];
    }
    
    int mid = left + (right - left) / 2;
    
    int left_sum = max_subarray_sum_divide_conquer(array, left, mid);
    int right_sum = max_subarray_sum_divide_conquer(array, mid + 1, right);
    
    // Cross sum
    int left_max = INT_MIN, right_max = INT_MIN;
    int sum = 0;
    
    for (int i = mid; i >= left; i--) {
        sum += array[i];
        if (sum > left_max) left_max = sum;
    }
    
    sum = 0;
    for (int i = mid + 1; i <= right; i++) {
        sum += array[i];
        if (sum > right_max) right_max = sum;
    }
    
    int cross_sum = left_max + right_max;
    
    return (left_sum > right_sum) ? 
           ((left_sum > cross_sum) ? left_sum : cross_sum) :
           ((right_sum > cross_sum) ? right_sum : cross_sum);
}
```

## 🔗 Legături

- Concepte anterioare: Recursion - Strings Palindrom Reverse (Day 147)
- Concepte următoare: Recursion - Backtracking Intro (Day 149)

## 💻 Probleme LeetCode

- [Merge Sort](https://leetcode.com/tag/divide-and-conquer/)
- [Quick Sort](https://leetcode.com/tag/divide-and-conquer/)
