import java.util.Scanner;

public class ExerciciS2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.printf("Introduixca una frase:    ");
        String frase = sc.nextLine().trim();// .trim() Elimina espacios en blanco (tab y \n) al principio y al final
        String bufferFrase = "";
        int palabra = 0;
        // Si comienza por Mayúsculas y termina por "."
        if (Character.isUpperCase(frase.charAt(0)) && (frase.endsWith("."))) {
            System.out.println("Comença per majúscula i acaba per punt.");

        } else {/// STRING es inmutable con lo cual hay que volver a asignar frase
                /// vamos copiando cada caracter a un almacenamiento creando la nueva frase
            for (int i = 1; i < frase.length(); i++) {
                bufferFrase += frase.charAt(i);
            }
            // Cambiamos a Mayúsculas el primer caracter y añadimos el resto de frase
            // almacenada.
            frase = Character.toUpperCase(frase.charAt(0)) + bufferFrase;
            // Si el ultimo caracter NO es un punto se lo añadimos.
            if (frase.charAt(frase.length() - 1) != '.') {
                frase = frase + '.';
            }
        }
        /// Método mediante un bucle for que cuenta los espacios suponiendo que el
        /// último no sera un espacio(SOLUCIONADO QUITANDO LOS ESPACIOS CON .trim() al
        /// crear la frase)
        for (int i = 0; i < frase.length(); i++) {
            if (Character.isWhitespace(frase.charAt(i))) {
                palabra++;
            }
        }

        // metodo:
        // .split() Trocea según los espacios.
        String[] almacenPalabras = frase.split("\\s+");

        System.out.println("La frase tiene una longitud de " + frase.length());
        System.out.println("Y contienen " + (palabra + 1) + " según los espacios");
        System.out.println("Y contienen " + almacenPalabras.length + " según SPLIT");
        frase = frase.replace("Java", "Python");
        System.out.println(frase);

        sc.close();
    }
}
