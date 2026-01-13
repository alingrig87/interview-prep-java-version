public class Exercises {

/*
 * Day 91 - BST: Introducere și Proprietăți
  
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în funcțiile corespunzătoare
 * - Nu uita să incluzi bibliotecile necesare
 * - Testează codul cu input-uri diferite
 */

class TreeNode {
    int data;
    TreeNode left;
    TreeNode right;
};

/* ============================================
 * EXERCIȚIU 1: Creare BST Simplu
 * ============================================
 * 
 * Scrie o funcție care creează un BST simplu cu câteva noduri.
 * 
 * HINT: BST = left < root < right pentru fiecare nod
 * HINT: Creează noduri și conectează-le respectând proprietatea BST
 * 
 * Exemplu:
 * Input: valori = [5, 3, 7, 2, 4, 6, 8]
 * Output: BST construit
 */
    public static void exercitiu1() {
        // TODO: Scrie funcția createBST
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 2: Verificare Proprietăți BST
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un tree respectă toate proprietățile BST.
 * 
 * HINT: Verifică: left < root < right
 * HINT: Verifică recursiv cu limite min și max
 * 
 * Exemplu:
 * Input: Tree
 * Output: 1 (este BST) sau 0 (nu este BST)
 */
    public static void exercitiu2() {
        // TODO: Scrie funcția verifyBSTProperties
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 3: Proprietăți BST - Inorder Sortat
 * ============================================
 * 
 * Scrie o funcție care verifică dacă inorder traversal produce elemente sortate.
 * 
 * HINT: În BST, inorder produce elemente în ordine crescătoare
 * HINT: Parcurge în inorder și verifică dacă sunt sortate
 * 
 * Exemplu:
 * Input: BST
 * Output: 1 (inorder este sortat) sau 0
 */
    public static void exercitiu3() {
        // TODO: Scrie funcția verifyInorderSorted
        // TODO: Testează funcția
}

/* ============================================
 * EXERCIȚIU 4: Găsire Min și Max în BST
 * ============================================
 * 
 * Scrie funcții care găsesc elementul minim și maxim într-un BST.
 * 
 * HINT: Min = mergi la stânga cât poți
 * HINT: Max = mergi la dreapta cât poți
 * 
 * Exemplu:
 * Input: BST
 * Output: Min și max elemente
 */
    public static void exercitiu4() {
        // TODO: Scrie funcțiile findMin și findMax
        // TODO: Testează funcțiile
}

/* ============================================
 * EXERCIȚIU 5: Proprietăți BST - Unicitate
 * ============================================
 * 
 * Scrie o funcție care verifică dacă un BST permite duplicate
 * sau dacă toate elementele sunt unice.
 * 
 * HINT: BST strict = fără duplicate (left < root < right)
 * HINT: BST cu duplicate = left <= root < right sau left < root <= right
 * 
 * Exemplu:
 * Input: BST
 * Output: Tipul BST (strict sau cu duplicate)
 */
    public static void exercitiu5() {
        // TODO: Scrie funcția checkUniqueness
        // TODO: Testează funcția
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 91 - BST: Introducere și Proprietăți ===\n\n");
    
    System.out.println("Exercițiu 1: Creare BST Simplu\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Verificare Proprietăți BST\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Proprietăți BST - Inorder Sortat\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Găsire Min și Max în BST\n");
    exercitiu4();
    System.out.println("\n");
    
    System.out.println("Exercițiu 5: Proprietăți BST - Unicitate\n");
    exercitiu5();
    System.out.println("\n");
    
    
}
}
