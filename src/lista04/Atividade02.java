/* Escreva um programa que dado um valor numérico digitado pelo usuário (armazenado em
uma variável inteira), imprima cada um dos seus dígitos por extenso.
Exemplo:
Entre o número: 4571
Resultado: quatro, cinco, sete, um  */

package lista04;

import java.util.Scanner;

public class Atividade02 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Digite um valor númerico: ");
        int valor = Math.abs(input.nextInt());
        String valorText = String.valueOf(valor);
        
        System.out.print("Resultado: ");
        for(int i = 0; i < valorText.length(); i++){
            switch (valorText.charAt(i)) {
                case '1':
                    System.out.print("um");
                    break;
                case '2':
                    System.out.print("dois");
                    break;
                case '3':
                    System.out.print("três");
                    break;
                case '4':
                    System.out.print("quatro");
                    break;
                case '5':
                    System.out.print("cinco");
                    break;
                case '6':
                    System.out.print("seis");
                    break;
                case '7':
                    System.out.print("sete");
                    break;
                case '8':
                    System.out.print("oito");
                    break;
                case '9':
                    System.out.print("nove");
                    break;
                case '0':
                    System.out.print("zero");
                    break;
                default:
                    System.out.print("");
            }
            if(valorText.length() -1 != i){
                System.out.printf(", ");
            }
        }

        input.close();
    }
}
