import java.util.Scanner;

public class Calculator {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Calculadora ===");
        System.out.println("Digite o primeiro número: ");
        double num1 = scanner.nextDouble();

        System.out.println("Digite o segundo número: ");
        double num2 = scanner.nextDouble();

        System.out.println("Escolha a operação:");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");
        int opcao = scanner.nextInt();

        double resultado = 0;

        if (opcao == 1) {
            resultado = num1 + num2;
        } else if (opcao == 2) {
            resultado = num1 - num2;
        } else if (opcao == 3) {
            resultado = num1 * num2;
        } else if (opcao == 4) {
            resultado = num1 / num2;
        } else {
            System.out.println("Opção inválida!");
        }

        System.out.println("Resultado: " + resultado);

        scanner.close();
    }
}




