/*  Faça um programa que leia um número. Se positivo armazene-o em A, se for negativo, em B. No final mostrar o
resultado.  */

package lista02;

import java.util.Scanner;

public class Atividade22 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    int a, b;

    System.out.printf("Digite um número inteiro (diferente de 0): ");
    int temp = input.nextInt();

    while (temp == 0) {
      System.out.print("Valor inválido! Digite um número diferente de zero: ");
      temp = input.nextInt();
    }

    if(temp > 0){
      a = temp;
      System.out.printf("A = %d", a);
    } else if(temp < 0){
      b = temp;
      System.out.printf("B = %d", b);
    }

    input.close();
  }
}
