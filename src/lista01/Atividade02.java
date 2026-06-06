/* Faça um programa que: 
- Leia a cotação do dólar 
- Leia um valor em dólares 
- Converta esse valor para Real 
- Mostre o resultado */

package lista01;

import java.util.Scanner;

public class Atividade02 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite a cotação do dólar: ");
    double cotacao = input.nextFloat();
    System.out.printf("Digite o valor em dólares a ser convertido: ");
    double valor = input.nextFloat();

    System.out.printf("\n%.2f dólares para %.2f reais.", valor, valor * cotacao);

    input.close();
  }
}
