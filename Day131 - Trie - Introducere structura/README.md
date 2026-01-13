# Day 131 - Trie: Introducere Structură

## 📚 Teorie

### Ce este un Trie?

Un **Trie** (prefix tree) este o structură de date arborescentă folosită pentru stocarea eficientă a string-urilor.

### Analogie din Viața Reală

Imaginează-ți un **dicționar digital**:
- Fiecare nod reprezintă un caracter
- Path-ul de la root la un nod formează un prefix
- Rezultatul: căutare rapidă O(m) unde m = lungime string

### Structură Nod - Implementare de la Zero

```java
private static final int ALPHABET_SIZE = 26;

class TrieNode {
    TrieNode children[ALPHABET_SIZE];
    int is_end_of_word;  // 1 dacă este sfârșit de cuvânt
    int count;  // Număr de cuvinte care trec prin acest nod
};
```

### Proprietăți

- **Prefix sharing**: Cuvintele cu același prefix împărtășesc noduri
- **Căutare rapidă**: O(m) pentru căutare
- **Eficient spațiu**: Pentru multe cuvinte cu prefixe comune
- **Autocomplete**: Natural pentru autocomplete

### Avantaje

- ✅ Căutare O(m) - unde m = lungime string
- ✅ Eficient pentru prefixe comune
- ✅ Natural pentru autocomplete
- ✅ Suportă prefix search

### Dezavantaje

- ❌ Consumă memorie (26 copii per nod pentru alfabet englezesc)
- ❌ Poate fi ineficient pentru string-uri scurte și rare

### Exemple din Viața Reală

1. **Dicționar digital**: Căutare rapidă
2. **Autocomplete**: Sugestii în timp real
3. **Spell checker**: Verificare ortografie
4. **IP routing**: Routing în rețele

## 🎯 Concepte Cheie

1. **Prefix tree**: Structură bazată pe prefixe
2. **O(m) căutare**: Rapid pentru string-uri
3. **Prefix sharing**: Eficient spațiu
4. **Autocomplete**: Natural pentru sugestii

## 📝 Exemple Practice

```java
// Creează un nod nou
TrieNode creare_nod() {
    TrieNode nod = (TrieNode)new Node());
    nod.is_end_of_word = 0;
    nod.count = 0;
    
    for (int i = 0; i < ALPHABET_SIZE; i++) {
        nod.children[i] = null;
    }
    
    return nod;
}
```

## 🔗 Legături

- Concepte anterioare: Heap - Probleme Complexe (Day 130)
- Concepte următoare: Trie - Implementare Nod (Day 132)

## 💻 Probleme LeetCode

- [Trie Tag](https://leetcode.com/tag/trie/)
