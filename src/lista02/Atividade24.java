/* Escreva um programa que leia dois números inteiros e apresente as opções para usuário escolher o que deseja
realizar:
1 – Verificar se um dos números lidos é ou não múltiplo do outro
2 – Verificar se os dois números lidos são pares
3 – Verificar se a média dos dois números é maior ou igual a 7.
4 – Sair 
 */

package lista02;

import java.util.Scanner;

public class Atividade24 {
  public static void menu(){
    System.out.printf("""
      \n1. Verificar se um dos números lidos é ou não múltiplo do outro
      2. Verificar se os dois números lidos são pares
      3. Verificar se a média dos dois números é maior ou igual a 7
      4. Sair
      Digite a operação:\s""");
  }

  public static String multiplo(int num1, int num2){
    if(num1 == 0 || num2 == 0){
      return "\nÉ múltiplo de 0";
    }
    if(num1 >= num2 && num1%num2 == 0){
      return "\n" + num1 + " é mútiplo de " + num2 + ".";
    } else if(num2 > num1 && num2%num1 == 0){
      return "\n" + num2 + " é mútiplo de " + num1 + ".";
    } else{
      return "\nNão são mútiplos!";
    }
  }

  public static String par(int num1, int num2){
    if(num1%2 == 0 && num2%2 == 0){
      return "\nOs dois são pares!";
    } else if(num1%2 != 0 && num2%2 != 0){
      return "\nNenhum é par!";
    } else{
      if(num1%2 == 0){
        return "\nApenas " + num1 + " é par!";
      } else{
        return "\nApenas " + num2 + " é par!";
      }
    }
  }

  public static String media(int num1, int num2){
    if((num1 + num2)/2 >= 7){
      return "\nÉ maior ou igual 7!";
    } else{
      return "\nNão é maior que 7!";
    }    
  }

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    int opcao;
    
    System.out.printf("Digite 2 números inteiros: ");
    int num1 = input.nextInt();
    int num2 = input.nextInt();

    do {
      menu();
      opcao = input.nextInt();
      
      switch(opcao){
        case 1:
          System.out.printf(multiplo(num1, num2));
          System.out.printf("\n------------------------------------\n");
          break;
        case 2:
          System.out.printf(par(num1, num2));
          System.out.printf("\n------------------------------------\n");
          break;
        case 3:
          System.out.printf(media(num1, num2));
          System.out.printf("\n------------------------------------\n");
          break;
        case 4:
          System.out.printf("\nPrograma encerrado!");
          break;
        default:
          System.out.printf("Comando inválido! Digite novamente.");
          System.out.printf("\n------------------------------------\n");
          break;
      }
    } while (opcao != 4);
    
    input.close();
  }
}
