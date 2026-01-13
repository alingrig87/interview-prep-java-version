# Day 145 - Recursion: Probleme Simple

## 📚 Teorie

### Probleme Simple cu Recursiune

Rezolvă probleme simple folosind recursiune.

### Analogie din Viața Reală

Imaginează-ți că **rezolvi probleme practice**:
- Aplici conceptele învățate
- Rezolvi probleme reale
- Optimizezi soluțiile
- Rezultatul: înțelegere profundă

### 1. Sumă Cifre

```java
public static int suma_cifre(int n) {
    if (n == 0) {  // Base case
        return 0;
    }
    
    return (n % 10) + suma_cifre(n / 10);  // Recursive case
}
```

### 2. Număr Cifre

```java
public static int numar_cifre(int n) {
    if (n < 10) {  // Base case
        return 1;
    }
    
    return 1 + numar_cifre(n / 10);  // Recursive case
}
```

### 3. Reverse Number

```java
public static int reverse_number(int n, int reversed) {
    if (n == 0) {  // Base case
        return reversed;
    }
    
    return reverse_number(n / 10, reversed * 10 + (n % 10));  // Recursive case
}

public static int reverse(int n) {
    return reverse_number(n, 0);
}
```

### 4. Sumă Până la N

```java
public static int suma_pana_la_n(int n) {
    if (n <= 0) {  // Base case
        return 0;
    }
    
    return n + suma_pana_la_n(n - 1);  // Recursive case
}
```

### 5. Putere

```java
public static int putere(int base, int exponent) {
    if (exponent == 0) {  // Base case
        return 1;
    }
    
    return base * putere(base, exponent - 1);  // Recursive case
}
```

### 6. GCD (Greatest Common Divisor)

```java
public static int gcd(int a, int b) {
    if (b == 0) {  // Base case
        return a;
    }
    
    return gcd(b, a % b);  // Recursive case (Euclid's algorithm)
}
```

### Complexitate

- **Sumă cifre**: O(log n)
- **Număr cifre**: O(log n)
- **Reverse**: O(log n)
- **Sumă până la n**: O(n)
- **Putere**: O(exponent)
- **GCD**: O(log min(a, b))

### Exemple din Viața Reală

1. **Sumă cifre**: Calculează suma cifrelor
2. **Reverse**: Inversează numărul
3. **GCD**: Găsește cel mai mare divizor comun

## 🎯 Concepte Cheie

1. **Base case**: Oprește recursiunea
2. **Recursive case**: Continuă recursiunea
3. **O(log n) sau O(n)**: Eficient
4. **Probleme simple**: Baza pentru probleme complexe

## 📝 Exemple Practice

```java
// Verifică dacă un număr este par recursiv
public static int este_par(int n) {
    if (n == 0) {
        return 1;  // 0 este par
    }
    if (n == 1) {
        return 0;  // 1 este impar
    }
    
    return este_par(n - 2);  // Reduce cu 2
}
```

## 🔗 Legături

- Concepte anterioare: Recursion - Base Case și Recursive Case (Day 144)
- Concepte următoare: Recursion - Arrays Suma Căutare (Day 146)

## 💻 Probleme LeetCode

- [Simple Recursion Problems](https://leetcode.com/tag/recursion/)
