/*  Ler dois valores inteiros para as variáveis A e B, efetuar a troca dos valores de modo que a variável A passe a 
possuir o valor da variável B, e a variável B passe a possuir o valor da variável A. Apresentar os valores trocados. */

package lista02;

import java.util.Scanner;

public class Atividade11 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    
    System.out.printf("Digite dois valores: ");
    int A = input.nextInt();
    int B = input.nextInt();

    if(A == B){
      System.out.printf("Os valores são iguais!");
    } else{
      System.out.printf("A = %d\nB = %d", A, B);

      int temp = A;
      A = B;
      B = temp;

      System.out.printf("\n\nA = %d\nB = %d", A, B);
    }
    
    input.close();
  }
}
