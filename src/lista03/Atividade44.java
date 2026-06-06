/* Faça um programa que exiba as opções:
1 – Conversão de Graus Celsius em Graus Fahrenheit
2 – Conversão de Graus Fahrenheit em Graus Celsius
3 – Peso ideal do homem
4 – Peso ideal da mulher
O programa só deve encerrar quando o usuário digitar ´S´ para a pergunta “Deseja encerrar o programa?” Obs.:
Nas opções 3 e 4 informar se o usuário está acima ou abaixo do peso idea */
package lista03;

import java.util.Scanner;

public class Atividade44 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double limiteMin, altura, peso;
        String continuar;

        do {
            System.out.print("""
                1 – Conversão de Graus Celsius em Graus Fahrenheit
                2 – Conversão de Graus Fahrenheit em Graus Celsius
                3 – Peso ideal do homem
                4 – Peso ideal da mulher
                Digite a opção:\s""");
            int op = input.nextInt();

            if (op < 1 || op > 4) {
                System.out.println("Opção inválida!");
            } else {
                switch (op) {
                    case 1:
                        System.out.print("Digite grau em C°: ");
                        double c = input.nextDouble();
                        System.out.printf("\n%.1f°C equivale a %.1f°F", c, (c * 1.8) + 32);
                        break;
                    case 2:
                        System.out.print("Digite grau em C°: ");
                        double f = input.nextDouble();
                        System.out.printf("\n%.1f°F equivale a %.1f°C", f, (f - 32) / 1.8);
                        break;
                    case 3:
                        System.out.print("Digite sua altura (em cm): ");
                        altura = input.nextDouble();
                        System.out.printf("Seu peso ideal é: %.2f\n", altura - 100 - (altura - 150) / 4);

                        System.out.print("Digite seu peso: ");
                        peso = input.nextDouble();

                        limiteMin = 18.5 * Math.pow(altura/100, 2);

                        System.out.print(peso >= limiteMin && peso <= 24.9 * Math.pow(altura/100, 2) ? "Dentro do limite de peso!" : peso < limiteMin ? "Está abaixo do peso!" : "Está acima do peso!");
                        break;
                    case 4:
                        System.out.print("Digite sua altura (em cm): ");
                        altura = input.nextDouble();
                        System.out.printf("Seu peso ideal é: %.2f\n", altura - 100 - (altura - 150) / 2);

                        System.out.print("Digite seu peso: ");
                        peso = input.nextDouble();

                        limiteMin = 18.5 * Math.pow(altura/100, 2);

                        System.out.print(peso >= limiteMin && peso <= 24.9 * Math.pow(altura/100, 2) ? "Dentro do limite de peso!" : peso < limiteMin ? "Está abaixo do peso!" : "Está acima do peso!");
                        break;
                }
            }

            input.nextLine();
            System.out.println("\n\nDeseja encerrar o programa? (s/n)");
            continuar = input.nextLine();
            System.out.println("-------------------------------------------");
        } while (!continuar.equalsIgnoreCase("s"));
        
        input.close();
    }
}
