import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese una palabra");
        char[] palabra_escrita = scanner.nextLine().toCharArray();
        System.out.println("Ingrese una letra ");
        char letra_escrita = scanner.nextLine().charAt(0);
        //

        int contador = 0;
        for (char i  : palabra_escrita){
            if (i == letra_escrita){
                contador += 1;
            }
        }
        System.out.println(contador);
    }
}