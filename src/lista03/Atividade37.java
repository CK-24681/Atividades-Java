/* Faça um programa de conversão de base numérica. O programa deverá apresentar uma tela de entrada com as
seguintes opções:
1 – Adição
2 – Subtração
3 – Multiplicação
4 – Divisão
Informe a opção: 

A partir da opção escolhida, o programa deverá solicitar para que o usuário digite dois números. Em seguida, o
programa deve exibir o resultado da opção indicada pelo usuário e perguntar ao usuário se ele deseja voltar ao
menu principal. Caso a resposta seja ´S´ ou ´s´, deverá voltar ao menu, caso contrário deverá encerrar o programa. */
package lista03;

import java.util.Scanner;

public class Atividade37 {

    public static void menu() {
        System.out.printf("""
            1 - Adição
            2 - Subtração
            3 - Multiplicação
            4 - Divisão
            Informe a opção:\s""");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int op;
        double num1, num2;
        String continuar;

        do {
            menu();
            op = input.nextInt();
            input.nextLine();

            if (op < 1 || op > 4) {
                System.out.printf("Opção inválida!\n");
            } else {
                System.out.printf("Digite 2 números: ");
                num1 = input.nextDouble();
                num2 = input.nextDouble();
                input.nextLine();
                
                switch (op) {
                    case 1:
                        System.out.printf("%.2f + %.2f = %.2f", num1, num2, num1 + num2);
                        break;
                    case 2:
                        System.out.printf("%.2f - %.2f = %.2f", num1, num2, num1 - num2);
                        break;
                    case 3:
                        System.out.printf("%.2f x %.2f = %.2f", num1, num2, num1 * num2);
                        break;
                    case 4:
                        if (num2 == 0) {
                            System.out.printf("Não existe divisão por 0.\n");
                        } else {
                            System.out.printf("%.2f / %.2f = %.2f", num1, num2, num1 / num2);
                        }
                        break;
                }
            }

            System.out.printf("\nQuer continuar? (s/n)\n");
            continuar = input.nextLine();
            System.out.printf("---------------------------------------\n");
        } while (continuar.equalsIgnoreCase("s"));

        input.close();
    }
}
