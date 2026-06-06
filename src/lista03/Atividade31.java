/* Escrever um programa que leia um conjunto de números positivos, e exiba se o número lido é par ou ímpar. Exiba
ao final a soma total dos números pares lidos e também a soma dos números ímpares lidos. Suporemos que o
número de elementos deste conjunto não é conhecido, e que um número negativo será utilizado para sinalizar o fim
dos dados. */

package lista03;

import java.util.Scanner;

public class Atividade31 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    int somaPar = 0, somaImpar = 0, valor;

    do { 
      System.out.printf("Digite um número inteiro (caso digite um negativo, o programa irá encerrar): ");
      valor = input.nextInt();

      if(valor < 0){
        break;
      }

      if(valor%2 == 0){
        somaPar += valor;
      } else{
        somaImpar += valor;
      }
    } while (valor > 0);

    System.out.printf("\nSoma dos números pares: %d\nSoma dos números ímpares: %d", somaPar, somaImpar);
    
    input.close();
  }
}
