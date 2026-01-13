# Day 61 - Hash Table: Introducere Concept Hash

## 📚 Teorie

### Java Collections Framework - Stack

Java oferă `java.util.Stack` care extinde `Vector`:

```java
import java.util.Stack;

Stack<Integer> stack = new Stack<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```

**Notă**: `java.util.Stack` este considerat legacy. Pentru producție, se recomandă `ArrayDeque`:

```java
import java.util.ArrayDeque;

ArrayDeque<Integer> stack = new ArrayDeque<>();
stack.push(10);
stack.push(20);
int top = stack.pop();  // 20
```


### Ce este o Hash Table?

O **Hash Table** (tabelă hash) este o structură de date care stochează perechi cheie-valoare și permite acces rapid O(1) în medie prin folosirea unei funcții hash.

### Analogie din Viața Reală

Imaginează-ți un **catalog de bibliotecă**:
- Fiecare carte are un număr unic (cheia)
- Numărul te duce direct la raftul unde este cartea (valoarea)
- Nu trebuie să cauți prin toate cărțile - acces direct
- Rezultatul: găsire rapidă a oricărei cărți

### Funcție Hash

O **funcție hash** transformă o cheie într-un index în tabelă.

```java
public static int hash_function(int key, int table_size) {
    return key % table_size;
}
```

### Caracteristici

- **Acces rapid**: O(1) în medie pentru inserare, căutare, ștergere
- **Funcție hash**: Transformă cheia în index
- **Coliziuni**: Două chei pot avea același hash (trebuie rezolvate)
- **Load factor**: Raportul între numărul de elemente și dimensiunea tabelului

### Exemple din Viața Reală

1. **Dicționar**: Cuvânt (cheie) → definiție (valoare)
2. **Agenda telefonică**: Nume (cheie) → număr telefon (valoare)
3. **Cache**: URL (cheie) → conținut (valoare)
4. **Database index**: ID (cheie) → înregistrare (valoare)

### Avantaje

- ✅ Acces foarte rapid O(1) în medie
- ✅ Eficient pentru multe operații
- ✅ Flexibil pentru diverse tipuri de chei
- ✅ Scalabil

### Dezavantaje

- ❌ Coliziuni (trebuie gestionate)
- ❌ Worst case O(n) dacă toate cheile colidează
- ❌ Nu menține ordinea
- ❌ Memorie suplimentară

### Când să Folosești Hash Table

✅ **Folosește când**:
- Ai nevoie de acces rapid O(1)
- Căutare frecventă
- Nu ai nevoie de ordine
- Mapping cheie-valoare

❌ **Evită când**:
- Ai nevoie de ordine sortată
- Worst case O(n) este inacceptabil
- Memoria este foarte limitată

## 🎯 Concepte Cheie

1. **Funcție hash**: Transformă cheia în index
2. **Coliziuni**: Două chei cu același hash
3. **Load factor**: Măsură a ocupării tabelului
4. **O(1) mediu**: Performanță excelentă în practică

## 📝 Exemple Practice

```java
// Funcție hash simplă pentru string-uri
public static int hash_string(char* key, int table_size) {
    int hash = 0;
    for (int i = 0; key[i] != '\0'; i++) {
        hash = (hash * 31 + key[i]) % table_size;
    }
    return hash;
}
```

## 🔗 Legături

- Concepte anterioare: Recapitulare Stack și Queue (Day 60)
- Concepte următoare: Hash Table - Funcții Hash (Day 62)

## 💻 Probleme LeetCode

- [Design HashMap](https://leetcode.com/problems/design-hashmap/)
- [Design HashSet](https://leetcode.com/problems/design-hashset/)
