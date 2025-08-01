package OrganizandoCodigos;
import java.util.Scanner;
public class Temperatura {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.println("Você quer converter de:\n1 - Celsius para Fahrenheit\n2 - Fahrenheit para Celsius");
            int opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.print("Digite a temperatura em Celsius: ");
                double celsius = sc.nextDouble();
                double fahrenheit = celsiusParaFahrenheit(celsius);
                System.out.println("Temperatura em Fahrenheit: " + fahrenheit);
            } else if (opcao == 2) {
                System.out.print("Digite a temperatura em Fahrenheit: ");
                double fahrenheit = sc.nextDouble();
                double celsius = fahrenheitParaCelsius(fahrenheit);
                System.out.println("Temperatura em Celsius: " + celsius);
            } else {
                System.out.println("Opção inválida.");
            }

            sc.close();
        }

        public static double celsiusParaFahrenheit(double c) {
            return (c * 9 / 5) + 32;
        }

        public static double fahrenheitParaCelsius(double f) {
            return (f - 32) * 5 / 9;
        }
}
