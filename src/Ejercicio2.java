public class Ejercicio2 {
    public static void main(String[] args) {
        String rut = "12345678-9";

        int guion = rut.lastIndexOf("-");
//
        System.out.println(rut.substring(guion + 1));
    }
}
