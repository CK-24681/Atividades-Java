/* Escreva um programa que leia 3 números inteiros e imprima na tela os valores em ordem decrescente.  */

package lista02;

import java.util.Scanner;

public class Atividade13 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite 3 valores: ");
    int num1 = input.nextInt();
    int num2 = input.nextInt();
    int num3 = input.nextInt();

    if(num1 >= num2 && num1 >= num3){
      if(num2 >= num3){
        System.out.printf("%d\n%d\n%d", num1, num2, num3);
      } else{
        System.out.printf("%d\n%d\n%d", num1, num3, num2);
      }
    } else if(num2 >= num3){
      if(num1 >= num3){
        System.out.printf("%d\n%d\n%d", num2, num1, num3);
      } else{
        System.out.printf("%d\n%d\n%d", num2, num3, num1);
      }
    } else{
      if(num1 >= num2){
        System.out.printf("%d\n%d\n%d", num3, num1, num2);
      } else{
        System.out.printf("%d\n%d\n%d", num3, num2, num1);
      }
    }

    input.close();
  }
}
