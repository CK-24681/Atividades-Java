/* Escreva um programa que leia quatro notas escolares de um aluno e apresentar uma mensagem que o aluno foi 
aprovado se o valor da média escolar for maior ou igual a 7. Se o valor da média for menor que 7, solicitar a nota do 
recuperação, somar com o valor da média e obter a nova média. Se a nova média for maior ou igual a 7, apresentar 
uma mensagem informando que o aluno foi aprovado na recuperação. Se o aluno não foi aprovado, apresentar uma 
mensagem informando esta condição. Apresentar junto com as mensagens o valor da média do aluno. */

package lista02;

import java.util.ArrayList;
import java.util.Scanner;

public class Atividade15 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    double soma = 0, media;
    ArrayList<Double> notas = new ArrayList<>();
    
    for (int i = 0; i < 4; i++) {
      System.out.printf("Digite a %d° nota.", i + 1);
      notas.add(input.nextDouble());

      soma += notas.get(i);
    }

    media = soma / notas.size();

    if(media >= 7.0){
      System.out.printf("Aprovado com média %.1f!", media);
    } else{
      System.out.printf("Digite a nota da recuperação: ");
      media += input.nextDouble();
      media /= 2;

      System.out.printf(media >= 7.0 ? "Aprovado na recuperação com média %.1f!" : "Reprovado com média %.1f!", media );
    }
    
    input.close();
  }
}
