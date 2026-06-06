/* Faça um programa que leia 10 valores inteiros e positivos e:
- Encontre o maior valor
- Encontre o menor valor
- Calcule a média dos números lidos */

package lista03;

import java.util.Scanner;

public class Atividade36 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    int num, soma = 0, maior = 0, menor = 0;
    boolean quebrou = false;

    for(int i = 0; i < 10; i++){
      System.out.printf("Digite um valor inteiro e positivo: ");
      num = input.nextInt();

      if(num <= 0){
        System.out.printf("Número inválido, program encerrado!\n");
        quebrou = true;
        break;
      }

      if(i == 0){
        maior = menor = num;
      } else{
        if(num > maior){
          maior = num;
        } else if(num < menor){
          menor = num;
        }
      }

      soma += num;
    }

    if(!quebrou){
      System.out.printf("Maior valor: %d\nMenor valores: %d\nMédia: %.2f", maior, menor, (double)soma/10);
    }

    input.close();
  }
}
