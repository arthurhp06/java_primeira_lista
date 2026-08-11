import java.util.Scanner;

public class QuestaoQuatro {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int soma = 0;
        int numero = -1;

        while (numero != 0) {
            System.out.println("Digite um número (0 para encerrar): ");
            try {
                numero = entrada.nextInt();
                soma += numero;
            } catch (Exception e) {
                System.out.println("Entrada inválida! Digite um número inteiro.");
                entrada.next();
            }
        }

        System.out.println("Soma total: " + soma);
        entrada.close();
    }
}