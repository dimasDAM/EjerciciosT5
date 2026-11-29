import java.util.Scanner;
import java.util.ArrayList;

public class exerciciV3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String paraules[] = new String[10];
        ArrayList<String> repetidas = new ArrayList<>();

        // recollim paraula
        for (int i = 0; i < paraules.length; i++) {
            System.out.print("Introduixca paraula:    ");
            paraules[i] = sc.nextLine();
        }
        // mostrem paraules
        for (String paraula : paraules) {
            System.out.println(paraula);
        }

        // comparamos cada palabra con todas las palabras (con el for j) con la
        // siguiente.
        for (int i = 0; i < paraules.length; i++) {
            for (int j = i + 1; j < paraules.length; j++) {
                if (paraules[j].equals(paraules[i]) && !repetidas.contains(paraules[j])) {
                    repetidas.add(paraules[j]);
                }
            }
        }
        System.out.println("Las palabras que se repiten son " + repetidas);
        sc.close();
    }

}
