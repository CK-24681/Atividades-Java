/* Ler uma temperatura em graus Celsius e apresentá-Ia convertida em graus Fahrenheit. A fórmula de conversão de 
temperatura a ser utilizada é F = (9 * C + 160) / 5, em que a variável F representa é a temperatura em graus 
Fahrenheit e a variável C representa é a temperatura em graus Celsius. */

package lista01;

import java.util.Scanner;

public class Atividade06 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite a temperatura em Celsius: ");
    double C = input.nextDouble();

    System.out.printf("\n%.1f°C convertido para %.1f°F", C, (9 * C + 160)/5);

    input.close();
  }
}
