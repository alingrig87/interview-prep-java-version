# Day 175 - Greedy: Probleme Complexe

## 📚 Teorie

### Probleme Complexe cu Greedy

Acum că ai învățat toate conceptele fundamentale, putem rezolva probleme complexe.

### Analogie din Viața Reală

Imaginează-ți că ești un **expert** care rezolvă probleme complexe:
- Combină multiple concepte
- Optimizează soluțiile
- Gestionează cazuri speciale
- Rezultatul: soluții elegante

### 1. Merge Intervals

Combină intervale care se suprapun.

```java
typedef struct {
    int start;
    int end;
} Interval;

public static int compare_intervals(const void* a, const void* b) {
    Interval* int_a = (Interval*)a;
    Interval* int_b = (Interval*)b;
    return int_a.start - int_b.start;
}

Interval* merge_intervals(Interval* intervals, int intervalsSize, int* returnSize) {
    if (intervalsSize == 0) {
        *returnSize = 0;
        return null;
    }
    
    qsort(intervals, intervalsSize, sizeof(Interval), compare_intervals);
    
    Interval* result = (Interval*)new Node());
    *returnSize = 0;
    
    result[(*returnSize)++] = intervals[0];
    
    for (int i = 1; i < intervalsSize; i++) {
        if (intervals[i].start <= result[*returnSize - 1].end) {
            // Suprapunere: merge
            result[*returnSize - 1].end = 
                (result[*returnSize - 1].end > intervals[i].end) ?
                result[*returnSize - 1].end : intervals[i].end;
        } else {
            // Nu se suprapun: adaugă nou interval
            result[(*returnSize)++] = intervals[i];
        }
    }
    
    return result;
}
```

### 2. Insert Interval

Inserează un interval nou și combină dacă este necesar.

```java
Interval* insert_interval(Interval* intervals, int intervalsSize,
                         Interval newInterval, int* returnSize) {
    Interval* result = (Interval*)new Node() * sizeof(Interval));
    *returnSize = 0;
    
    int i = 0;
    
    // Adaugă intervale înainte de newInterval
    while (i < intervalsSize && intervals[i].end < newInterval.start) {
        result[(*returnSize)++] = intervals[i];
        i++;
    }
    
    // Merge newInterval cu intervale suprapuse
    while (i < intervalsSize && intervals[i].start <= newInterval.end) {
        newInterval.start = (newInterval.start < intervals[i].start) ?
                           newInterval.start : intervals[i].start;
        newInterval.end = (newInterval.end > intervals[i].end) ?
                         newInterval.end : intervals[i].end;
        i++;
    }
    
    result[(*returnSize)++] = newInterval;
    
    // Adaugă restul intervalelor
    while (i < intervalsSize) {
        result[(*returnSize)++] = intervals[i];
        i++;
    }
    
    return result;
}
```

### 3. Non-overlapping Intervals

Găsește numărul minim de intervale de eliminat.

```java
public static int erase_overlap_intervals(Interval* intervals, int intervalsSize) {
    if (intervalsSize == 0) {
        return 0;
    }
    
    qsort(intervals, intervalsSize, sizeof(Interval), compare_intervals);
    
    int count = 0;
    int end = intervals[0].end;
    
    for (int i = 1; i < intervalsSize; i++) {
        if (intervals[i].start < end) {
            // Suprapunere: elimină intervalul cu end mai mare
            count++;
            end = (end < intervals[i].end) ? end : intervals[i].end;
        } else {
            end = intervals[i].end;
        }
    }
    
    return count;
}
```

### Complexitate

- **Merge Intervals**: O(n log n) timp, O(n) spațiu
- **Insert Interval**: O(n) timp, O(n) spațiu
- **Non-overlapping**: O(n log n) timp, O(1) spațiu

### Exemple din Viața Reală

1. **Merge intervals**: Combină intervale
2. **Insert interval**: Inserează intervale
3. **Non-overlapping**: Elimină suprapuneri

## 🎯 Concepte Cheie

1. **Combinare concepte**: Folosește multiple tehnici
2. **Sortare**: Sortează intervale
3. **O(n log n)**: Eficient
4. **Greedy choice**: Alege optimul local

## 📝 Exemple Practice

```java
// Meeting Rooms II
public static int min_meeting_rooms(Interval* intervals, int intervalsSize) {
    int* starts = (int*)new Node());
    int* ends = (int*)new Node());
    
    for (int i = 0; i < intervalsSize; i++) {
        starts[i] = intervals[i].start;
        ends[i] = intervals[i].end;
    }
    
    qsort(starts, intervalsSize, sizeof(int), compare_int);
    qsort(ends, intervalsSize, sizeof(int), compare_int);
    
    int rooms = 0;
    int end_index = 0;
    
    for (int i = 0; i < intervalsSize; i++) {
        if (starts[i] < ends[end_index]) {
            rooms++;
        } else {
            end_index++;
        }
    }
    
    // Garbage collector eliberează automat;
    // Garbage collector eliberează automat;
    return rooms;
}
```

## 🔗 Legături

- Concepte anterioare: Greedy - Greedy pe Strings (Day 174)
- Concepte următoare: Backtracking - Introducere (Day 176)

## 💻 Probleme LeetCode

- [Merge Intervals](https://leetcode.com/problems/merge-intervals/)
- [Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/)
