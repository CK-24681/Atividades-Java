/* Escreva um programa que leia um número inteiro e exiba o seu módulo. O módulo de um número x é: x se x é maior 
ou igual a zero
x * (-1) se x é menor que zero */

package lista02;

import java.util.Scanner;

public class Atividade12 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite algum valor inteiro: ");
    int num = input.nextInt();

    if(num >= 0){
      System.out.printf("Módulo de %d é %d.", num, num);
    } else{
      System.out.printf("Módulo de %d é %d.", num, num * -1);
    }

    input.close();
  }
}
