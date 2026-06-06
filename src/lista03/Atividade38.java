/* Faça um programa que leia as variáveis C e N, respectivamente código e número de horas trabalhadas de um
operário. E calcule o salário sabendo-se que ele ganha R$ 10,00 por hora. Quando o número de horas exceder a
50, calcule o excesso de pagamento armazenando-o na variável E, caso contrário zerar tal variável. A hora
excedente de trabalho vale R$ 20,00. No final do processamento imprimir o salário total e o salário excedente. O
programa só deve parar de rodar quando o usuário responder "S" na seguinte pergunta, "Deseja encerrar o
programa?".  */
package lista03;

import java.util.Scanner;

public class Atividade38 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String continuar;
        int C, N;
        double E;

        do {
            System.out.printf("Digite o código: ");
            C = input.nextInt();
            System.out.printf("Digite as horas trabalhadas: ");
            N = input.nextInt();
            input.nextLine();

            if(N <= 50){
                E = 0;
                System.out.printf("\nOperário: %d\nSalário total de R$%.2f com R$%.2f hora(s) extra(s).\n",C, 10.0 * N, E);
            } else{
                E = (N - 50) * 20.0;
                System.out.printf("\nOperário: %d\nSalário total de R$%.2f com R$%.2f em hora(s) extra(s).\n",C, 10.0 * 50 + E, E);
            }

            System.out.printf("\nDeseja encerrar o programa? (s/n)\n");
            continuar = input.nextLine();
            System.out.printf("--------------------------------------------\n");
        } while (!continuar.equalsIgnoreCase("s"));

        input.close();
    }
}
