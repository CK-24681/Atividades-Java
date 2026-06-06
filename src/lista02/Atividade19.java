/* Escreva um programa que leia três valores para os lados de um triângulo (variáveis A, B e C). Verificar se cada lado 
é menor que a soma dos outros dois lados. Se sim, saber de A==B e se B==C, sendo verdade o triângulo é eqüilátero; 
Se não, verificar de A==B ou se A==C ou se B==C, sendo verdade o triângulo é isósceles; e caso contrário, o 
triângulo será escaleno. Caso os lados fornecidos não caracterizarem um triângulo, avisar a ocorrência.  */

package lista02;

import java.util.Scanner;

public class Atividade19 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite o lado A: ");
    int a = input.nextInt();
    System.out.printf("Digite o lado B: ");
    int b = input.nextInt();
    System.out.printf("Digite o lado C: ");
    int c = input.nextInt();

    if(a < b + c && b < a + c && c < a + b){
      if(a == b && b == c){
        System.out.printf("\n\nÉ um equilátero.");
      } else if(a == b || b == c || c == a){
        System.out.printf("\n\nÉ um triângulo isósceles.");
      } else{
        System.out.printf("\n\nÉ um triângulo escaleno.");
      }
    } else{
      System.out.printf("\n\nNão é um triângulo!");
    }

    input.close();
  }
}
