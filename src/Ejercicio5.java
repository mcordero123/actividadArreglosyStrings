import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {

        Scanner palabra = new Scanner(System.in);
        System.out.println("Ingrese una palabra");
        String palabra_escrita = palabra.nextLine();
        String invertida = "";

//

        for (int i = palabra_escrita.length() - 1; i >= 0; i--){
            invertida+= palabra_escrita.charAt(i);
        }

        System.out.println(invertida);

    }
}
