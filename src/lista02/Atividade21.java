/* Faça um programa que leia um número inteiro e mostre uma mensagem na tela indicando se este número é positivo
ou negativo. Pare a execução do programa quando o usuário requisitar. */

package lista02;

import java.util.Scanner;

public class Atividade21 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    do { 
      System.out.printf("Digite um número inteiro: ");
      int num = input.nextInt();
      input.nextLine();

      if(num >= 0){
        if(num > 0){
          System.out.printf("É positivo!\n\n");
        } else{
          System.out.printf("É nulo!\n\n");
        }
      } else{
        System.out.printf("É negativo!\n\n");
      }

      System.out.printf("Deseja continuar? (s/n)\n");
    } while (input.nextLine().equalsIgnoreCase("s"));

    input.close();
  }
}
