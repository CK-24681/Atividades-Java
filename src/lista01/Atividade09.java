/* Faça um algoritmo que leia a idade de uma pessoa expressa em anos, meses e dias e escreva a idade dessa pessoa 
expressa apenas em dias. Considerar ano com 365 dias e mês com 30 dias. */

package lista01;

import java.util.Scanner;

public class Atividade09 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite sua idade atual expressa em anos, meses e dias: ");
    int anos = input.nextInt();
    int meses = input.nextInt();
    int dias = input.nextInt();

    System.out.printf("Você está vivo há %d.", anos * 365 + meses * 30 + dias);

    input.close();
  }
}
