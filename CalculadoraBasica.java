import java.util.Scanner;
import java.util.InputMismatchException;

public class CalculadoraBasica {
    public static void main(String[] args) {
        // Criando o objeto Scanner para ler o que o usuário digita no console
        Scanner scanner = new Scanner(System.in);

        // O bloco 'try' tenta executar o código. Se algo der errado, ele pula para o 'catch'
        try {
            System.out.print("Digite o primeiro número inteiro: ");
            int num1 = scanner.nextInt();

            System.out.print("Digite o segundo número inteiro: ");
            int num2 = scanner.nextInt();

            System.out.println("\n--- Resultados ---");
            System.out.println("Adição: " + (num1 + num2));
            System.out.println("Subtração: " + (num1 - num2));
            System.out.println("Multiplicação: " + (num1 * num2));
            
            // A divisão e o módulo podem gerar erro se o num2 for zero
            System.out.println("Divisão: " + (num1 / num2));
            System.out.println("Módulo (Resto): " + (num1 % num2));

        } catch (InputMismatchException e) {
            // Captura o erro caso o usuário digite texto ou números quebrados (ex: 2.5) em vez de inteiros
            System.out.println("Erro de entrada: Você deve digitar apenas números inteiros válidos.");
            
        } catch (ArithmeticException e) {
            // Captura o erro matemático clássico de tentar dividir um número por zero
            System.out.println("Erro matemático: Não é possível realizar divisão por zero.");
            
        } finally {
            // O bloco 'finally' sempre é executado, dando erro ou não. 
            // É a boa prática para fechar recursos e liberar memória.
            scanner.close();
        }
    }
}