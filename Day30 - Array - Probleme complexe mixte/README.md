import java.util.ArrayList;
import java.util.Arrays;

# Day 30 - Arrays: Probleme Complexe Mixte

## 📚 Teorie

### Probleme Complexe Mixte cu Arrays

Acum că ai învățat toate conceptele fundamentale despre arrays, putem rezolva probleme complexe care combină multiple tehnici și necesită gândire creativă.

### Analogie din Viața Reală

Imaginează-ți că ești un **inginer** care rezolvă probleme complexe:
- Combină multiple tehnici și concepte
- Adaptează soluții existente pentru probleme noi
- Optimizează pentru performanță și spațiu
- Rezultatul: soluții elegante pentru probleme reale

### 1. Merge Intervals

Combină intervale care se suprapun.

```java
typedef struct {
    int start;
    int end;
} Interval;

public static int compare_intervals(const void* a, const void* b) {
    Interval* interval_a = (Interval*)a;
    Interval* interval_b = (Interval*)b;
    return interval_a.start - interval_b.start;
}

public static void merge_intervals(Interval intervals[], int n, Interval rezultat[], int* count) {
    if (n == 0) {
        *count = 0;
        return;
    }
    
    // Sortează intervalele după start
    qsort(intervals, n, sizeof(Interval), compare_intervals);
    
    *count = 0;
    rezultat[0] = intervals[0];
    
    for (int i = 1; i < n; i++) {
        // Dacă intervalul curent se suprapune cu ultimul
        if (intervals[i].start <= rezultat[*count].end) {
            // Merge: actualizează end-ul
            if (intervals[i].end > rezultat[*count].end) {
                rezultat[*count].end = intervals[i].end;
            }
        } else {
            // Nu se suprapune: adaugă noul interval
            (*count)++;
            rezultat[*count] = intervals[i];
        }
    }
    
    (*count)++;
}
```

### 2. Insert Interval

Inserează un interval nou într-o listă sortată de intervale.

```java
public static void insert_interval(Interval intervals[], int n, Interval new_interval, 
                    Interval rezultat[], int* count) {
    *count = 0;
    int i = 0;
    
    // Adaugă toate intervalele care se termină înainte de noul interval
    while (i < n && intervals[i].end < new_interval.start) {
        rezultat[(*count)++] = intervals[i];
        i++;
    }
    
    // Merge toate intervalele care se suprapun cu noul interval
    while (i < n && intervals[i].start <= new_interval.end) {
        new_interval.start = (intervals[i].start < new_interval.start) ? 
                            intervals[i].start : new_interval.start;
        new_interval.end = (intervals[i].end > new_interval.end) ? 
                          intervals[i].end : new_interval.end;
        i++;
    }
    
    // Adaugă intervalul merged
    rezultat[(*count)++] = new_interval;
    
    // Adaugă restul intervalelor
    while (i < n) {
        rezultat[(*count)++] = intervals[i];
        i++;
    }
}
```

### 3. Meeting Rooms

Verifică dacă o persoană poate participa la toate întâlnirile.

```java
public static int can_attend_meetings(Interval intervals[], int n) {
    if (n <= 1) return 1;
    
    // Sortează după start
    qsort(intervals, n, sizeof(Interval), compare_intervals);
    
    // Verifică suprapuneri
    for (int i = 1; i < n; i++) {
        if (intervals[i].start < intervals[i - 1].end) {
            return 0;  // Suprapunere găsită
        }
    }
    
    return 1;  // Nu există suprapuneri
}
```

### 4. Meeting Rooms II

Găsește numărul minim de săli necesare.

```java
public static int min_meeting_rooms(Interval intervals[], int n) {
    int start_times[n];
    int end_times[n];
    
    for (int i = 0; i < n; i++) {
        start_times[i] = intervals[i].start;
        end_times[i] = intervals[i].end;
    }
    
    // Sortează ambele array-uri
    qsort(start_times, n, sizeof(int), compare_int);
    qsort(end_times, n, sizeof(int), compare_int);
    
    int rooms = 0;
    int max_rooms = 0;
    int i = 0, j = 0;
    
    while (i < n && j < n) {
        if (start_times[i] < end_times[j]) {
            // O întâlnire nouă începe
            rooms++;
            i++;
            if (rooms > max_rooms) {
                max_rooms = rooms;
            }
        } else {
            // O întâlnire se termină
            rooms--;
            j++;
        }
    }
    
    return max_rooms;
}
```

### 5. Non-overlapping Intervals

Găsește numărul minim de intervale de eliminat pentru a elimina suprapunerile.

```java
public static int erase_overlap_intervals(Interval intervals[], int n) {
    if (n <= 1) return 0;
    
    // Sortează după end
    qsort(intervals, n, sizeof(Interval), compare_intervals_by_end);
    
    int count = 0;
    int end_prev = intervals[0].end;
    
    for (int i = 1; i < n; i++) {
        if (intervals[i].start < end_prev) {
            // Suprapunere: elimină intervalul curent
            count++;
        } else {
            // Nu suprapunere: actualizează end_prev
            end_prev = intervals[i].end;
        }
    }
    
    return count;
}
```

### Exemple din Viața Reală

1. **Merge intervals**: Combină programe de lucru, rezervări
2. **Insert interval**: Adaugă o întâlnire nouă în calendar
3. **Meeting rooms**: Planifică utilizarea sălilor
4. **Non-overlapping**: Optimizează programul eliminând conflicte

### Strategii Generale

#### 1. Sortare

- Sortează intervalele după start sau end
- Simplifică logica de comparare

#### 2. Greedy Approach

- Alege întotdeauna cea mai bună opțiune locală
- Funcționează bine pentru probleme de optimizare

#### 3. Two Pointers

- Folosește doi pointeri pentru a procesa două array-uri sortate
- Eficient pentru probleme de suprapunere

#### 4. Tracking State

- Menține starea curentă (număr de camere, end anterior)
- Actualizează la fiecare pas

## 🎯 Concepte Cheie

1. **Sortare**: Simplifică multe probleme cu intervale
2. **Greedy**: Alege optimul local pentru optim global
3. **State tracking**: Menține informații relevante
4. **Combinare tehnici**: Folosește multiple abordări

## 📝 Exemple Practice

```java
// Găsește toate intervalele care se suprapun cu un interval dat
public static void intervale_suprapuse(Interval intervals[], int n, Interval query, 
                         Interval rezultat[], int* count) {
    *count = 0;
    
    for (int i = 0; i < n; i++) {
        // Verifică suprapunere
        if (!(intervals[i].end < query.start || intervals[i].start > query.end)) {
            rezultat[(*count)++] = intervals[i];
        }
    }
}
```

## 🔗 Legături

- Concepte anterioare: Array - Probleme cu Indici (Day 29)
- Concepte următoare: Linked List - Introducere (Day 31)

## 💻 Probleme LeetCode

- [Merge Intervals](https://leetcode.com/problems/merge-intervals/)
- [Insert Interval](https://leetcode.com/problems/insert-interval/)
- [Meeting Rooms](https://leetcode.com/problems/meeting-rooms/)
- [Meeting Rooms II](https://leetcode.com/problems/meeting-rooms-ii/)
