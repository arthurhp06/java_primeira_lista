import java.util.Scanner;

public class QuestaoTres {
     public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        try {
            System.out.println("Informe um número: ");
            int numero = entrada.nextInt();
            
            for (int i = 1; i <= 10; i++) {
                System.out.println(numero + " x " + i + " = " + (numero * i));
            }

        } catch (Exception e) {
            System.out.println("Entrada inválida! Digite um numero inteiro");
        }
        
        entrada.close();
     }
}
