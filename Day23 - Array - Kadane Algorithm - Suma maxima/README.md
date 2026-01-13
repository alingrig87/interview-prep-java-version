# Day 23 - Arrays: Kadane Algorithm - Sumă Maximă

## 📚 Teorie

### Ce este Algoritmul lui Kadane?

**Algoritmul lui Kadane** este un algoritm eficient pentru găsirea subarray-ului cu suma maximă într-un array. Funcționează în O(n) timp și O(1) spațiu.

### Analogie din Viața Reală

Imaginează-ți că ești un **investitor** și vrei să găsești perioada cu cel mai mare profit:
- Parcurgi zilnic profiturile/pierderile
- Dacă profitul cumulat devine negativ, începi o nouă perioadă (resetezi)
- Ții evidența celui mai bun profit găsit până acum
- Rezultatul: găsești rapid perioada cu profit maxim

### Algoritm

```java
public static int kadane_algorithm(int[] arr, int n) {
    int suma_maxima = arr[0];
    int suma_curenta = arr[0];
    
    for (int i = 1; i < n; i++) {
        // Alege: continuă subarray-ul curent sau începe unul nou
        suma_curenta = (suma_curenta + arr[i] > arr[i]) ? 
                       suma_curenta + arr[i] : arr[i];
        
        // Actualizează suma maximă
        if (suma_curenta > suma_maxima) {
            suma_maxima = suma_curenta;
        }
    }
    
    return suma_maxima;
}
```

### Versiune Simplificată

```java
public static int kadane_simplificat(int[] arr, int n) {
    int suma_maxima = arr[0];
    int suma_curenta = arr[0];
    
    for (int i = 1; i < n; i++) {
        suma_curenta = max(arr[i], suma_curenta + arr[i]);
        suma_maxima = max(suma_maxima, suma_curenta);
    }
    
    return suma_maxima;
}
```

### Cum Funcționează

1. **Inițializare**: Suma maximă și suma curentă = primul element
2. **Parcurgere**: Pentru fiecare element:
   - Alege: continuă subarray-ul curent SAU începe unul nou
   - Dacă suma curentă devine negativă, resetează (începe nou)
3. **Actualizare**: Actualizează suma maximă la fiecare pas
4. **Rezultat**: Suma maximă găsită

### Exemplu Pas cu Pas

```
Array: [-2, 1, -3, 4, -1, 2, 1, -5, 4]

i=0: suma_curenta=-2, suma_maxima=-2
i=1: suma_curenta=max(1, -2+1)=1, suma_maxima=1
i=2: suma_curenta=max(-3, 1-3)=-2, suma_maxima=1
i=3: suma_curenta=max(4, -2+4)=4, suma_maxima=4
i=4: suma_curenta=max(-1, 4-1)=3, suma_maxima=4
i=5: suma_curenta=max(2, 3+2)=5, suma_maxima=5
i=6: suma_curenta=max(1, 5+1)=6, suma_maxima=6 ✅
i=7: suma_curenta=max(-5, 6-5)=1, suma_maxima=6
i=8: suma_curenta=max(4, 1+4)=5, suma_maxima=6

Suma maximă = 6 (subarray [4, -1, 2, 1])
```

### Complexitate

- **Timp**: O(n) - o singură parcurgere
- **Spațiu**: O(1) - doar câteva variabile

### De Ce Funcționează?

**Intuiție**: Dacă suma unui subarray devine negativă, nu are sens să o continuăm - este mai bine să începem un subarray nou de la următorul element.

### Exemple din Viața Reală

1. **Investiții**: Găsește perioada cu cel mai mare profit
2. **Analiză vânzări**: Identifică perioada cu cele mai bune vânzări
3. **Optimizare resurse**: Găsește intervalul cu utilizare maximă
4. **Analiză performanță**: Identifică perioada cu performanță maximă

### Variante

#### Găsește Pozițiile Subarray-ului Maxim

```java
public static void kadane_cu_pozitii(int[] arr, int n, int* start, int* end, int* suma_max) {
    int suma_curenta = arr[0];
    *suma_max = arr[0];
    *start = 0;
    *end = 0;
    int temp_start = 0;
    
    for (int i = 1; i < n; i++) {
        if (suma_curenta < 0) {
            suma_curenta = arr[i];
            temp_start = i;
        } else {
            suma_curenta += arr[i];
        }
        
        if (suma_curenta > *suma_max) {
            *suma_max = suma_curenta;
            *start = temp_start;
            *end = i;
        }
    }
}
```

#### Kadane pentru Array Circular

```java
public static int kadane_circular(int[] arr, int n) {
    // Cazul 1: Subarray maxim nu este circular
    int suma_max_1 = kadane_algorithm(arr, n);
    
    // Cazul 2: Subarray maxim este circular
    // Suma totală - suma minimă a subarray-ului
    int suma_totala = 0;
    for (int i = 0; i < n; i++) {
        suma_totala += arr[i];
        arr[i] = -arr[i];  // Inversează pentru a găsi minimul
    }
    
    int suma_min = kadane_algorithm(arr, n);
    int suma_max_2 = suma_totala + suma_min;  // + pentru că am inversat
    
    // Restaurează array-ul
    for (int i = 0; i < n; i++) {
        arr[i] = -arr[i];
    }
    
    return (suma_max_1 > suma_max_2) ? suma_max_1 : suma_max_2;
}
```

## 🎯 Concepte Cheie

1. **Greedy approach**: La fiecare pas, alege cea mai bună opțiune locală
2. **Resetare**: Când suma devine negativă, resetează și începe nou
3. **O(n) complexitate**: O singură parcurgere prin array
4. **O(1) spațiu**: Nu necesită memorie suplimentară

## 📝 Exemple Practice

```java
// Kadane pentru sumă minimă (inversează logica)
public static int kadane_minim(int[] arr, int n) {
    int suma_minima = arr[0];
    int suma_curenta = arr[0];
    
    for (int i = 1; i < n; i++) {
        suma_curenta = min(arr[i], suma_curenta + arr[i]);
        suma_minima = min(suma_minima, suma_curenta);
    }
    
    return suma_minima;
}
```

## 🔗 Legături

- Concepte anterioare: Prefix Sum - Sumă Subarray (Day 22)
- Concepte următoare: Kadane Algorithm - Variante (Day 24)

## 💻 Probleme LeetCode

- [Maximum Subarray](https://leetcode.com/problems/maximum-subarray/)
- [Maximum Sum Circular Subarray](https://leetcode.com/problems/maximum-sum-circular-subarray/)
- [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)
