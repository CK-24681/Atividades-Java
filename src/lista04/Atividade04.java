/* Faça um programa que, a partir de um texto digitado pelo usuário, conte o número de
caracteres total e o número de palavras (palavra é definida por qualquer sequência de
caracteres delimitada por espaços em branco) e exiba o resultado. */

package lista04;

import java.util.Scanner;

public class Atividade04 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite algo: ");
        String texto = input.nextLine();

        System.out.printf("Caractere(s) total(is): %d", texto.length());
        System.out.printf("\nQuantidade de palavras: %d", texto.trim().split(" +").length);
        
        input.close();
    }
}
