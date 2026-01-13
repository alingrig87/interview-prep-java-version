# Day 62 - Hash Table: Funcții Hash

## 📚 Teorie

### Funcții Hash

O **funcție hash** bună distribuie uniform cheile în tabelă și minimizează coliziunile.

### Analogie din Viața Reală

Imaginează-ți că **distribui oameni în camere**:
- Vrei să distribui uniform (nu toți în aceeași cameră)
- Vrei să fie rapid să găsești camera corectă
- Vrei să eviți aglomerația
- Rezultatul: distribuție echilibrată și eficientă

### Proprietăți ale unei Funcții Hash Bune

1. **Deterministă**: Aceeași cheie → același hash
2. **Uniformă**: Distribuie cheile uniform
3. **Rapidă**: Calculează hash-ul rapid
4. **Minim coliziuni**: Reduce numărul de coliziuni

### Funcții Hash pentru Numere Întregi

#### 1. Division Method

```java
public static int hash_division(int key, int table_size) {
    return key % table_size;
}
```

**Avantaje**: Simplu și rapid
**Dezavantaje**: Sensibil la pattern-uri în chei

#### 2. Multiplication Method

```java
public static int hash_multiplication(int key, int table_size) {
    double A = 0.6180339887;  // (√5 - 1) / 2
    double product = key * A;
    double fractional = product - (int)product;
    return (int)(table_size * fractional);
}
```

**Avantaje**: Distribuție mai bună
**Dezavantaje**: Mai lent decât division

### Funcții Hash pentru String-uri

#### 1. Simple Hash

```java
public static int hash_string_simple(char* key, int table_size) {
    int hash = 0;
    for (int i = 0; key[i] != '\0'; i++) {
        hash += key[i];
    }
    return hash % table_size;
}
```

**Probleme**: Multe coliziuni pentru anagrame

#### 2. Polynomial Hash (djb2)

```java
public static int hash_string_polynomial(char* key, int table_size) {
    unsigned long hash = 5381;
    int c;
    
    while ((c = *key++)) {
        hash = ((hash << 5) + hash) + c;  // hash * 33 + c
    }
    
    return hash % table_size;
}
```

**Avantaje**: Distribuție bună, rapid
**Folosit**: În multe implementări practice

#### 3. FNV Hash

```java
public static int hash_string_fnv(char* key, int table_size) {
    unsigned long hash = 2166136261UL;  // FNV offset basis
    
    for (int i = 0; key[i] != '\0'; i++) {
        hash ^= key[i];
        hash *= 16777619UL;  // FNV prime
    }
    
    return hash % table_size;
}
```

**Avantaje**: Foarte bună distribuție
**Folosit**: În multe sisteme

### Funcții Hash pentru Structuri Complexe

#### Hash pentru Struct

```java
typedef struct {
    int x;
    int y;
} Point;

public static int hash_point(Point p, int table_size) {
    // Combină hash-urile componentelor
    int hash = 17;
    hash = hash * 31 + p.x;
    hash = hash * 31 + p.y;
    return hash % table_size;
}
```

### Calitatea Funcției Hash

#### Măsurarea Calității

1. **Uniformitate**: Distribuție uniformă a hash-urilor
2. **Avalanșă**: Mică schimbare în input → mare schimbare în output
3. **Non-inversabilă**: Nu poți deduce input-ul din hash
4. **Rapidă**: Calculează rapid

### Exemple din Viața Reală

1. **Division method**: Simplu pentru numere
2. **Polynomial hash**: Folosit în multe limbaje (Java, Python)
3. **FNV hash**: Folosit în sisteme de fișiere
4. **Custom hash**: Pentru structuri specifice

### Best Practices

1. **Alege dimensiunea tabelului**: Număr prim pentru division method
2. **Folosește constante bune**: 31, 5381, etc.
3. **Testează distribuția**: Verifică coliziunile
4. **Optimizează pentru cazul tău**: Ajustează pentru datele tale

## 🎯 Concepte Cheie

1. **Uniformitate**: Distribuție echilibrată
2. **Avalanșă**: Sensibilitate la schimbări
3. **Rapiditate**: Calculează eficient
4. **Minim coliziuni**: Reduce conflictele

## 📝 Exemple Practice

```java
// Verifică distribuția unei funcții hash
public static void verifica_distributie(int[] keys, int n, int table_size) {
    int distributie[table_size];
    for (int i = 0; i < table_size; i++) {
        distributie[i] = 0;
    }
    
    for (int i = 0; i < n; i++) {
        int hash = hash_function(keys[i], table_size);
        distributie[hash]++;
    }
    
    // Calculează statistici
    int min = distributie[0], max = distributie[0];
    for (int i = 1; i < table_size; i++) {
        if (distributie[i] < min) min = distributie[i];
        if (distributie[i] > max) max = distributie[i];
    }
    
    System.out.println("Distribuție: min=%d, max=%d\n" + min, max);
}
```

## 🔗 Legături

- Concepte anterioare: Hash Table - Introducere Concept Hash (Day 61)
- Concepte următoare: Hash Table - Coliziuni Chaining (Day 63)

## 💻 Probleme LeetCode

- [Design HashMap](https://leetcode.com/problems/design-hashmap/)
- [Ransom Note](https://leetcode.com/problems/ransom-note/)
