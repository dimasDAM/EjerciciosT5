import java.util.Scanner;

public class exerciciV4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Integer solucions[] = { 1, 4, 2, 3 };
        Integer respostes[] = new Integer[4];
        int n_correctes = 0;
        int n_incorrectes = 0;
        int noContesta = 0;
        double nota = 0;
        //
        for (int i = 0; i < respostes.length; i++) {
            System.out.print("Introduix resposta (0, 1, 2, 3, 4):     ");
            respostes[i] = sc.nextInt();
        }
        // Corregimos las respuestas comparandolas con la plantilla.
        for (int i = 0; i < respostes.length; i++) {
            if (respostes[i].equals(solucions[i])) {
                n_correctes++;
            }
            if (respostes[i].equals(0)) {
                noContesta++;
            } else if (!respostes[i].equals(solucions[i])) {
                n_incorrectes++;
            }
        }

        sc.nextLine();
        System.out.println(n_correctes + " respostes correctes.");
        System.out.println(n_incorrectes + " respostes incorrectes.");
        System.out.println(noContesta + " respostes no contestades");

        // Calculamos la nota

        nota = (n_correctes - 0.33 * n_incorrectes) / respostes.length;
        if (nota < 0) {
            nota = 0;
        }
        System.out.printf("%1s %.2f%n", "La nota final es ", nota);

        sc.close();
    }

}
