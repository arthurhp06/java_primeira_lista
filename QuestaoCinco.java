import java.util.Scanner;

public class QuestaoCinco {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Calcular área de um quadrado");
            System.out.println("2 - Calcular área de um círculo");
            System.out.println("3 - Calcular perímetro de um retângulo");
            System.out.println("4 - Sair");
            System.out.println("Escolha uma opção: ");

            try {
                int opcao = entrada.nextInt();

                switch (opcao) {
                    case 1:
                        System.out.println("Digite o lado do quadrado: ");
                        double lado = entrada.nextDouble();
                        double areaQuadrado = lado * lado;
                        System.out.println("Área do quadrado: " + areaQuadrado);
                        break;

                    case 2:
                        System.out.println("Digite o raio do círculo: ");
                        double raio = entrada.nextDouble();
                        double areaCirculo = Math.PI * raio * raio;
                        System.out.println("Área do círculo: " + areaCirculo);
                        break;

                    case 3:
                        System.out.println("Digite a base do retângulo: ");
                        double base = entrada.nextDouble();
                        System.out.println("Digite a altura do retângulo: ");
                        double altura = entrada.nextDouble();
                        double perimetro = 2 * (base + altura);
                        System.out.println("Perímetro do retângulo: " + perimetro);
                        break;

                    case 4:
                        continuar = false;
                        System.out.println("Encerrando o programa...");
                        break;

                    default:
                        System.out.println("Opção inválida! Escolha um número de 1 a 4.");
                }

            } catch (Exception e) {
                System.out.println("Entrada inválida! Digite um número.");
                entrada.next(); // limpa o valor inválido do buffer
            }
        }

        entrada.close();
    }
}