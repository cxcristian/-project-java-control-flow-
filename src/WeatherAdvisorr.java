
import java.util.Scanner;

public class WeatherAdvisorr {

    public static void main(String[] args) {
        // Reto fizzbuzz, si el numero es multiplo de 3 se imprime Fizz, si es multipli
        // de 5 imprime Buzz si es multiplo de ambos entonces FizzBuzz
        // Si no es ningun caso imprime el numero, es decir un else despues de las
        // condiciones

        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el inicio del rango: ");
        int inicio = scanner.nextInt();
        System.out.print("Ingrese el fin del rango: ");
        int fin = scanner.nextInt();

        for (int i = inicio; i < fin; i++) {
            if (i % 3 == 0 && i % 5 == 0 && i % 7 == 0) {
                System.out.println("FizzBuzzBoom");
            }
             else if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FizzBuzz");
            } else if (i % 5 == 0) {
                System.out.println("Buzz");
            } else if (i % 3 == 0) {
                System.out.println("Fizz");
            } else {
                System.out.println(i);
            }

        }
         scanner.close();
         
    }
}
