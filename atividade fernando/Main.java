import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite uma palavra, número, data ou frase: ");
        String entrada = scanner.nextLine();

        if (VerificadorPalindromo.ehPalindromo(entrada)) {
            System.out.println("É um palíndromo.");
        } else {
            System.out.println("Não é um palíndromo.");
        }

        scanner.close();
    }
}