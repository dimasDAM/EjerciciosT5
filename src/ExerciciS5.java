import java.util.Scanner;
import java.util.Random;

public class ExerciciS5 {
    public static void main(String[] args) {
        String[] nombre = new String[5];
        String[] valido = new String[5];
        String[] nuevoValido = new String[5];

        Scanner sc = new Scanner(System.in);
        String alfabeto = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        Random rand = new Random();
        char letraAzar = ' ';

        for (int i = 0; i < nombre.length; i++) {
            System.out.print("Introduzca nombre: ");
            nombre[i] = sc.nextLine(); // los almacenamos (no los mostramos AUN)
        }
        for (int i = 0; i < nombre.length; i++) {
            System.out.println(nombre[i]);
        }
        for (int i = 0; i < nombre.length; i++)
            if (nombre[i].matches("^[a-zA-Z].*") && !nombre[i].contains(" ") // Empieza x letra // No contiene espacio
                    && (5 < nombre[i].length()) && (nombre[i].length() >= 12)) { // es > 5 y < 12
                valido[i] = nombre[i]; // lo almaceno como válido
            } else {
                if (!nombre[i].matches("^[a-zA-Z0-9].*")) {
                    letraAzar = alfabeto.charAt(rand.nextInt(alfabeto.length())); // elegir letra al azar
                    nuevoValido[i] = letraAzar + nombre[i].substring(1, nombre[i].length()); // creo válido cambiando
                                                                                             // 1er carácter
                    valido[i] = nuevoValido[i]; // lo almaceno como válido
                }

                while (nombre[i].length() < 5) { // si el nombre es corto recorre el String añadiendo
                    letraAzar = alfabeto.charAt(rand.nextInt(alfabeto.length()));
                    nombre[i] = nombre[i] + letraAzar; // añadimos carácter hasta medida minima
                }

                while (nombre[i].length() > 12) { // si el nombre el largo
                    nuevoValido[i] = nombre[i].substring(0, 12); // lo recortamos a la medida maxima
                    nombre[i] = nuevoValido[i];
                    valido[i] = nombre[i];
                }
                if (nombre[i].contains(" ")) {

                    nombre[i] = nombre[i].replace(" ", "");
                    valido[i] = nombre[i];
                }
            }

        for (int i = 0; i < nombre.length; i++) {
            System.out.println(valido[i]);
        }
    }
}
