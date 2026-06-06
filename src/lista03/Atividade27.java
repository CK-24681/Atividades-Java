/* Escreva um programa que leia:
- a quantidade de números que deverá processar;
- os números que deverá processar, calcule e exiba, para cada número a ser processado o seu fatorial. Lembrete:
O fatorial de um número N é dado pela fórmula: N! = 1 * 2 * 3 * 4 * 5 * ... * N */

package lista03;

import java.util.ArrayList;
import java.util.Scanner;

public class Atividade27 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    long fat = 1;
    ArrayList<Integer> num = new ArrayList<>();
    
    System.out.printf("Quando números dejesa processar?\n");
    int qtd = input.nextInt();

    for(int i = 0; i < qtd; i++){
      System.out.printf("Digite o %d° número: ", i + 1);
      num.add(input.nextInt());
    }

    for(int i = 0; i < num.size(); i++){
      for(int j = num.get(i); j >= 1; j--){
        if(num.get(i) == j){
          System.out.printf("\n%d", j);
        } else{
          System.out.printf(" x %d", j);
        }

        fat *= j;
      }
      System.out.printf(" = %d\n", fat);
      fat = 1;
    }
    
    input.close();
  }
}
