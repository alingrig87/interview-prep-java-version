/*
 * Day 03 - Arrays: Inserare și Ștergere Elemente
 * 
 * INSTRUCȚIUNI:
 * - Scrie codul pentru fiecare exercițiu în metodele corespunzătoare
 * - Poți folosi fie array-uri Java primitive, fie ArrayList din Collections
 * - Testează codul cu input-uri diferite
 */

import java.util.ArrayList;
import java.util.Arrays;

public class Exercises {

/* ============================================
 * EXERCIȚIU 1: Inserare la Început
 * ============================================
 * 
 * Scrie o funcție care inserează un element la începutul unui array.
 * Toate elementele existente trebuie să fie mutate cu o poziție la dreapta.
 * 
 * HINT: Parcurge array-ul de la sfârșit la început
 * HINT: Mută fiecare element cu o poziție la dreapta
 * HINT: Inserează noul element la poziția 0
 * 
 * Exemplu:
 * Input: arr = [2, 3, 4, 5], n = 4, element = 1
 * Output: arr = [1, 2, 3, 4, 5], n = 5
 */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care inserează la început
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 2: Inserare la Sfârșit
 * ============================================
 * 
 * Scrie o funcție care inserează un element la sfârșitul unui array.
 * 
 * HINT: Adaugă elementul direct la poziția n (după ultimul element)
 * HINT: Incrementează dimensiunea array-ului
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4], n = 4, element = 5
 * Output: arr = [1, 2, 3, 4, 5], n = 5
 */
    public static void exercitiu2() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care inserează la sfârșit
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 3: Inserare la Poziție Specifică
 * ============================================
 * 
 * Scrie o funcție care inserează un element la o poziție specifică în array.
 * 
 * HINT: Verifică dacă poziția este validă (0 <= pos <= n)
 * HINT: Mută toate elementele de la poziția pos la dreapta
 * HINT: Inserează noul element la poziția pos
 * 
 * Exemplu:
 * Input: arr = [1, 2, 4, 5], n = 4, pos = 2, element = 3
 * Output: arr = [1, 2, 3, 4, 5], n = 5
 */
    public static void exercitiu3() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care inserează la poziție specifică
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 4: Ștergere Element la Poziție
 * ============================================
 * 
 * Scrie o funcție care șterge un element de la o poziție specifică.
 * Toate elementele de după trebuie mutate cu o poziție la stânga.
 * 
 * HINT: Verifică dacă poziția este validă (0 <= pos < n)
 * HINT: Mută toate elementele de la poziția pos+1 la stânga
 * HINT: Decrementează dimensiunea array-ului
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 4, 5], n = 5, pos = 2
 * Output: arr = [1, 2, 4, 5], n = 4
 */
    public static void exercitiu4() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care șterge la poziție specifică
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * EXERCIȚIU 5: Ștergere Element după Valoare
 * ============================================
 * 
 * Scrie o funcție care șterge prima apariție a unui element cu o valoare dată.
 * 
 * HINT: Caută elementul în array (căutare liniară)
 * HINT: Dacă îl găsești, șterge-l folosind logica de la exercițiul anterior
 * HINT: Dacă nu îl găsești, returnează un cod de eroare
 * 
 * Exemplu:
 * Input: arr = [1, 2, 3, 2, 4], n = 5, valoare = 2
 * Output: arr = [1, 3, 2, 4], n = 4 (prima apariție a lui 2 este ștearsă)
 */
    public static void exercitiu5() {
        // TODO: Declară un array de test
        // TODO: Scrie funcția care șterge după valoare
        // TODO: Apelează funcția și afișează rezultatul
}

/* ============================================
 * MAIN - Testează toate exercițiile
 * ============================================
 */
    public static void main(String[] args) {
    System.out.println("=== Day 03 - Arrays: Inserare și Ștergere Elemente ===\n\n");
    
    System.out.println("Exercițiu 1: Inserare la Început\n");
        exercitiu1();
    System.out.println("\n");
    
    System.out.println("Exercițiu 2: Inserare la Sfârșit\n");
        exercitiu2();
    System.out.println("\n");
    
    System.out.println("Exercițiu 3: Inserare la Poziție Specifică\n");
    exercitiu3();
    System.out.println("\n");
    
    System.out.println("Exercițiu 4: Ștergere Element la Poziție\n");
    exercitiu4();
    System.out.println("\n");
    
        System.out.println("Exercițiu 5: Ștergere Element după Valoare");
        exercitiu5();
        System.out.println();
    }
}
}
