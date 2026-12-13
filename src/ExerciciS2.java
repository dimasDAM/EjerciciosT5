public class ExerciciS2 {
    public static void main(String[] args) {
        String[] fichero = { "DIBUJO   ", "texTo1.txt", "texto2.TXT", "flor.jpg", "x.txt", "y.jpg", "z.XML",
                "lmds.html" };
        String[] noExtension = new String[8];
        String[] ficheroToLow = new String[8];
        String[] txt = new String[8];
        String[] conEspacio = new String[8];
        String[] soloNombre = new String[8];
        int posPunto;

        // MOSTRAR TODOS LOS FICHEROS:
        System.out.println("\nCarpeta contiene:\n ");
        for (int i = 0; i < fichero.length; i++) {

            System.out.println(fichero[i]);
        }

        /// Seleccionamos segun peticion ejercicio:

        for (int i = 0; i < fichero.length; i++) {

            // e) Canvia tots els noms perquè estiguen en minúscules.
            ficheroToLow[i] = fichero[i].toLowerCase(); // Almacen con todo a minúsculas.

            if (!ficheroToLow[i].contains(".")) {// no tenen extensió.
                noExtension[i] = ficheroToLow[i];// Almaceno para mostrarlo despues
                // System.out.println(fichero[i] + " no tiene extension");
            }

            if (ficheroToLow[i].endsWith(".txt")) { // acaben en ".txt".
                txt[i] = ficheroToLow[i];// Almaceno para mostrarlo despues
                // System.out.println(fichero[i] + " es archivo .txt");
            }

            if (fichero[i].contains(" ")) { // contenen espais.
                conEspacio[i] = ficheroToLow[i];// Almaceno para mostrarlo despues
                // System.out.println(fichero[i] + " contiene espacios");
            }

            if (fichero[i].contains(".")) {// només els noms dels fitxers sense l'extensió.
                posPunto = fichero[i].indexOf("."); // encuentro la posicion del punto
                soloNombre[i] = fichero[i].substring(0, posPunto); // corto y almaceno en otro String
                // System.out.println(fichero[i].substring(0, posPunto));
            } else {
                soloNombre[i] = fichero[i];
            } //
        }
        // ===================== IMPRIMIR POR PANTALLA RESULTADOS SEPARADOS
        // =========================//

        System.out.println("\nArchivos SIN extension:\n");

        for (int i = 0; i < noExtension.length; i++) {
            if (noExtension[i] != null) {
                System.out.println(noExtension[i]);
            }
        }

        System.out.println("\nArchivos .txt:\n");

        for (int i = 0; i < txt.length; i++) {
            if (txt[i] != null) {
                System.out.println(txt[i]);
            }
        }

        System.out.println("\nNombres CON espacios:\n");

        for (int i = 0; i < conEspacio.length; i++) {
            if (conEspacio[i] != null) {
                System.out.println(conEspacio[i]);
            }
        }

        System.out.println("\nNombres a MINUSCULAS:\n");

        for (int i = 0; i < soloNombre.length; i++) {
            System.out.println(ficheroToLow[i]);
        }

        System.out.println("\nNombres SIN extension:\n");

        for (int i = 0; i < soloNombre.length; i++) {
            System.out.println(soloNombre[i]);
        }
    }
}