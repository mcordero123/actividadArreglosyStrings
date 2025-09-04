public class Ejercicio3 {
    public static void main(String[] args) {
        int[] arreglo = new int[5];
        arreglo[0] = 1;
        arreglo[1] = 2;
        arreglo[2] = 3;
        arreglo[3] = 4;
        arreglo[4] = 6;

        int[] invertido = new int[arreglo.length];

        for (int i = 0; i < arreglo.length ; i++) {
            invertido[i] = arreglo[arreglo.length - 1 - i];

        }
        for (int i : invertido) {
            System.out.println(i);
            //
        }
    }
}
