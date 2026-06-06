/* Faça um programa que, a partir de um texto digitado pelo usuário, imprima o texto
removendo todos os espaços em branco adicionais encontrados, de modo que haja, no
máximo, um espaço em branco separando as palavras presentes nesse texto. */

package lista04;

import java.util.Scanner;

public class Atividade05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite algo: ");
        System.out.printf("\n%s", input.nextLine().trim().replaceAll(" +", " "));
        
        input.close();
    }
}