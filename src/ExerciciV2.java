import java.util.Scanner;

public class ExerciciV2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        System.out.print("Introduixca la grandaria el vector: ");
        n = sc.nextInt();
        sc.nextLine();

        // inicializamos vector a la espera de n.
        String paraules[] = new String[n];
        char vocales[] = { 'a', 'e', 'i', 'o', 'u' };
        String conVocal[] = new String[n];// OJO!! El vector debe tener un tamaño conocido, si no da fallo!!
        String paraulaGran = "";

        // Vamos añadiendo palabras en cada iteracion
        for (int i = 0; i < paraules.length; i++) {
            System.out.print("Introduixca parula:       ");
            paraules[i] = sc.nextLine();

            char letra = Character.toLowerCase(paraules[i].charAt(0));// Pasamos a minusculas la posicion 0 de la
                                                                      // palabra de la iteracion por si estuviera en
                                                                      // mayuscula y asi no da fallo.

            for (char vocal : vocales) { // OJO!! deben de ser del mismo tipo
                if (letra == vocal) {
                    conVocal[i] = paraules[i];// Copiamos a otro vector las palabras con vocales(ojo que la que no leven
                                              // vocal dara null).
                }
            }
        }
        for (int i = 0; i < conVocal.length; i++) {// muestra palabras con vocal
            if (conVocal[i] != null) {
                System.out.println(conVocal[i] + " comença per vocal");
                System.out.println();
            }
        }
        for (int i = 0; i < paraules.length; i++) {
            if (paraules[i].length() > paraulaGran.length()) {
                paraulaGran = paraules[i];
            }
        }
        System.out.println("La paraula mes gran es " + paraulaGran + " y te " + paraulaGran.length() + " caracteres.");
        sc.close();
    }
}
