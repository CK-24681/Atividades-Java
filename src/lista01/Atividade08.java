/* Calcular e apresentar o valor do volume de uma lata de óleo, utilizando a fórmula: 
V = 3.14159 * R * R * A 
Onde as variáveis: V, R e A representam respectivamente o volume, o raio e a altura. */

package lista01;

import java.util.Scanner;

public class Atividade08 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite o raio: ");
    double r = input.nextDouble();

    System.out.printf("Digite a altura: ");
    double h = input.nextDouble();

    double v = 3.14159 * Math.pow(r, 2) * h;

    System.out.printf("O volume é: %.2f", v);
    
    input.close();
  }
}
