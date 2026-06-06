/* Faça um programa que leia um número inteiro e mostre uma mensagem indicando se este número é par ou ímpar,
e se é positivo ou negativo. O programa só deve parar de rodar quando o usuário responder "S" na seguinte
pergunta, "Deseja encerrar o programa?". */

package lista03;

import java.util.Scanner;

public class Atividade39 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String continuar;
        int num;

        do {
            System.out.print("Digite um número inteiro: ");
            num = input.nextInt();
            input.nextLine();

            System.out.print(num < 0 ? "É negativo e " : num > 0 ? "É positivo e " : "É nulo e ");
            System.out.printf(num % 2 == 0 ? "par." : "ímpar.");

            System.out.println("\n\nDeseja encerrar o programa? (s/n)");
            continuar = input.nextLine();
            System.out.println("---------------------------------");
        } while (!continuar.equalsIgnoreCase("s"));

        input.close();
    }
}
