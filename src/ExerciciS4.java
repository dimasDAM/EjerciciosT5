public class ExerciciS4 {
    public static void main(String[] args) {
        String[] email = { "abc@mail.com", "zxy@correo.es", "123@mail.com", "321@correo.es", "Hola@correo.it" }; // 5 @
        String[] dominio = new String[5];
        int posArroba;

        // Declaración añadida a la derecha con flecha
        String[] conArroba = new String[5];
        String[] es = new String[5];
        String[] com = new String[5];

        System.out.println("Listado de correos en base de datos:\n");

        // Imprime y almacena
        for (int i = 0; i < email.length; i++) { // muestra los correos
            System.out.println(email[i]);

            if (email[i].contains("@")) { // almacena los que tengan "@"
                conArroba[i] = email[i];
            }

            if (email[i].endsWith(".es")) { // almacena los que terminan en "es"
                es[i] = email[i];
            }

            if (email[i].endsWith(".com")) { // almacena los que terminan en "com"
                com[i] = email[i];
            }

            posArroba = email[i].indexOf('@') + 1;
            dominio[i] = email[i].substring(posArroba, email[i].length());
        }

        // Correos con @
        System.out.println("Correos con @:"); // Correos con @
        for (int i = 0; i < conArroba.length; i++) {
            if (conArroba[i] != null) {
                System.out.println(conArroba[i]);
            }
        }

        // Correos con .es
        System.out.println("\nCorreos con .es:"); // Correos con .es
        for (int i = 0; i < es.length; i++) {
            if (es[i] != null) {
                System.out.println(es[i]);
            }
        }

        // Correos con .com
        System.out.println("\nCorreos con .com:"); // Correos con .com
        for (int i = 0; i < com.length; i++) {
            if (com[i] != null) {
                System.out.println(com[i]);
            }
        }

        // Mostrar dominios (bloque nuevo añadido abajo)
        System.out.println("\nDominios de los correos:\n "); // muestro dominios
        for (int i = 0; i < dominio.length; i++) {
            System.out.println("El dominio de " + email[i] + " es " + dominio[i] + ".");
        }
    }
}