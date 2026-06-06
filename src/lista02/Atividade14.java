/* Escreva um programa que leia dois números e apresente a diferença do maior para o menor. */

package lista02;

import java.util.Scanner;

public class Atividade14 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite 2 números: ");
    double num1 = input.nextDouble();
    double num2 = input.nextDouble();

    if(num1 >= num2){
      System.out.printf("%.2f - %.2f = %.2f", num1, num2, num1 - num2);
    } else{
      System.out.printf("%.2f - %.2f = %.2f", num2, num1, num2 - num1);
    }

    input.close();
  }
}
