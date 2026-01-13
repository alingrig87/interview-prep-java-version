/*
 * Day 61 - Hash Table: Introducere Concept Hash
 * 
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în metodele corespunzătoare
 * - Poți folosi fie implementarea de la zero (HashTable.java), fie java.util.HashMap
 * - Testează codul cu input-uri diferite
 */

import java.util.HashMap;

public class Exercises {

/* ============================================
 * EXERCIȚIU 1: Funcție Hash Simplă
 * ============================================
 * 
 * Scrie o funcție hash simplă care mapează o cheie întreagă
 * la un index în tabelă.
 * 
 * HINT: Folosește modulo: hash(key) = key % TABLE_SIZE
 * 
 * Exemplu:
 * Input: key = 123, TABLE_SIZE = 100
 * Output: 23
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția hash simplă (modulo)
        // TODO: Testează funcția cu diferite chei
        // Exemplu: hash(123, 100) = 23
    }

/* ============================================
 * EXERCIȚIU 2: Funcție Hash pentru String-uri
 * ============================================
 * 
 * Scrie o funcție hash care mapează un string la un index.
 * 
 * HINT: Sumă caracterele sau folosește djb2 hash
 * HINT: hash = ((hash << 5) + hash) + char pentru fiecare caracter
 * 
 * Exemplu:
 * Input: "hello"
 * Output: index în tabelă
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția hash pentru string-uri (djb2 sau sumă caractere)
        // TODO: Testează funcția cu diferite string-uri
        // Exemplu: hash("hello") = index
    }

/* ============================================
 * EXERCIȚIU 3: Inițializare Hash Table
 * ============================================
 * 
 * Scrie o funcție care inițializează un hash table gol.
 * 
 * HINT: Setează toate bucket-urile la NULL
 * 
 * Exemplu:
 * Input: hash table
 * Output: hash table inițializat
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția initHashTable
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Inserare în Hash Table
 * ============================================
 * 
 * Scrie o funcție care inserează o pereche (key, value) în hash table.
 * 
 * HINT: Calculează index folosind funcția hash
 * HINT: Creează un nod nou și îl adaugă la începutul listei din bucket
 * 
 * Exemplu:
 * Input: key = 5, value = 10
 * Output: Pereche inserată în hash table
 */
    public static void exercitiu4() {
        // TODO: Scrie funcția insert
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 5: Căutare în Hash Table
 * ============================================
 * 
 * Scrie o funcție care caută o valoare după cheie în hash table.
 * 
 * HINT: Calculează index folosind funcția hash
 * HINT: Parcurge lista din bucket și caută cheia
 * 
 * Exemplu:
 * Input: key = 5
 * Output: value = 10 (dacă există)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția search
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 61 - Hash Table: Introducere Concept Hash ===\n\n");
    
    System.out.println("Exercițiu 1: Funcție Hash Simplă\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Funcție Hash pentru String-uri\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Inițializare Hash Table\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Inserare în Hash Table\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Căutare în Hash Table\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
