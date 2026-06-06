/* Escreva um programa que calcule e exiba a soma dos quadrados dos 20 primeiros números inteiros positivos
ímpares a partir do número informado pelo usuário menor que 10 e maior que zero. */

package lista03;

import java.util.Scanner;

public class Atividade32 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    long soma = 0;
    
    System.out.printf("Digite um número inteiro menor que 10 e maior que 0: ");
    int num = input.nextInt();

    if(num > 0 && num <10){
      num += num % 2 == 1 ? 0 : 1;

      for(int i = 0; i < 20; i++){
        soma += (long)Math.pow(num, 2);
        num += 2;
      }

      System.out.printf("%d", soma);
    } else{
      System.out.printf("Número inválido!\n");
    }

    input.close();
  }
}
