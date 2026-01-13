# Day 172 - Greedy: Activity Selection

## 📚 Teorie

### Activity Selection Problem

Găsește numărul maxim de activități care nu se suprapun.

### Analogie din Viața Reală

Imaginează-ți că **planifici activități**:
- Ai multe activități cu timp de start și finish
- Vrei să participi la cât mai multe
- Activitatea care se termină primul este cea mai bună alegere
- Rezultatul: selecție optimă

### Problema

**Activity Selection**: Găsește numărul maxim de activități care nu se suprapun.

### Soluție Greedy

```java
typedef struct {
    int start;
    int finish;
} Activity;

public static int compare_activities(const void* a, const void* b) {
    Activity* act_a = (Activity*)a;
    Activity* act_b = (Activity*)b;
    return act_a.finish - act_b.finish;
}

public static int activity_selection(Activity* activities, int n) {
    // Sortează după timpul de finish
    qsort(activities, n, sizeof(Activity), compare_activities);
    
    int count = 1;  // Prima activitate este întotdeauna selectată
    int last_finish = activities[0].finish;
    
    for (int i = 1; i < n; i++) {
        if (activities[i].start >= last_finish) {
            count++;
            last_finish = activities[i].finish;
        }
    }
    
    return count;
}
```

### Găsire Activitatea Selectate

```java
int* activity_selection_list(Activity* activities, int n, int* returnSize) {
    qsort(activities, n, sizeof(Activity), compare_activities);
    
    int* selected = (int*)new Node());
    *returnSize = 0;
    
    selected[(*returnSize)++] = 0;
    int last_finish = activities[0].finish;
    
    for (int i = 1; i < n; i++) {
        if (activities[i].start >= last_finish) {
            selected[(*returnSize)++] = i;
            last_finish = activities[i].finish;
        }
    }
    
    return selected;
}
```

### De Ce Funcționează?

**Greedy Choice**: Activitatea care se termină cel mai devreme lasă cel mai mult timp pentru alte activități.

### Complexitate

- **Timp**: O(n log n) pentru sortare + O(n) pentru selecție = O(n log n)
- **Spațiu**: O(1) sau O(n) pentru lista selectată

### Exemple din Viața Reală

1. **Activity selection**: Planificare activități
2. **Scheduling**: Planificare task-uri
3. **Resource allocation**: Alocare resurse

## 🎯 Concepte Cheie

1. **Sortare**: Sortează după finish time
2. **Greedy choice**: Alege activitatea care se termină primul
3. **O(n log n)**: Eficient
4. **Optimal**: Funcționează întotdeauna

## 📝 Exemple Practice

```java
// Activity Selection cu profit (weighted)
public static int activity_selection_weighted(Activity* activities, int* profits, int n) {
    // Similar dar maximizează profitul total
    // Poate necesita DP în loc de greedy
}
```

## 🔗 Legături

- Concepte anterioare: Greedy - Introducere Concept (Day 171)
- Concepte următoare: Greedy - Greedy pe Arrays (Day 173)

## 💻 Probleme LeetCode

- [Non-overlapping Intervals](https://leetcode.com/problems/non-overlapping-intervals/)
- [Meeting Rooms](https://leetcode.com/problems/meeting-rooms/)
