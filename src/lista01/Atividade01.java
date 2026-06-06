/* Faça um programa para calcular o estoque médio de uma peça, sendo que: 
ESTOQUE MÉDIO = (QUANTIDADE_MÍNIMA + QUANTIDADE_MÁXIMA) / 2. */

package lista01;

import java.util.Scanner;

public class Atividade01 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite o valor mínimo: ");
    double quantidadeMinima = input.nextInt();

    System.out.printf("Digite o valor máxima: ");
    double quantidadeMaxima = input.nextInt();

    System.out.printf("Estoque médio: %.2f", (quantidadeMaxima + quantidadeMinima)/2);

    input.close();
  }
}
