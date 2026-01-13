# GitHub Codespaces Setup pentru C

## 🚀 Configurare Rapidă

### 1. Deschide Repository în Codespaces

1. Mergi pe repository-ul tău pe GitHub
2. Click pe butonul verde **"Code"**
3. Selectează tab-ul **"Codespaces"**
4. Click pe **"Create codespace on main"**

### 2. Instalare Compilator GCC

În terminalul Codespaces, rulează:

```bash
sudo apt-get update
sudo apt-get install -y build-essential gdb
```

Verifică instalarea:
```bash
gcc --version
```

### 3. Structura Proiectului

```
interview-prep-c/
├── Day01-Arrays-Level1/
│   ├── README.md          # Teorie
│   ├── exercises.c        # Exerciții (comentarii + hinturi)
│   └── leetcode.md        # Problemă LeetCode
├── Day02-Arrays-Level2/
│   └── ...
└── ...
```

### 4. Compilare și Rulare

Pentru fiecare zi, poți compila și rula codul:

```bash
# Navighează la folderul zilei
cd Day01-Arrays-Level1

# Compilează (dacă ai scris cod)
gcc -o exercises exercises.c

# Rulează
./exercises
```

### 5. Debugging cu GDB

```bash
# Compilează cu simboluri de debug
gcc -g -o exercises exercises.c

# Rulează GDB
gdb ./exercises
```

### 6. Editor Recomandat

Codespaces vine cu VS Code pre-installat. Poți folosi:
- **C/C++ Extension** (deja instalat în Codespaces)
- **IntelliSense** pentru autocomplete
- **Debugging** integrat

### 7. Workflow Recomandat

1. **Citește teoria** din `README.md`
2. **Rezolvă exercițiile** din `exercises.c` (scrie codul tău)
3. **Compilează și testează** local
4. **Rezolvă problema LeetCode** din `leetcode.md`
5. **Implementează soluția** în `solution.c` (creează tu fișierul)

### 8. Sfaturi

- Folosește `printf()` pentru debugging
- Testează cu input-uri mici mai întâi
- Verifică memory leaks cu `valgrind` (dacă e instalat)
- Comentează codul pentru a înțelege mai bine

### 9. Comenzi Utile

```bash
# Verifică sintaxa (fără compilare)
gcc -fsyntax-only exercises.c

# Compilează cu warnings
gcc -Wall -Wextra -o exercises exercises.c

# Compilează cu optimizări
gcc -O2 -o exercises exercises.c
```

---

**Gata de start! Începe cu Day01! 🎯**

