/* Faça um programa para imprimir uma tabuada */

package lista03;

import java.util.Scanner;

public class Atividade30 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    System.out.printf("Escolha a tabuada: ");
    int tab = input.nextInt();

    for(int i = 0; i <= 10; i++){
      System.out.printf("%d x %d = %d\n", tab, i, tab * i);
    }
    
    input.close();
  }
}
