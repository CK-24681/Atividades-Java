/* Ler uma temperatura em graus Fahrenheit e apresentá-Ia convertida em graus Celsius. A fórmula de conversão de 
temperatura a ser utilizada é C = (F - 32) * 5 / 9, em que a variável F é a temperatura em graus Fahrenheit e a 
variável C é a temperatura em graus Celsius.  */

package lista01;

import java.util.Scanner;

public class Atividade07 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite a temperatura em Fahrenheit: ");
    double F = input.nextDouble();

    System.out.printf("\n%.1f°F convertido para %.1f°C", F, (F - 32) * 5 / 9);

    input.close();
  }
}
