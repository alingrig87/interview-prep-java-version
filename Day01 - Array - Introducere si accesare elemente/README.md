# Day 01 - Arrays: Introducere și Accesare Elemente

## 📚 Teorie

### Ce este un Array?

Un **Array** (vector) este o structură de date care stochează elemente de același tip într-o ordine secvențială în memorie. Este una dintre cele mai fundamentale structuri de date în programare.

### Analogie din Viața Reală

Imaginează-ți un **șir de cutii poștale** într-un bloc:
- Fiecare cutie are un **număr** (indicele)
- Poți accesa direct orice cutie cunoscând numărul ei
- Toate cutiile sunt aranjate una lângă alta
- Dacă știi unde începe primul element, poți calcula poziția oricărui element

### Arrays în Java

În Java, avem două moduri principale de a lucra cu arrays:

#### 1. Array-uri Primitives (Dimensiune Fixă)

```java
int[] arr = new int[10];  // Array de 10 numere întregi
int[] arr2 = {10, 20, 30, 40, 50};  // Inițializare directă
```

**Caracteristici:**
- ✅ Dimensiune fixă (nu poate crește sau scădea)
- ✅ Accesare directă O(1)
- ✅ Memorie contiguă
- ✅ Eficient în memorie (fără overhead)

#### 2. ArrayList (Java Collections Framework)

```java
import java.util.ArrayList;

ArrayList<Integer> list = new ArrayList<>();  // Dimensiune dinamică
list.add(10);
list.add(20);
list.add(30);
```

**Caracteristici:**
- ✅ Dimensiune dinamică (crește automat)
- ✅ Accesare O(1) la orice poziție
- ✅ Inserare/ștergere la sfârșit O(1) amortizat
- ❌ Inserare/ștergere la început/mijloc O(n)

### Java Collections Framework - ArrayList

**ArrayList** este implementarea dinamică a unui array în Java Collections Framework.

#### Declarare și Inițializare

```java
import java.util.ArrayList;

// Declarare
ArrayList<Integer> numbers = new ArrayList<>();

// Inițializare cu valori
ArrayList<Integer> numbers2 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));

// Cu dimensiune inițială
ArrayList<Integer> numbers3 = new ArrayList<>(10);
```

#### Operații Principale

```java
ArrayList<Integer> list = new ArrayList<>();

// Adăugare elemente
list.add(10);           // Adaugă la sfârșit O(1)
list.add(0, 5);         // Adaugă la poziția 0 O(n)
list.addAll(Arrays.asList(20, 30));  // Adaugă multiple

// Accesare elemente
int first = list.get(0);     // O(1)
int size = list.size();      // O(1)

// Modificare
list.set(0, 15);        // Schimbă elementul de la index 0 O(1)

// Ștergere
list.remove(0);         // Șterge elementul de la index 0 O(n)
list.remove(Integer.valueOf(10));  // Șterge prima apariție a valorii 10 O(n)

// Căutare
boolean exists = list.contains(20);  // O(n)
int index = list.indexOf(20);        // O(n)

// Parcurgere
for (int i = 0; i < list.size(); i++) {
    System.out.println(list.get(i));
}

// Enhanced for loop
for (Integer num : list) {
    System.out.println(num);
}
```

#### Complexitate Temporală

| Operație | Complexitate |
|----------|--------------|
| `get(index)` | O(1) |
| `set(index, element)` | O(1) |
| `add(element)` | O(1) amortizat |
| `add(index, element)` | O(n) |
| `remove(index)` | O(n) |
| `contains(element)` | O(n) |
| `indexOf(element)` | O(n) |

#### Implementare Internă

ArrayList folosește un array intern care se redimensionează automat:
- Capacitate inițială: 10 (dacă nu specifici)
- Când se umple, se creează un array nou cu 1.5x dimensiunea
- Elementele vechi sunt copiate în noul array

```java
// Exemplu intern (simplificat)
class ArrayList<T> {
    private Object[] elementData;  // Array intern
    private int size;              // Numărul de elemente
    
    public public static void add(T element) {
        if (size >= elementData.length) {
            // Redimensionare
            Object[] newArray = new Object[elementData.length * 3 / 2];
            System.arraycopy(elementData, 0, newArray, 0, size);
            elementData = newArray;
        }
        elementData[size++] = element;
    }
}
```

### Accesare Elemente - Array Primitive

```java
int[] arr = {10, 20, 30, 40, 50};

// Accesare element la poziția 0
int primul = arr[0];  // 10

// Accesare element la poziția 2
int al_treilea = arr[2];  // 30

// Modificare element
arr[1] = 25;  // Schimbă 20 în 25

// Lungime array
int lungime = arr.length;  // 5 (NU este o metodă!)
```

### Exemple din Viața Reală

1. **Lista de note la școală**: Fiecare elev are o poziție fixă în listă
2. **Calendar**: Zilele lunii sunt numerotate de la 1 la 31 (în programare de la 0 la 30)
3. **Stocul unui magazin**: Fiecare produs are un loc fix pe raft
4. **Playlist de muzică**: Fiecare melodie are o poziție în listă

### Avantaje

- ✅ Accesare foarte rapidă la orice element
- ✅ Simplu de înțeles și folosit
- ✅ Eficient în memorie (fără overhead)
- ✅ Cache-friendly (elementele sunt aproape în memorie)

### Dezavantaje

- ❌ Dimensiune fixă (trebuie să știi dimensiunea la început)
- ❌ Inserare/ștergere costisitoare (trebuie să muți elemente)
- ❌ Nu poate crește sau scădea dinamic

## 🎯 Concepte Cheie

1. **Indice**: Poziția unui element în array (începe de la 0)
2. **Dimensiune**: Numărul total de elemente
3. **Accesare**: `arr[index]` - obține elementul la poziția index
4. **Modificare**: `arr[index] = valoare` - schimbă elementul

## 📝 Exemple Practice

### Cu Array Primitive

```java
// Declarare și inițializare
int[] note = {10, 9, 8, 7, 6};

// Accesare și afișare
System.out.println("Prima notă: " + note[0]);  // 10
System.out.println("Ultima notă: " + note[note.length - 1]);  // 6

// Calculare medie
int suma = 0;
for (int i = 0; i < note.length; i++) {
    suma += note[i];
}
double medie = (double) suma / note.length;
System.out.println("Media: " + medie);
```

### Cu ArrayList

```java
import java.util.ArrayList;
import java.util.Arrays;

// Declarare și inițializare
ArrayList<Integer> note = new ArrayList<>(Arrays.asList(10, 9, 8, 7, 6));

// Accesare și afișare
System.out.println("Prima notă: " + note.get(0));  // 10
System.out.println("Ultima notă: " + note.get(note.size() - 1));  // 6

// Calculare medie
int suma = 0;
for (int i = 0; i < note.size(); i++) {
    suma += note.get(i);
}
double medie = (double) suma / note.size();
System.out.println("Media: " + medie);

// Sau cu enhanced for loop
suma = 0;
for (Integer nota : note) {
    suma += nota;
}
medie = (double) suma / note.size();
```

### Comparație Array vs ArrayList

```java
// Array - dimensiune fixă
int[] arr = new int[5];  // Trebuie să știi dimensiunea
arr[0] = 10;
// arr[5] = 20;  // ArrayIndexOutOfBoundsException!

// ArrayList - dimensiune dinamică
ArrayList<Integer> list = new ArrayList<>();
list.add(10);
list.add(20);  // Se extinde automat
list.add(30);
// Poate crește la infinit (până la limita memoriei)
```

## 🔗 Legături

- Concepte următoare: Parcurgere și Căutare Liniară (Day 02)

## 💻 Probleme LeetCode

- [Array Tag](https://leetcode.com/tag/array/)
- [Two Sum](https://leetcode.com/problems/two-sum/)
- [Best Time to Buy and Sell Stock](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/)
