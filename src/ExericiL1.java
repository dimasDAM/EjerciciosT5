import java.util.ArrayList;
import java.util.Scanner;

public class ExericiL1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> valors = new ArrayList<>();
        ArrayList<Integer> par = new ArrayList<>();
        ArrayList<Integer> impar = new ArrayList<>();

        int resposta = 0;
        int suma = 0;
        int eliminar = 0;

        while (resposta >= 0) {// a) Demana valors enters a l'usuari fins que escriga un valor negatiu.
            System.out.println("Introduixca numero:  ");
            resposta = sc.nextInt();
            sc.nextLine();

            valors.add(resposta);// Guarda'ls en una llista.

        }

        for (int v : valors) {
            System.out.println(v); // b) Mostra la llista completa.
            suma += v; // suma total.

            if (v % 2 == 0) {
                par.add(v);
            } else {
                impar.add(v);
            }
        }

        // ====== SALIDA POR PANTALLA =======

        System.out.println("El total del llistat es:  " + suma + "\n"); // c) Mostra quants valors hi ha.

        System.out.println("El Llistat te: " + valors.size() + " elements\n"); // c) Mostra la suma total.

        System.out.println("Son pares: " + par + "\n"); // d) Mostra només els valors parells.

        System.out.println("Son impares: " + impar + "\n"); // e) Mostra només els valors imparells.

        do {
            System.out.print("Introduixca una posicio del llistat per eliminar: "); // f) Permet a l'usuari demanar una
                                                                                    // posició (es demanarà fins que
                                                                                    // trie una correcta) i elimina el
                                                                                    // valor del llistat en eixa
                                                                                    // posició.
            eliminar = sc.nextInt();
            sc.nextLine();
            valors.remove(eliminar);
        } while (eliminar < 0 || eliminar >= valors.size());

        System.out.println(valors);
        sc.close();
    }

}
