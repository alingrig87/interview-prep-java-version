# Day 15 - Arrays: Two Pointers - Probleme Complexe

## 📚 Teorie

### Probleme Complexe cu Two Pointers

Acum că ai învățat conceptele de bază ale two pointers, putem aplica tehnica la probleme mai complexe care combină multiple concepte.

### Strategii pentru Probleme Complexe

#### 1. Container With Most Water

Găsește două linii care formează containerul cu cea mai mare cantitate de apă.

```java
public static int max_water(int[] height, int n) {
    int stanga = 0, dreapta = n - 1;
    int max_volum = 0;
    
    while (stanga < dreapta) {
        // Calculează volumul curent
        int latime = dreapta - stanga;
        int inaltime = (height[stanga] < height[dreapta]) ? 
                       height[stanga] : height[dreapta];
        int volum = latime * inaltime;
        
        if (volum > max_volum) {
            max_volum = volum;
        }
        
        // Mută pointerul cu înălțimea mai mică
        if (height[stanga] < height[dreapta]) {
            stanga++;
        } else {
            dreapta--;
        }
    }
    
    return max_volum;
}
```

**Analogie**: Imaginează-ți că ai două ziduri și vrei să captezi cât mai multă apă de ploaie între ele. Mută zidul mai scurt către centru pentru a găsi o combinație mai bună.

#### 2. Trapping Rain Water

Calculează câtă apă poate fi capturată între ziduri.

```java
public static int trap_water(int[] height, int n) {
    if (n <= 2) return 0;
    
    int stanga = 0, dreapta = n - 1;
    int max_stanga = 0, max_dreapta = 0;
    int apa_totala = 0;
    
    while (stanga < dreapta) {
        if (height[stanga] < height[dreapta]) {
            if (height[stanga] >= max_stanga) {
                max_stanga = height[stanga];
            } else {
                apa_totala += max_stanga - height[stanga];
            }
            stanga++;
        } else {
            if (height[dreapta] >= max_dreapta) {
                max_dreapta = height[dreapta];
            } else {
                apa_totala += max_dreapta - height[dreapta];
            }
            dreapta--;
        }
    }
    
    return apa_totala;
}
```

**Analogie**: Imaginează-ți un peisaj cu dealuri. Apa de ploaie se acumulează în văile dintre dealuri. Calculezi câtă apă rămâne prinsă.

#### 3. Sort Colors (Dutch National Flag)

Sortează un array cu doar 3 valori (0, 1, 2) în O(n).

```java
public static void sort_colors(int[] arr, int n) {
    int zero = 0;      // Pointer pentru 0-uri
    int unu = 0;       // Pointer curent
    int doi = n - 1;   // Pointer pentru 2-uri
    
    while (unu <= doi) {
        if (arr[unu] == 0) {
            // Schimbă cu zero pointer
            int temp = arr[unu];
            arr[unu] = arr[zero];
            arr[zero] = temp;
            zero++;
            unu++;
        } else if (arr[unu] == 1) {
            // 1-urile rămân la mijloc
            unu++;
        } else {
            // Schimbă cu doi pointer
            int temp = arr[unu];
            arr[unu] = arr[doi];
            arr[doi] = temp;
            doi--;
            // Nu incrementăm unu aici!
        }
    }
}
```

**Analogie**: Imaginează-ți că ai trei coșuri (roșu, alb, albastru) și vrei să sortezi bilele. Folosești trei pointeri pentru a menține ordinea.

### Exemple din Viața Reală

1. **Container cu apă**: Găsește cea mai bună combinație de ziduri pentru a captura apă
2. **Traping rain water**: Calculează câtă apă se acumulează într-un peisaj
3. **Sortare rapidă**: Sortează rapid obiecte în 3 categorii (urgent, normal, low priority)
4. **Optimizare spațiu**: Găsește cea mai bună utilizare a spațiului disponibil

### Strategii Generale

#### 1. Identifică Pattern-ul

- **Doi pointeri opuși**: Pentru palindroame, sume țintă
- **Slow & Fast**: Pentru eliminare duplicate, detectare cicluri
- **Trei pointeri**: Pentru sortare, partiționare

#### 2. Gândește-te la Invariant

- Ce rămâne adevărat la fiecare pas?
- Ce parte a array-ului este deja procesată corect?

#### 3. Optimizează Mutarea Pointerilor

- Mută pointerul care oferă cel mai puțin progres
- Evită mutări inutile

## 🎯 Concepte Cheie

1. **Combinare concepte**: Aplică multiple tehnici two pointers simultan
2. **Optimizare**: Găsește cea mai eficientă mișcare a pointerilor
3. **Invariant**: Menține proprietăți adevărate la fiecare pas
4. **Pattern recognition**: Identifică tipul de problemă și aplică strategia corectă

## 📝 Exemple Practice

```java
// Găsește triplet cu sumă țintă
public static int three_sum_target(int[] arr, int n, int target) {
    // Sortează array-ul mai întâi
    qsort(arr, n, sizeof(int), compare);
    
    for (int i = 0; i < n - 2; i++) {
        int stanga = i + 1;
        int dreapta = n - 1;
        
        while (stanga < dreapta) {
            int suma = arr[i] + arr[stanga] + arr[dreapta];
            
            if (suma == target) {
                return 1;  // Găsit
            } else if (suma < target) {
                stanga++;
            } else {
                dreapta--;
            }
        }
    }
    
    return 0;  // Nu s-a găsit
}
```

## 🔗 Legături

- Concepte anterioare: Two Pointers - Validare Palindrom (Day 14)
- Concepte următoare: Sliding Window - Introducere (Day 16)

## 💻 Probleme LeetCode

- [Container With Most Water](https://leetcode.com/problems/container-with-most-water/)
- [Trapping Rain Water](https://leetcode.com/problems/trapping-rain-water/)
- [Sort Colors](https://leetcode.com/problems/sort-colors/)
