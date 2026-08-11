import java.util.Scanner;

public class QuestaoSeis {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero;

        do {
            System.out.println("Digite um número (-1 para encerrar): ");
            try {
                numero = entrada.nextInt();

                if (numero == -1) {
                    System.out.println("Encerrando o programa...");
                } else if (numero % 2 == 0) {
                    System.out.println(numero + " é PAR.");
                } else {
                    System.out.println(numero + " é ÍMPAR.");
                }

            } catch (Exception e) {
                System.out.println("Entrada inválida! Digite um número inteiro.");
                entrada.next();
                numero = 0; 
            }

        } while (numero != -1);

        entrada.close();
    }
}