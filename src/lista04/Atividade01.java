/* Faça um programa que, a partir de uma string digitada pelo usuário, imprima:
a) O número de caracteres da string.
b) A string com todas suas letras em maiúsculo.
c) O número de vogais da string.
d) Se a string digitada começa com “UNI” (ignorando maiúsculas/minúsculas).
e) Se a string digitada termina com “RIO” (ignorando maiúsculas/minúsculas).
f) O número de dígitos (0 a 9) da string.
g) Se a string é um palíndromo ou não.  */
package lista04;

import java.util.Scanner;

public class Atividade01 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite qualquer coisa: ");
        String string = input.nextLine();
        int tamanho = string.length();

        System.out.printf("\nTamanho: %d\n", tamanho);
        System.out.printf("Maiúsculo: %s\n", string.toUpperCase());
        string = string.replace(" ", "");
        tamanho = string.length();
        System.out.printf("Quantidade de vogal(is): %d\n", tamanho - string.toLowerCase().replaceAll("[aeiouáàâãäéèêëíìîïóòôõöúùûü]", "").length());
        System.out.printf("Começa em \"UNI\": %b\n", string.toUpperCase().startsWith("UNI"));
        System.out.printf("Termina em \"RIO\": %b\n", string.toUpperCase().endsWith("RIO"));
        int endIndex = tamanho % 2 == 0 ? tamanho / 2 : tamanho / 2 + 1;
        System.out.printf("Quantidade de número(s): %d\n", tamanho - string.toLowerCase().replaceAll("[\\d]", "").length());
        System.out.printf("É um palíndromo: %b\n", new StringBuilder(string).reverse().toString().substring(0, endIndex).equalsIgnoreCase(string.substring(0, endIndex)));

        input.close();
    }
}
