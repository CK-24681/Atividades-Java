/* Escreva um programa que leia um número inteiro. Verificar por meio de condição se o valor fornecido está na faixa 
entre 0 (zero) e 9 (nove). Caso o valor fornecido esteja dentro da faixa, apresentar a mensagem “valor válido”. Caso 
contrário, apresentar a mensagem “valor inválido”. */

package lista02;

import java.util.Scanner;

public class Atividade17 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite um número inteiro: ");
    int num = input.nextInt();

    System.out.printf(num > 0 && num < 9 ? "Valor válido!" : "Valor inválido!");
    
    input.close();
  }
}
