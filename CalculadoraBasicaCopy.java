import java.util.Scanner;
import java.util.InputMismatchException;

public class CalculadoraBasicaCopy {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Digite o primeiro número inteiro: ");
            int num1 = scanner.nextInt();

            System.out.print("Digite o segundo número inteiro: ");
            int num2 = scanner.nextInt();

            System.out.println("\n--- Resultados ---");
            System.out.println("Adição: " + (num1 + num2));
            System.out.println("Subtração: " + (num1 - num2));
            System.out.println("Multiplicação: " + (num1 * num2));

            System.out.println("Divisão: " + (num1 / num2));
            System.out.println("Módulo (Resto): " + (num1 % num2));
        } catch (InputMismatchException e) {
            System.out.println("Erro de entrada: Você deve digitar apenas números inteiros válidos.");

        } catch (ArithmeticException e) {
            System.out.println("Erro matemático: Não é possível realizar divisão por zero.");
        } finally {
            scanner.close();
        }
    }
}
