# Probleme LeetCode - Day 56: Queue - BFS Level Order Traversal

## 🎯 Problema Recomandată: Average of Levels in Binary Tree (LeetCode 637)

### 📖 Descrierea Problemei
Calculează media valorilor nodurilor pentru fiecare nivel al unui arbore binar.

**Exemplu:**
- Input: `root = [3,9,20,null,null,15,7]`
- Output: `[3.0, 14.5, 11.0]` (media nivelului 0: 3, nivel 1: (9+20)/2=14.5, nivel 2: (15+7)/2=11)

### 🌍 Paralele cu Viața Reală

**Analogia: Calcul medie salarii pe departamente**

Ai o companie organizată ierarhic (arbore) și vrei să calculezi salariul mediu pentru fiecare nivel ierarhic (departament).

**Cum ai rezolva problema reală:**
1. Ai compania: CEO (nivel 0), Manageri (nivel 1), Angajați (nivel 2)
2. Folosești BFS pentru a parcurge nivel cu nivel:
   - Pentru fiecare nivel, calculezi suma salariilor
   - Media = suma / numărul de angajați pe nivel
3. Rezultat: lista de medii pe nivel

**Exemplu concret:**
- Arbore: 3 (CEO)
         / \
        9   20 (Manageri)
           /  \
          15   7 (Angajați)
- Nivel 0: media = 3/1 = 3.0
- Nivel 1: media = (9+20)/2 = 14.5
- Nivel 2: media = (15+7)/2 = 11.0

### 💡 Hinturi pentru Cod

1. **Folosește BFS cu Queue**:
   - Similar cu Level Order Traversal
   - Pentru fiecare nivel, calculează suma și numărul de noduri
   - Media = suma / număr noduri
   - Adaugă media la rezultat

**Complexitate:** O(n) timp, O(n) spațiu

---

## 🎯 Problema Suplimentară: Find Largest Value in Each Tree Row (LeetCode 515)

### 📖 Descrierea Problemei
Găsește valoarea maximă pentru fiecare nivel al unui arbore binar.

**Exemplu:**
- Input: `root = [1,3,2,5,3,null,9]`
- Output: `[1,3,9]` (maximul nivelului 0: 1, nivel 1: 3, nivel 2: 9)

### 🌍 Paralele cu Viața Reală

**Analogia: Găsire salariul maxim pe departamente**

Ai o companie organizată ierarhic și vrei să găsești salariul maxim pentru fiecare nivel ierarhic.

**Cum ai rezolva problema reală:**
1. Similar cu problema anterioară, dar în loc de medie, cauți maximul
2. Folosești BFS și pentru fiecare nivel, ții minte valoarea maximă

### 💡 Hinturi pentru Cod

1. **Folosește BFS cu Queue**:
   - Similar cu Level Order Traversal
   - Pentru fiecare nivel, găsește valoarea maximă
   - Adaugă maximul la rezultat

**Complexitate:** O(n) timp, O(n) spațiu
