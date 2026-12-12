import java.util.Scanner;

public class ExerciciS1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean segura = false;

        do {
            System.out.print("Introduixca contrasenya:   ");
            String password = sc.nextLine();
            int upperCase = 0;
            int digit = 0;

            for (int i = 0; i < password.length(); i++) {

                if (Character.isUpperCase(password.charAt(i))) {
                    upperCase++;
                }
                if (Character.isDigit(password.charAt(i))) {
                    digit++;
                }

            }
            if (password.length() >= 8 && (upperCase > 0) && (digit > 0)) {
                System.out.println("Molt segura!");
                segura = true;
            } else if (password.length() >= 8 && ((upperCase > 0) || (digit > 0))) {
                System.out.println("Segura");
                segura = true;
                if (upperCase > 0) {
                    System.out.println("Conté, almenys, una majúscula");
                }
                if (digit > 0) {
                    System.out.println("Conté, almenys, un dígit");
                }

            } else {
                System.out.println("Molt insegura,");
            }

        } while (segura == false);
        sc.close();
    }
}
