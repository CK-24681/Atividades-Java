/* Escreva um programa que, a partir de um nome informado pelo usuário, exiba suas iniciais.
As iniciais são formadas pela primeira letra de cada nome, sendo que todas deverão
aparecer em maiúsculas na saída do programa. Note que os conectores e, do, da, dos, das,
de, di, du não são considerados nomes e, portanto, não devem ser considerados para a
obtenção das iniciais. As iniciais devem ser impressas em maiúsculas, ainda que o nome seja
entrado todo em minúsculas.
Exemplos:
Maria das Graças Pimenta => MGP
João Carlos dos Santos => JCS
José da Silva => JS
Pedro Pereira Teixeira => PPT */
package lista04;

import java.util.Scanner;

public class Atividade03 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um nome: ");
        String nome = input.nextLine();
        String[] nomeFormatado = nome.toUpperCase().replaceAll("\\b( E| DO| DA| DOS| DAS| DE| DI| DU)\\b", "").split(" ");

        System.out.printf("%s -> ", nome);

        for (int i = 0; i < nomeFormatado.length; i++) {
            System.out.printf("%s", nomeFormatado[i].charAt(0));
        }

        input.close();
    }
}
