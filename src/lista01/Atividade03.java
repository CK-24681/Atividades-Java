/* Faça um programa para pagamento de comissão de vendedores de peças, levando-se em consideração que sua 
comissão será de 5% do total da venda e que você tem os seguintes dados: 
- Identificação do vendedor 
- Código da peça 
- Preço unitário da peça 
- Quantidade vendida  */

package lista01;

import java.util.Scanner;

public class Atividade03 {

  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

    System.out.printf("Digite a identificação do vendedor (Nome/ID): ");
    String idVendedor = input.nextLine();

    System.out.printf("Digite o código da peça: ");
    String codigoPeca = input.nextLine();

    System.out.printf("Digite o preço unitário da peça (R$): ");
    double precoUnitario = input.nextDouble();

    System.out.printf("Digite a quantidade vendida: ");
    int quantidadeVendida = input.nextInt();

    double totalVenda = precoUnitario * quantidadeVendida;

    double valorComissao = totalVenda * 0.05; 

    System.out.println("\n=== RESUMO DO PAGAMENTO ===");
    System.out.printf("Vendedor: %s\n", idVendedor);
    System.out.printf("Código da Peça: %s\n", codigoPeca);
    System.out.printf("Quantidade: %d | Preço Unitário: R$ %.2f\n", quantidadeVendida, precoUnitario);
    System.out.println("---------------------------");
    System.out.printf("Total da Venda: R$ %.2f\n", totalVenda);
    System.out.printf("Comissão a receber (5%%): R$ %.2f\n", valorComissao);

    input.close();
  }
}