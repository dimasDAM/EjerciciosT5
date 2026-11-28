public class exerciciV1 {
    public static void main(String[] args) throws Exception {
        int negatiu = 0;
        int positiu = 0;
        double suma = 0;
        int posicio = 0;
        int vMax = 0;
        int vector1[] = { 1, 2, -4, 7, 10, 11, -9, 8 };

        for (int i = 0; i < vector1.length; i++) {
            System.out.println(vector1[i]);
            if (vector1[i] < 0) {
                negatiu++;
            } else {
                positiu++;
            }
            suma += vector1[i];

            if (vector1[i] > vMax) { // Si el vector actual es mayor que el anterior
                vMax = vector1[i]; // El nuevo valor maximo es el actual
                posicio++;
            }

        }

        System.out.println("Hay " + negatiu + " negatius.");
        System.out.println("Hay " + positiu + " positius.");
        System.out.println("La suma del vector1 es igual a " + suma);
        System.out.println("Y la mitjana es " + (suma / vector1.length));
        System.out.println("El valor maxim es " + vMax);
        System.out.println("Y se encontra en la posiçio " + posicio);

    }
}
