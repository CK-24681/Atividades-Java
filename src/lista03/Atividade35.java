/* Faça um programa que conte de 1 até 100 e a cada múltiplo de 10 exiba uma mensagem: "Múltiplo de 10". */

package lista03;

public class Atividade35 {
  public static void main(String[] args) {
    for(int i = 1; i <= 100; i++){
      System.out.print(i);

      if(i%10 == 0){
        System.out.printf(" (é múltiplo de 10)");
      }

      System.out.println();
    }
  }
}
