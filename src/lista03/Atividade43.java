/* Uma rainha requisitou os serviços de um monge e disse-lhe que pagaria qualquer preço. O monge, necessitando de
alimentos, indagou à rainha sobre o pagamento, se poderia ser feito com grãos de trigo dispostos em um tabuleiro
de xadrez, de tal forma que o primeiro quadro deveria conter apenas um grão e os quadros subseqüentes, o dobro
do quadro anterior. A rainha achou o trabalho barato e pediu que o serviço fosse executado, sem se dar conta de
que seria impossível efetuar o pagamento. Faça um programa para calcular o número de grãos que o monge
esperava receber. */

package lista03;

import java.math.BigInteger;

public class Atividade43 {
    public static void main(String[] args) {
        BigInteger soma = BigInteger.ZERO, calculo;

        for(int i = 0; i < 64; i++){
            calculo = BigInteger.valueOf(2).pow(i);

            System.out.println(calculo);
            soma = soma.add(calculo);
        }

        System.out.printf("\nValor total: %d", soma);
    }
}
