/* Faça um programa que determine o maior e o menor entre N números lidos. A condição de parada é a entrada de
um valor 0, ou seja, o programa deve ficar executando até que a entrada seja igual a 0 (ZERO). */
package lista03;

import java.util.Scanner;

public class Atividade42 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num, maior, menor;
        System.out.print("Digite um valor inteiro diferente de 0: ");
        num = input.nextInt();

        maior = menor = num;

        if (num == 0) {
            System.out.println("Valor inválido.");
        } else {
            while (num != 0) {
                if (num > maior) {
                    maior = num;
                } else if (num < menor) {
                    menor = num;
                }

                System.out.print("Digite um valor inteiro (0 para parar): ");
                num = input.nextInt();
            }

            System.out.printf("\nMaior: %d\nMenor: %d", maior, menor);
        }

        input.close();
    }
}
