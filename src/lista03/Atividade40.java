/* A Secretaria de Meio Ambiente que controla o índice de poluição mantém 03 grupos de indústrias que são altamente
poluentes do meio ambiente. O índice de poluição aceitável varia de 0,05 até 0,25. Se o índice sobe para 0,3 as
indústrias do 1º grupo são intimadas a suspenderem suas atividades, se o índice crescer para 0,4 as industrias do
1º e 2º grupo são intimadas a suspenderem suas atividades, se o índice atingir 0,5 todos os grupos devem ser
notificados a paralisarem suas atividades. Faça um programa que leia o índice de poluição medido e emita a
notificação adequada aos diferentes grupos de empresas. O algoritmo só deve parar de rodar quando o usuário
responder "S" na seguinte pergunta, "Deseja encerrar o programa?". */
package lista03;

import java.util.Scanner;

public class Atividade40 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String continuar;
        double indice;

        do {
            System.out.print("Digite o índice de poluição: ");
            indice = input.nextDouble();
            input.nextLine();

            if (indice < 0.3) {
                System.out.println("Poulição dentro do normal!");
            } else {
                if (indice < 0.4) {
                    System.out.println("Indústrias do 1° suspendam suas atividades.");
                } else if (indice < 0.5) {
                    System.out.println("Indústrias do 1° e 2° suspendam suas atividades.");
                } else {
                    System.out.println("Indústrias de todos os grupos parem suas atividades.");
                }
            }

            System.out.println("\nDeseja encerrar o programa? (s/n)");
            continuar = input.nextLine();
            System.out.println("---------------------------------");
        } while (!continuar.equalsIgnoreCase("s"));
        input.close();
    }
}