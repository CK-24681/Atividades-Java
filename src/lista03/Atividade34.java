/* Escreva um programa que leia um conjunto de números positivos e exiba o menor e o maior. Suporemos que o
número de elementos deste conjunto não é conhecido, e que um número negativo será utilizado para sinalizar o fim
dos dados. */

package lista03;

import java.util.Scanner;

public class Atividade34 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    int num, maior, menor;

    System.out.printf("Digite um número inteiro não negativo (se negativo, encerra o programa): ");
    num = input.nextInt();

    if (num < 0) {
      System.out.printf("Programa encerrado.\n");
    } else{
      maior = menor = num;
 
      while (num >= 0){
        if(num > maior){
          maior = num;
        } else if(num < menor){
          menor = num;
        }
        
        System.out.printf("Digite um número inteiro não negativo (se negativo, encerra o programa): ");
        num = input.nextInt();
      }

      System.out.printf("Programa encerrado.\n");
      System.out.printf("Maior: %d\nMenor: %d", maior, menor);
    }
    
    input.close();
  }
}
