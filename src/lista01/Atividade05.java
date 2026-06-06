/* Efetuar o cálculo da quantidade de litros de combustível gasta em uma viagem, utilizando um automóvel que faz 12 
Km por litro. Para obter o cálculo, o usuário deve fornecer o tempo gasto na viagem e a velocidade média. Desta 
forma, será possível obter a distância percorrida com a fórmula DISTANCIA = TEMPO * VELOCIDADE. Tendo o 
valor da distância, basta calcular a quantidade de litros de combustível utilizada na viagem com a fórmula: 
LITROS_USADOS = DISTANCIA / 12. O programa deve apresentar os valores da velocidade média, tempo gasto, 
a distância percorrida e a quantidade de litros utilizada na viagem. Dica: trabalhe com valores reais. */

package lista01;

import java.util.Scanner;

public class Atividade05 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite a duração da viagem em horas: ");
    double tempo = input.nextDouble();
    System.out.printf("Digite a velocidade média da viagem: ");
    double velocidade = input.nextDouble();

    double distancia = tempo * velocidade;

    double litrosUsados = distancia/12;

    System.out.printf("Velocidade média: %.2f\nTempo gasto: %.2f\nDistância percorrida: %.2f\nQuantidade de litros utizados: %.2f", velocidade, tempo, distancia, litrosUsados);

    input.close();
  }
}
