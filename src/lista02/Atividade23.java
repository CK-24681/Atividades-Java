/* Escreva um programa que exiba as seguintes opções e realize os que se pede em cada uma delas:
1 – Adição
2 – Subtração
3 – Multiplicação
4 – Divisão  */

package lista02;

import java.util.Scanner;

public class Atividade23 {
  public static int somar(int numero1, int numero2) {
    return numero1 + numero2;
  }

  public static int subtrair(int numero1, int numero2) {
    return numero1 - numero2;
  }
  
  public static int multiplicar(int numero1, int numero2) {
    return numero1 * numero2;
  }

  public static double dividir(int numero1, int numero2) {
    return (double)numero1 / numero2;
  }

  public static void menu(){
    System.out.printf("""
      1. Adição
      2. Subtração
      3. Multiplicação
      4. Divisão

      Digite a operação:\s""");
  }

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    int numero1, numero2, num;
    
    do {
      menu();
      num = input.nextInt();

      if (num < 1 || num > 4) {
        System.out.println("\nComando inválido! Tente novamente.");
        System.out.println("---------------------------------------------------");
        continue;
      }

      System.out.print("Digite 2 valores: ");
      numero1 = input.nextInt();
      numero2 = input.nextInt();

      if (num == 4 && numero2 == 0) {
        System.out.println("\nNão existe divisão por 0.");
        System.out.println("---------------------------------------------------");
      } else {
        break;
      }
      
    } while (true);

    System.out.printf("Resultado: ");

    switch (num) {
      case 1:
        System.out.printf(String.valueOf(somar(numero1, numero2)));
        break;
      case 2:
        System.out.printf(String.valueOf(subtrair(numero1, numero2)));
        break;
      case 3:
        System.out.printf(String.valueOf(multiplicar(numero1, numero2)));
        break;
      case 4:
        System.out.printf(String.valueOf(dividir(numero1, numero2)));
        break;
    }
    
    input.close();
  }
}
