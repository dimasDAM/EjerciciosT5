import java.util.Scanner;

public class ExerciciV5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        /// a) Declara i inicialitza dos vectors paral·lels amb 5 noms d'usuari i les
        /// seues contrasenyes. Genera les contrasenyes com a un conjunt
        /// aleatori d'enters.
        /// 

        String nombres[] = { "Juan", "Pepe", "Ana", "Dimas", "Maria" };

        String contraseña[] = new String[5]; // STRING para poder formatear el numero y añadirle 0 delante
        int password; // Variable temporal para realizar el cambio de INT a STRING

        // GENERAMOS CONTRASEÑAS ALEATORIAS DESDE 0 A 9999
        for (int i = 0; i < contraseña.length; i++) {
            password = (int) (Math.random() * 10000);// 0.0 <->0.99 * 10000 [0-9999.999(int trunca a 9999)]
            contraseña[i] = String.format("%04d", password); // formateamos: "0" si no hay digitos, "4" digitos minimos,
                                                             // "d" int esperado
            System.out.println(contraseña[i]);
        }

        String usuari = "";

        /// b) Permet iniciar sessió: demana nom i contrasenya, i valida si
        /// coincideixen. Mostra un missatge informant del resultat.
        int posicionPassword = 0;
        do {
            boolean acceso = false;
            System.out.print("Introduixca nom d'usuari('fi' per terminar):             ");
            usuari = sc.nextLine();
            if (usuari.equals("fi")) {
                System.out.println("Adeu!");
                break;
            }
            System.out.print("Introduixca contraseña (4 digits):    ");
            String passResposta = sc.nextLine();

            for (int i = 0; i < nombres.length; i++) {
                if (nombres[i].equals(usuari) && contraseña[i].equals(passResposta)) {
                    posicionPassword = i;
                    acceso = true;

                    break;
                } else {
                    acceso = false;
                }

            }
            if (acceso == true) {
                System.out.print("Acceso autorizado.");
                System.out.println();
                System.out.println("1.Tancar");
                System.out.println("2.Canviar contrasenya");
                int menu = sc.nextInt();
                sc.nextLine();
                switch (menu) {
                    case 1:
                        break;
                    case 2:
                        System.out.print("Introduixca nova contrasenya:  ");
                        contraseña[posicionPassword] = sc.nextLine();
                        break;
                    default:
                        System.out.println("Eleccio no válida. Torni a intetar-lo");
                        break;
                }
            } else {
                System.out.println("Nom d'usuari o Contraseña equivocada.");

            }

        } while (!usuari.equals("fi"));
        sc.close();
    }

}
