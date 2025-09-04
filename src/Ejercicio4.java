public class Ejercicio4 {
    public static void main(String[] args) {
        int[] arreglo = new int[7];
        arreglo[0] = 21;
        arreglo[1] = 2;
        arreglo[2] = 3;
        arreglo[3] = 4;
        arreglo[4] = 6;
        arreglo[5] = 9;
        arreglo[6] = 1;
//
        int max = 21;

        for (int i : arreglo) {
            if (i > max){
                max = i;
            }
        }

        System.out.println(max);
    }
}
