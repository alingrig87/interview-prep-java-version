# Interview Prep - Java Version

## 📚 Despre Proiect

Acest proiect conține un plan complet de pregătire pentru interviuri tehnice în **Java**, acoperind toate structurile de date și algoritmii esențiali.

## 🎯 Obiective

- ✅ Implementare de la zero a structurilor de date fundamentale
- ✅ Explicații detaliate despre Java Collections Framework
- ✅ 200 de zile de exerciții practice
- ✅ Probleme LeetCode cu soluții în Java
- ✅ Teorie completă cu exemple practice

## 📦 Structura Proiectului

```
interview-prep-java-version/
├── src/
│   └── main/
│       └── java/
│           ├── collections/          # Teorie și implementări Collections
│           ├── datastructures/       # Structuri de date implementate de la zero
│           │   ├── array/
│           │   ├── linkedlist/
│           │   ├── stack/
│           │   ├── queue/
│           │   ├── hashtable/
│           │   ├── tree/
│           │   └── ...
│           └── exercises/           # Exerciții pentru fiecare zi
│               ├── day01/
│               ├── day02/
│               └── ...
├── Day01 - Array - Introducere si accesare elemente/
├── Day02 - Array - Parcurgere si cautare liniara/
└── ...
```

## 🚀 Java Collections Framework

### Overview

Java Collections Framework este un set de interfețe și clase care oferă implementări pentru structuri de date comune. Este parte din `java.util` package.

### Ierarhia Principală

```
Collection (Interface)
├── List (Interface)
│   ├── ArrayList (Implementare)
│   ├── LinkedList (Implementare)
│   └── Vector (Implementare - legacy)
├── Set (Interface)
│   ├── HashSet (Implementare)
│   ├── TreeSet (Implementare)
│   └── LinkedHashSet (Implementare)
└── Queue (Interface)
    ├── PriorityQueue (Implementare)
    └── Deque (Interface)
        └── ArrayDeque (Implementare)

Map (Interface - nu extinde Collection)
├── HashMap (Implementare)
├── TreeMap (Implementare)
└── LinkedHashMap (Implementare)
```

### List Interface

**ArrayList** - Array dinamic
- ✅ Accesare rapidă O(1)
- ✅ Inserare/ștergere la sfârșit O(1) amortizat
- ❌ Inserare/ștergere la început/mijloc O(n)

**LinkedList** - Listă dublă legată
- ✅ Inserare/ștergere O(1) dacă ai pointer
- ✅ Nu necesită realocare memorie
- ❌ Accesare O(n)
- ❌ Memorie suplimentară pentru pointeri

### Set Interface

**HashSet** - Hash table
- ✅ Operații O(1) în medie
- ✅ Nu permite duplicate
- ❌ Ordinea nu este garantată

**TreeSet** - Red-Black Tree
- ✅ Elemente sortate
- ✅ Operații O(log n)
- ❌ Mai lent decât HashSet

**LinkedHashSet** - Hash table + LinkedList
- ✅ Păstrează ordinea inserării
- ✅ Operații O(1) în medie

### Map Interface

**HashMap** - Hash table
- ✅ Operații O(1) în medie
- ✅ Chei unice
- ❌ Ordinea nu este garantată

**TreeMap** - Red-Black Tree
- ✅ Chei sortate
- ✅ Operații O(log n)

**LinkedHashMap** - Hash table + LinkedList
- ✅ Păstrează ordinea inserării

### Queue Interface

**PriorityQueue** - Heap
- ✅ Element cu prioritate maximă/minimă O(1)
- ✅ Inserare/ștergere O(log n)

**ArrayDeque** - Array circular
- ✅ Operații O(1) la ambele capete
- ✅ Mai rapid decât Stack și LinkedList pentru Queue

## 📖 Cum să Folosești Acest Proiect

1. **Începe cu Day 01** - Arrays și concepte de bază
2. **Citește teoria** din README-ul fiecărei zile
3. **Implementează exercițiile** în fișierul `Exercises.java`
4. **Compară cu soluțiile** din `Solution.java` (dacă există)
5. **Rezolvă problemele LeetCode** din `leetcode.md`

## 🛠️ Cerințe

- Java 11 sau mai nou
- IDE (IntelliJ IDEA, Eclipse, VS Code)
- LeetCode account (opțional, pentru probleme practice)

## 📝 Note

- Toate structurile de date sunt implementate **de la zero** pentru înțelegere
- Folosim și **Java Collections** pentru comparație și practică
- Fiecare zi include **teorie**, **exerciții practice** și **probleme LeetCode**

## 🎓 Progresie Recomandată

- **Zilele 1-50**: Arrays, Linked Lists, Stack, Queue (Bazele)
- **Zilele 51-100**: Hash Tables, Trees, BST (Intermediar)
- **Zilele 101-150**: Graphs, Heap, Trie, Recursion (Avansat)
- **Zilele 151-200**: DP, Greedy, Backtracking, Interviuri (Expert)

---

**Baftă la pregătire! 💪**

