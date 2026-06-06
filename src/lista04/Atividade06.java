/* Um algoritmo genético é técnica de inteligência artificial que se inspira na forma como a
natureza funciona e na teoria da evolução para resolver problemas complexos. Os
algoritmos genéticos funcionando mantendo uma população de estruturas que evoluem de
forma semelhante à evolução das espécies.

A recombinação e a mutação são os operadores básicos de um algoritmo genético.

Considerando que os indivíduos da população são codificados através de strings, o operador
de recombinação recebe duas strings S1 e S2, sorteia aleatoriamente um ponto de corte em
S1 e S2. Em seguida, realizada a troca de informações genéticas de S1 e S2, de forma a gerar
dois novos indivíduos filhos. A figura abaixo ilustra o processo de recombinação.

O operador de mutação consiste em sortear aleatoriamente uma posição em um dos
indivíduos filhos, e então modificar aleatoriamente o conteúdo daquela posição. A figura
abaixo ilustra o processo de mutação.

Construa um programa em Java que implemente e utilize as funções recombinacao e
mutacao:
    • A função recombinacao recebe como parâmetro 4 Strings (S1, S2, S3 e S4), onde
    S1 e S2 são as Strings representado os indivíduos pais e S3 e S4 devem retornar os
    dois indivíduos filhos gerados com a recombinação de S1 e S2. Ambas as strings
    devem possuir o mesmo tamanho.
    • A função mutacao recebe como parâmetro uma string S1 e modifica o conteúdo
    de S1 realizando o processo de mutação.

O seu programa deve ler duas strings S1 e S2 (de mesmo tamanho), fazer a recombinação
dos dois indivíduos e aplicar uma mutação em um dos indivíduos resultantes. Por ultimo, o
programa deve exibir os 4 indivíduos da população (S1, S2, S3 e S4). */
package lista04;

import java.util.Scanner;

public class Atividade06 {

    public static String[] recombinacao(String S1, String S2) {
        int corte = (int) (Math.random() * 6 + 1);
        String[] filhos = new String[2];

        filhos[0] = S1.substring(0, corte + 1) + S2.substring(corte + 1, 8);
        filhos[1] = S2.substring(0, corte + 1) + S1.substring(corte + 1, 8);

        return filhos;
    }

    public static String mutacao(String S1) {
        char mutacao = (char) ((Math.random() * 26) + 'A');
        int indiceMutacao = (int) (Math.random() * 8);
        StringBuilder filhoMutado = new StringBuilder(S1);
        filhoMutado.setCharAt(indiceMutacao, mutacao);

        return filhoMutado.toString();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String S1, S2;

        do {
            System.out.print("Digite a codificação do primeiro indivíduo: ");
            S1 = input.nextLine().trim().replace(" ", "").toUpperCase();
            System.out.print("Digite a codificação do segundo indivíduo: ");
            S2 = input.nextLine().trim().replace(" ", "").toUpperCase();
            System.out.println("--------------------------------------");
        } while (S1.length() != 8 || S2.length() != 8);

        String[] filhos = recombinacao(S1, S2);
        String S3 = filhos[0];
        String S4 = filhos[1];

        int filho = (int) (Math.random() * 2);

        System.out.printf("\nIndivíduo 1: %s\n", S1);
        System.out.printf("Indivíduo 2: %s\n", S2);
        System.out.printf("Filho 1: %s\n", filho == 0 ? mutacao(filhos[filho]) : S3);
        System.out.printf("Filho 2: %s\n", filho == 1 ? mutacao(filhos[filho]) : S4);

        input.close();
    }
}
