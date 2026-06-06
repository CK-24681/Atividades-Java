/* Ler quatro valores numéricos inteiros e apresentar o resultado dois a dois da adição e multiplicação entre os valores 
lidos, baseando-se na utilização do conceito de propriedade distributiva. Dica: se forem lidas as variáveis A, B, C e 
D, devem ser somados e multiplicados os valores de A com B, A com C e A com D; depois B com C, B com D e por 
último C com D. Note que para cada operação serão utilizadas seis combinações. Assim sendo, devem ser 
realizadas doze operações de processamento, sendo seis para as adições e seis para as multiplicações. */

package lista01;

import java.util.ArrayList;
import java.util.Scanner;

public class Atividade04 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    ArrayList<Integer> num = new ArrayList<>();

    for (int i = 0; i < 4; i++) {
      System.out.printf("Digite o %d° valor: ", i + 1);
      num.add(input.nextInt());
    }

    System.out.printf("------------------------------------\n");

    for (int i = 0; i < 4; i++) {
      for (int j = i + 1; j <= 3; j++) {
        System.out.printf("%d + %d = %d", num.get(i), num.get(j), num.get(i) + num.get(j));
        System.out.printf("\n%d x %d = %d\n\n", num.get(i), num.get(j), num.get(i) * num.get(j));
      }
    }

    input.close();
  }
}
