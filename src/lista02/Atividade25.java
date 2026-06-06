/* Tendo como dados de entrada a altura e o sexo de uma pessoa, faça um programa que calcule seu peso ideal,
utilizando as seguintes fórmulas: (h = altura)
- Para homens: (72.7*h) - 58
- Para mulheres: (62.1 *h) - 44.7  */

package lista02;

import java.util.Scanner;

public class Atividade25 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite sua altura: ");
    double h = input.nextDouble();
    System.out.printf("\n1. Homem\n2. Mulher\nDigite a numeração do que você se identifica: ");
    int opcao = input.nextInt();
    
    switch (opcao) {
      case 1:
        System.out.printf("Seu peso ideal é: %.2fkg", (72.7*h) - 58);
        break;
      case 2:
        System.out.printf("Seu peso ideal é: %.2fkg", (62.1 *h) - 44.7);
        break;
      default:
        System.out.printf("Opção inválida!");
    }

    
    
    
    input.close();
  }
}
