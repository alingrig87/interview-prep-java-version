/*
 * Day 02 - Arrays: Parcurgere și Căutare Liniară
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
     * EXERCIȚIU 1: Parcurgere Inversă
     * ============================================
     * 
     * Scrie o metodă care afișează elementele unui array
     * în ordine inversă (de la sfârșit la început).
     * 
     * HINT: Începe de la ultimul index (n-1) și mergi până la 0
     * HINT: Folosește un loop care decrementează indexul
     * 
     * Exemplu:
     * Input: arr = [1, 2, 3, 4, 5]
     * Output: 5 4 3 2 1
     */
    public static void exercitiu1() {
        // TODO: Declară un array de test
        // TODO: Scrie metoda care afișează array-ul invers
        // TODO: Apelează metoda cu array-ul de test
    }

    /* ============================================
     * EXERCIȚIU 2: Căutare Liniară - Găsire Index
     * ============================================
     * 
     * Scrie o metodă care caută un element într-un array
     * și returnează indexul său. Dacă nu există, returnează -1.
     * 
     * HINT: Parcurge array-ul de la început
     * HINT: Compară fiecare element cu valoarea căutată
     * HINT: Dacă găsești, returnează indexul imediat
     * HINT: Dacă ajungi la sfârșit, returnează -1
     * 
     * Exemplu:
     * Input: arr = [5, 2, 8, 1, 9], target = 8
     * Output: 2 (elementul 8 este la index 2)
     */
    public static void exercitiu2() {
        // TODO: Declară un array de test și o valoare de căutat
        // TODO: Scrie metoda de căutare liniară
        // TODO: Apelează metoda și afișează rezultatul
    }

    /* ============================================
     * EXERCIȚIU 3: Verificare Existență
     * ============================================
     * 
     * Scrie o metodă care verifică dacă un element există în array.
     * Returnează true dacă există, false dacă nu există.
     * 
     * HINT: Similar cu exercițiul anterior, dar returnează boolean
     * 
     * Exemplu:
     * Input: arr = [1, 2, 3, 4, 5], target = 3
     * Output: true (există)
     * 
     * Input: arr = [1, 2, 3, 4, 5], target = 10
     * Output: false (nu există)
     */
    public static void exercitiu3() {
        // TODO: Declară un array de test și o valoare de căutat
        // TODO: Scrie metoda care verifică existența
        // TODO: Apelează metoda și afișează rezultatul
    }

    /* ============================================
     * EXERCIȚIU 4: Numărare Apariții
     * ============================================
     * 
     * Scrie o metodă care numără de câte ori apare un element în array.
     * 
     * HINT: Parcurge întreg array-ul
     * HINT: Folosește un contor care se incrementează când găsești elementul
     * 
     * Exemplu:
     * Input: arr = [1, 2, 2, 3, 2, 4], target = 2
     * Output: 3 (elementul 2 apare de 3 ori)
     */
    public static void exercitiu4() {
        // TODO: Declară un array de test și o valoare de căutat
        // TODO: Scrie metoda care numără aparițiile
        // TODO: Apelează metoda și afișează rezultatul
    }

    /* ============================================
     * EXERCIȚIU 5: Găsire Ultimul Index
     * ============================================
     * 
     * Scrie o metodă care găsește ultimul index unde apare un element.
     * Dacă elementul apare de mai multe ori, returnează ultimul index.
     * 
     * HINT: Parcurge array-ul de la sfârșit la început
     * HINT: Sau parcurge normal și actualizează indexul de fiecare dată când găsești
     * 
     * Exemplu:
     * Input: arr = [1, 2, 3, 2, 4, 2], target = 2
     * Output: 5 (ultimul 2 este la index 5)
     */
    public static void exercitiu5() {
        // TODO: Declară un array de test și o valoare de căutat
        // TODO: Scrie metoda care găsește ultimul index
        // TODO: Apelează metoda și afișează rezultatul
    }

    /* ============================================
     * MAIN - Testează toate exercițiile
     * ============================================
     */
    public static void main(String[] args) {
        System.out.println("=== Day 02 - Arrays: Parcurgere și Căutare Liniară ===\n");
        
        System.out.println("Exercițiu 1: Parcurgere Inversă");
        exercitiu1();
        System.out.println();
        
        System.out.println("Exercițiu 2: Căutare Liniară - Index");
        exercitiu2();
        System.out.println();
        
        System.out.println("Exercițiu 3: Verificare Existență");
        exercitiu3();
        System.out.println();
        
        System.out.println("Exercițiu 4: Numărare Apariții");
        exercitiu4();
        System.out.println();
        
        System.out.println("Exercițiu 5: Ultimul Index");
        exercitiu5();
        System.out.println();
    }
}

