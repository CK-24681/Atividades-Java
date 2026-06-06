/* Escreva um programa que leia dois números e exiba mensagem informando o valor do maior número e o valor do 
menor número. Se os dois números forem iguais, o programa deve exibir mensagem informando este fato. */

package lista02;

import java.util.Scanner;

public class Atividade16 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite dois valores: ");
    double num1 = input.nextDouble();
    double num2 = input.nextDouble();

    if(num1 >= num2){
      System.out.printf(num1 > num2 ? "Maior número: %.2f\nMenor número: %.2f" : "Os números são iguais.", num1, num2);
    } else{
      System.out.printf("Maior número: %.2f\nMenor número: %.2f", num2, num1);
    }

    input.close();
  }
}
