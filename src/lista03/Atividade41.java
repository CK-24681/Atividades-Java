/* Faça um programa que dada a idade de um nadador, classifique-o em uma das seguintes categorias:
- Infantil A = 5 a 7 anos
- Infantil B = 8 a 11 anos
- Juvenil A = 12 a 13 anos
- Juvenil B = 14 a 17 anos
- Adultos = Maiores de 18 anos  */

package lista03;

import java.util.Scanner;

public class Atividade41 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String continuar;
        int idade;

        do {
            System.out.print("Digite a idade do nadador: ");
            idade = input.nextInt();
            input.nextLine();

            if(idade < 5){
                System.out.println("Sem classificação!");
            } else if(idade < 8){
                System.out.println("Infantil A.");
            } else if(idade < 12){
                System.out.println("Infantil B.");
            } else if(idade < 14){
                System.out.println("Juvenil A.");
            } else if(idade < 18){
                System.out.println("Juvenil B.");
            } else{
                System.out.println("Adultos.");
            }

            System.out.println("\nDeseja encerrar o programa? (s/n)");
            continuar = input.nextLine();
            System.out.println("---------------------------------");
        } while (!continuar.equalsIgnoreCase("s"));
        input.close();
    }
}
