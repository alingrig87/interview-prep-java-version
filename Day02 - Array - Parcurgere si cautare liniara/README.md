# Day 02 - Arrays: Parcurgere și Căutare Liniară

## 📚 Teorie

### Parcurgere Liniară

**Parcurgerea liniară** (linear traversal) înseamnă să vizitezi fiecare element al array-ului o dată, de la început până la sfârșit.

### Analogie din Viața Reală

Imaginează-ți că cauți o **cheie într-un sertar**:
- Deschizi primul compartiment
- Verifici dacă cheia este acolo
- Dacă nu, treci la următorul
- Continui până găsești cheia sau până verifici toate compartimentele

### Parcurgere cu For Loop

#### Cu Array Primitive

```java
int[] arr = {10, 20, 30, 40, 50};

// Parcurgere de la început la sfârșit
for (int i = 0; i < arr.length; i++) {
    System.out.print(arr[i] + " ");
}
// Output: 10 20 30 40 50

// Enhanced for loop
for (int num : arr) {
    System.out.print(num + " ");
}
```

#### Cu ArrayList (Java Collections)

```java
import java.util.ArrayList;

ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 30, 40, 50));

// Parcurgere cu index
for (int i = 0; i < list.size(); i++) {
    System.out.print(list.get(i) + " ");
}

// Enhanced for loop
for (Integer num : list) {
    System.out.print(num + " ");
}

// Cu iterator
Iterator<Integer> it = list.iterator();
while (it.hasNext()) {
    System.out.print(it.next() + " ");
}
```

### Căutare Liniară (Linear Search)

**Căutarea liniară** este cel mai simplu algoritm de căutare: verifici fiecare element până găsești cel căutat.

### Algoritm

#### Cu Array Primitive

```java
public static int cautareLinara(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] == target) {
            return i;  // Găsit la poziția i
        }
    }
    return -1;  // Nu s-a găsit
}
```

#### Cu ArrayList

```java
public static int cautareLinara(ArrayList<Integer> list, int target) {
    for (int i = 0; i < list.size(); i++) {
        if (list.get(i) == target) {
            return i;
        }
    }
    return -1;
}

// Sau folosind indexOf (metodă built-in)
int index = list.indexOf(target);  // Returnează -1 dacă nu există
```

### Complexitate

- **Timp**: O(n) - în cel mai rău caz verifici toate elementele
- **Spațiu**: O(1) - nu folosești memorie suplimentară

### Exemple din Viața Reală

1. **Căutare nume în agenda telefonică**: Parcurgi lista până găsești numele
2. **Verificare prețuri în magazin**: Parcurgi rafturile până găsești produsul dorit
3. **Căutare email în inbox**: Parcurgi emailurile până găsești cel căutat
4. **Verificare prezență la școală**: Parcurgi lista de elevi până găsești numele

### Când să Folosești Căutarea Liniară

✅ **Folosește când**:
- Array-ul este mic
- Array-ul nu este sortat
- Cauți o singură dată
- Nu ai nevoie de performanță maximă

❌ **Evită când**:
- Array-ul este foarte mare și sortat (folosește binary search)
- Cauți de multe ori (folosește hash table)

### Variante de Parcurgere

#### Parcurgere Inversă

```java
// Cu array primitive
for (int i = arr.length - 1; i >= 0; i--) {
    System.out.print(arr[i] + " ");
}

// Cu ArrayList - folosind Collections.reverse() sau manual
Collections.reverse(list);
for (Integer num : list) {
    System.out.print(num + " ");
}
```

#### Parcurgere cu Condiție

```java
// Doar elemente pozitive
for (int i = 0; i < arr.length; i++) {
    if (arr[i] > 0) {
        System.out.print(arr[i] + " ");
    }
}

// Cu stream API (Java 8+)
list.stream()
    .filter(n -> n > 0)
    .forEach(n -> System.out.print(n + " "));
```

## 🎯 Concepte Cheie

1. **Parcurgere**: Vizitarea fiecărui element o dată
2. **Căutare liniară**: Verificare secvențială până la găsire
3. **Complexitate O(n)**: Timp proporțional cu numărul de elemente
4. **Return -1**: Convenție pentru "nu s-a găsit"

## 📝 Exemple Practice

#### Găsire Primul Element Par

```java
// Cu array primitive
public static int gasestePar(int[] arr) {
    for (int i = 0; i < arr.length; i++) {
        if (arr[i] % 2 == 0) {
            return i;
        }
    }
    return -1;
}

// Numără elementele mai mari decât o valoare
public static int numara_mai_mari(int[] arr, int n, int valoare) {
    int count = 0;
    for (int i = 0; i < n; i++) {
        if (arr[i] > valoare) {
            count++;
        }
    }
    return count;
}
```

## 🔗 Legături

- Concepte anterioare: Introducere și Accesare (Day 01)
- Concepte următoare: Inserare și Ștergere (Day 03)

## 💻 Probleme LeetCode

- [Linear Search](https://leetcode.com/tag/array/)
- [Find All Numbers Disappeared in an Array](https://leetcode.com/problems/find-all-numbers-disappeared-in-an-array/)
- [Find the Duplicate Number](https://leetcode.com/problems/find-the-duplicate-number/)

