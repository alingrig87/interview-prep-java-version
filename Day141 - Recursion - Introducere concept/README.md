# Day 141 - Recursion: Introducere Concept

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


### Ce este Recursiunea?

**Recursiunea** este o tehnică de programare unde o funcție se apelează pe ea însăși pentru a rezolva o problemă mai mică.

### Analogie din Viața Reală

Imaginează-ți **păpușile rusești**:
- Fiecare păpușă conține o păpușă mai mică
- Procesul se repetă până ajungi la cea mai mică
- Rezultatul: structură recursivă naturală

### Componente Cheie

1. **Base Case**: Cazul de bază care oprește recursiunea
2. **Recursive Case**: Cazul care apelează funcția recursiv
3. **Call Stack**: Stivă care ține apelurile recursive

### Exemplu Simplu

```java
public static void countdown(int n) {
    if (n <= 0) {  // Base case
        System.out.println("Blastoff!\n");
        return;
    }
    
    System.out.println("%d\n" + n);
    countdown(n - 1);  // Recursive case
}
```

### Avantaje

- ✅ Cod mai clar și concis
- ✅ Natural pentru probleme recursive
- ✅ Ușor de înțeles pentru structuri recursive
- ✅ Eficient pentru divide and conquer

### Dezavantaje

- ❌ Consumă memorie (call stack)
- ❌ Poate fi lent pentru probleme mari
- ❌ Poate cauza stack overflow
- ❌ Poate fi mai greu de debug-uit

### Exemple din Viața Reală

1. **Factorial**: n! = n * (n-1)!
2. **Fibonacci**: F(n) = F(n-1) + F(n-2)
3. **Tree traversal**: Parcurgere arbori
4. **Divide and conquer**: Probleme complexe

## 🎯 Concepte Cheie

1. **Base case**: Oprește recursiunea
2. **Recursive case**: Apelează funcția
3. **Call stack**: Ține apelurile
4. **Divide and conquer**: Natural pentru recursiune

## 📝 Exemple Practice

```java
// Sumă recursivă
public static int suma_recursiv(int n) {
    if (n <= 0) {  // Base case
        return 0;
    }
    
    return n + suma_recursiv(n - 1);  // Recursive case
}
```

## 🔗 Legături

- Concepte anterioare: Recapitulare Heap și Trie (Day 140)
- Concepte următoare: Recursion - Factorial și Fibonacci (Day 142)

## 💻 Probleme LeetCode

- [Recursion Tag](https://leetcode.com/tag/recursion/)
