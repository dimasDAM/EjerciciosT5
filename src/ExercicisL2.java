import java.util.*;

public class ExercicisL2 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> noms = new ArrayList<>();

    public static void main(String[] args) {

        introduirNoms(noms);
        mostrarMenu();

        System.out.println("Tens " + noms.size() + " alumnes a clase " + noms);// b) Mostra el nombre d'alumnes i
                                                                               // els seus noms en l'ordre original.
        mostrarAlumnesOrdenats(noms);
    }

    public static void mostrarMenu() {
        int opcio;

        do {
            System.out.println("\n===== MENU =====\n");
            System.out.println("1. Llistat ordenat alfabeticament.");
            System.out.println("2. Buscar alumne i posició.");
            System.out.println("3. Afegir alumne si no es troba.");
            System.out.println("4. Eliminar alumne.");
            System.out.println("0. Eixir\n");
            System.out.print("Introduixca opció: ");
            opcio = sc.nextInt();
            sc.nextLine();

            switch (opcio) {
                case 1:
                    mostrarAlumnesOrdenats(noms);
                    break;
                case 2:
                    bucar(noms);
                    break;
                case 3:
                    afetgirAlumne(noms);
                    break;
                case 4:
                    borrarAlumne(noms);
                    break;
                case 0:
                    System.out.println("Adeu");
                    break;

                default:
                    System.out.println("Opció no vàlida.");

                    break;
            }
        } while (opcio != 0);

    }

    public static void introduirNoms(ArrayList<String> noms) {
        String respotaNom;

        do {

            System.out.print("Introduixca nom: ");
            respotaNom = sc.nextLine();
            if (!respotaNom.equals("fi")) {
                noms.add(respotaNom);
            }

        } while (!respotaNom.equals("fi"));

    }

    public static void mostrarAlumnesOrdenats(ArrayList<String> noms) {// Mostra els noms ordenats alfabèticament.
        Collections.sort(noms, String.CASE_INSENSITIVE_ORDER);
        System.out.println(noms);
    }

    public static void bucar(ArrayList<String> noms) { // Buscar un alumne i, si existeix, indicar la posició.
        String nomBuscar;
        System.out.print("Introduixca nom per buscar :     ");
        nomBuscar = sc.nextLine();

        if (noms.contains(nomBuscar)) {
            System.out.println("L'almumne existeix en la posició: " + noms.indexOf(nomBuscar));
        } else {
            System.out.println("L'alumne no se encontra en el llistat.");
        }
    }

    public static void afetgirAlumne(ArrayList<String> noms) {// Afegir un alumne (si no es troba ja al llistat).
        String nomAfetgir;
        System.out.print("Introduixca alumne a afetgir:  ");
        nomAfetgir = sc.nextLine();

        if (noms.contains(nomAfetgir)) {
            System.out.println("Alumne ja matriculat");
        } else {
            noms.add(nomAfetgir);
            System.out.println(nomAfetgir + " ha sigut afetgit al llistat.");
        }
    }

    public static void borrarAlumne(ArrayList<String> noms) {// Eliminar un alumne (si existeix).
        String nomBorrar;
        String resposta;
        System.out.println("Introduixca nom a borrar: ");
        nomBorrar = sc.nextLine();

        if (noms.contains(nomBorrar)) {
            System.out.print("Confira que l'almumne " + nomBorrar + " va a ser borrat? (y/n)");
            resposta = sc.nextLine();

            if (resposta.toLowerCase().equals("y")) {
                System.out.println(nomBorrar + " borrat.");
                noms.remove(nomBorrar);
            } else {
                System.out.println("\nSortint.\n");
            }
        } else {
            System.out.println(nomBorrar + " no está en el llistat.");
        }
    }

}
