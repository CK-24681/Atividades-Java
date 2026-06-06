/* Escreva um programa que calcule e exiba a média da nota dos alunos de uma turma em uma prova. O número de
alunos é desconhecido. Os dados de um aluno são: número de matrícula e a sua nota na prova em questão. */

package lista03;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Aluno{
  private final int matricula;
  private double nota;

  public Aluno(int matricula, double nota){
    this.matricula = matricula;
    this.nota = nota;
  }
  
  public int getMatricula() {
    return matricula;
  }

  public double getNota() {
    return nota;
  }
}

public class Atividade33 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    List<Aluno> alunos = new ArrayList<>();
    double nota;
    int matricula;
    String opcao;

    do { 
      System.out.printf("Digite a matrícula do aluno: ");
      matricula = input.nextInt();
      System.out.printf("Digite a nota do aluno: ");
      nota = input.nextDouble();
      input.nextLine();

      alunos.add(new Aluno(matricula, nota));

      System.out.printf("Gostaria de adicionar outro aluno? (s/n)\n");
      opcao = input.nextLine();
      System.out.printf("\n");
    } while (opcao.equalsIgnoreCase("s"));

    for(int i = 0; i < alunos.size(); i++){
      System.out.printf("O aluno de matrícula (%d) teve nota %.1f.\n", alunos.get(i).getMatricula(), alunos.get(i).getNota());
    }

    input.close();
  }
}
