/* Escrever um programa declarando três variáveis do tipo inteiro (a, b e c). Ler um valor maior que zero para cada 
variável (se o valor digitado não é válido, mostrar mensagem e ler novamente). Exibe o menor valor lido multiplicado 
pelo maior e o maior valor dividido pelo menor. */

package lista02;

import java.util.ArrayList;
import java.util.Scanner;

public class Atividade20 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    ArrayList<Integer> num = new ArrayList<>();

    for (int i = 0; i < 3; i++) {
      System.out.printf("Digite o %d° número (maior que zero): ", i+1);
      num.add(input.nextInt());

      while(num.get(i) <= 0){
        System.out.printf("Valor inválido! Digite novamente: ");
        num.set(i, input.nextInt());
      }
    }

    int maior = num.get(0);
    int menor = num.get(0);

    for (int i = 1; i < 3; i++) {
      if(num.get(i) > maior){
        maior = num.get(i);
      }

      if(num.get(i) < menor){
        menor = num.get(i);
      }
    }

    System.out.printf("\n%d x %d = %d\n", menor, maior, menor * maior);
    System.out.printf("%d : %d = %.2f", maior, menor, (double) maior / menor);

    input.close();
  }
}
